package note.access;

import note.core.Note;
import java.io.IOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;

public class DataAccessLayer {

    private static final String SERVER_URL = "http://localhost:8080/note-project";
    private final Gson gson = new Gson();

    /**
     * Sets up an HTTP connection to the specified endpoint with the given method.
     *
     * @param endpoint The endpoint to connect to.
     * @param method   The HTTP method to use (GET, POST, PUT, DELETE).
     * @return The configured HttpURLConnection.
     * @throws IOException If an I/O error occurs.
     */
    protected HttpURLConnection setupConnection(String endpoint, String method) throws IOException {
        URL url = new URL(SERVER_URL + endpoint);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod(method);
        conn.setRequestProperty("Content-Type", "application/json");
        if ("POST".equals(method) || "PUT".equals(method)) {
            conn.setDoOutput(true);
        }
        return conn;
    }

    /**
     * Adds a new note.
     *
     * @param note The note to add.
     * @return "CREATED" if the note is created, "CONFLICT" if a note with the same
     *         title already exists, or "ERROR" if an error occurs.
     */
    public String addNote(Note note) {
        try {
            HttpURLConnection conn = setupConnection("/notes", "POST");
            String jsonInputString = gson.toJson(note);
            try (OutputStream os = conn.getOutputStream()) {
                byte[] input = jsonInputString.getBytes("utf-8");
                os.write(input, 0, input.length);
            }
            int responseCode = conn.getResponseCode();
            if (responseCode == HttpURLConnection.HTTP_CREATED) {
                return "CREATED";
            } else if (responseCode == HttpURLConnection.HTTP_CONFLICT) {
                return "CONFLICT";
            } else {
                return "ERROR";
            }
        } catch (IOException e) {
            e.printStackTrace();
            return "ERROR";
        }
    }

    /**
     * Retrieves all notes.
     *
     * @return A list of all notes.
     */
    public List<Note> getAllNotes() {
        List<Note> notes = new ArrayList<>();
        try {
            HttpURLConnection conn = setupConnection("/notes", "GET");
            conn.setRequestProperty("Accept", "application/json");
            if (conn.getResponseCode() == HttpURLConnection.HTTP_OK) {
                try (Scanner scanner = new Scanner(conn.getInputStream(), "UTF-8")) {
                    StringBuilder response = new StringBuilder();
                    while (scanner.hasNext()) {
                        response.append(scanner.nextLine());
                    }
                    Type noteListType = new TypeToken<ArrayList<Note>>() {
                    }.getType();
                    notes = gson.fromJson(response.toString(), noteListType);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return notes;
    }

    /**
     * Retrieves a note by its title.
     *
     * @param title The title of the note to retrieve.
     * @return An Optional containing the note if found, or empty if not found.
     */
    public Optional<Note> getNoteByTitle(String title) {
        try {
            HttpURLConnection conn = setupConnection("/notes/title/" + title, "GET");
            conn.setRequestProperty("Accept", "application/json");
            if (conn.getResponseCode() == HttpURLConnection.HTTP_OK) {
                try (Scanner scanner = new Scanner(conn.getInputStream(), "UTF-8")) {
                    StringBuilder response = new StringBuilder();
                    while (scanner.hasNext()) {
                        response.append(scanner.nextLine());
                    }
                    Note note = gson.fromJson(response.toString(), Note.class);
                    return Optional.of(note);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return Optional.empty();
    }

    /**
     * Updates an existing note by its title.
     *
     * @param title       The title of the note to update.
     * @param updatedNote The updated note.
     * @return true if the note is updated successfully, false otherwise.
     */
    public boolean updateNote(String title, Note updatedNote) {
        try {
            String encodedTitle = title.replace(" ", "%20");
            HttpURLConnection conn = setupConnection("/notes/title/" + encodedTitle, "PUT");
            String jsonInputString = gson.toJson(updatedNote);
            try (OutputStream os = conn.getOutputStream()) {
                byte[] input = jsonInputString.getBytes("utf-8");
                os.write(input, 0, input.length);
            }
            return conn.getResponseCode() == HttpURLConnection.HTTP_OK;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Deletes a note by its title.
     *
     * @param title The title of the note to delete.
     * @return true if the note is deleted successfully, false otherwise.
     */
    public boolean deleteNoteByTitle(String title) {
        try {
            String encodedTitle = title.replace(" ", "%20");
            HttpURLConnection conn = setupConnection("/notes/title/" + encodedTitle, "DELETE");
            return conn.getResponseCode() == HttpURLConnection.HTTP_OK;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }
}