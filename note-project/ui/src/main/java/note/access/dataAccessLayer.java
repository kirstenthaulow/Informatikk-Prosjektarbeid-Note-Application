package note.access;

import note.core.Note;
import java.io.IOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;


public class dataAccessLayer {

    private static final String SERVER_URL = "http://localhost:3000/note-project"; // hvilken local host egentlig? 
    private URI uri;
    private final Gson gson = new Gson();


    private void connect(String endpoint) {
        try {
            if (uri == null) {
                this.uri = new URI(SERVER_URL);
            }
            URL url = new URL(uri.toString() + endpoint);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestProperty("Content-Type", "application/json");
            conn.setDoOutput(true);
        } catch (Exception e) {
            System.out.println("URI not found or failed to connect");
            this.uri = null;
        }
    }


    public boolean addNote(Note note) {
        connect("/notes");
        try {
            URL url = new URL(uri.toString() + "/notes");
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");

            String jsonInputString = gson.toJson(note);
            try (OutputStream os = conn.getOutputStream()) {
                byte[] input = jsonInputString.getBytes("utf-8");
                os.write(input, 0, input.length);
            }

            return conn.getResponseCode() == HttpURLConnection.HTTP_CREATED;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }


    public List<Note> getAllNotes() {
        connect("/notes");
        List<Note> notes = new ArrayList<>();
        try {
            URL url = new URL(uri.toString() + "/notes");
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            conn.setRequestProperty("Accept", "application/json");

            if (conn.getResponseCode() == HttpURLConnection.HTTP_OK) {
                Scanner scanner = new Scanner(conn.getInputStream());
                StringBuilder response = new StringBuilder();
                while (scanner.hasNext()) {
                    response.append(scanner.nextLine());
                }
                scanner.close();

                Type noteListType = new TypeToken<ArrayList<Note>>() {}.getType();
                notes = gson.fromJson(response.toString(), noteListType);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return notes;
    }


    public Optional<Note> getNoteByTitle(String title) {
        connect("/notes/title/" + title);
        try {
            URL url = new URL(uri.toString() + "/notes/title/" + title);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            conn.setRequestProperty("Accept", "application/json");

            if (conn.getResponseCode() == HttpURLConnection.HTTP_OK) {
                Scanner scanner = new Scanner(conn.getInputStream());
                StringBuilder response = new StringBuilder();
                while (scanner.hasNext()) {
                    response.append(scanner.nextLine());
                }
                scanner.close();

                Note note = gson.fromJson(response.toString(), Note.class);
                return Optional.of(note);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return Optional.empty();
    }


    public boolean updateNote(String title, Note updatedNote) {
        connect("/notes/title/" + title);
        try {
            URL url = new URL(uri.toString() + "/notes/title/" + title);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("PUT");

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

    
    public boolean deleteNoteByTitle(String title) {
        connect("/notes/title/" + title);
        try {
            URL url = new URL(uri.toString() + "/notes/title/" + title);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("DELETE");

            return conn.getResponseCode() == HttpURLConnection.HTTP_OK;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }


    

    




 

}


