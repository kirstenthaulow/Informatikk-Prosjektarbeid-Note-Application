package note.persistence;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

import note.core.Note;
import note.serializers.NoteTypeAdapter;

/**
 * The NoteHandler class provides methods to handle notes stored in a JSON file.
 * It allows writing, reading, and deleting notes.
 */
public class NoteHandler {
    private final Gson gson = new GsonBuilder()
            .registerTypeAdapter(Note.class, new NoteTypeAdapter())
            .create();

    /**
     * Writes a new note to a JSON file. If the file already exists, it loads the
     * existing notes,
     * updates the note if it already exists, or adds the new note if it does not
     * exist.
     *
     * @param newNote  the new note to be written to the JSON file
     * @param fileName the name of the JSON file to write to
     * @throws IOException if an I/O error occurs
     */
    public void writeToJson(Note newNote, String fileName) throws IOException {
        List<Note> notes = new ArrayList<>();

        // Check if file exists and load existing notes
        File file = new File(fileName);
        if (file.exists()) {
            try (BufferedReader reader = new BufferedReader(
                    new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8))) {
                Type type = new TypeToken<List<Note>>() {
                }.getType();
                notes = gson.fromJson(reader, type);

                // Handle case where the file content is null or invalid
                if (notes == null) {
                    notes = new ArrayList<>();
                }
            } catch (Exception e) {
                System.out.println("Error reading file: " + e.getMessage());
                notes = new ArrayList<>(); // Create an empty list if reading failed
            }
        }

        // Check if a note with the same title already exists and update it
        boolean noteExists = false;
        for (Note note : notes) {
            if (note.getTitle().equals(newNote.getTitle())) {
                note.setContent(newNote.getContent());
                noteExists = true;
                break;
            }
        }

        // If the note does not exist, add it
        if (!noteExists) {
            notes.add(newNote);
        }

        // Write the updated notes list back to the JSON file
        try (BufferedWriter writer = new BufferedWriter(
                new OutputStreamWriter(new FileOutputStream(fileName), StandardCharsets.UTF_8))) {
            gson.toJson(notes, writer);
            writer.close();
            System.out.println("Your note has been saved to " + fileName);
        } catch (Exception e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }

    /**
     * Reads all notes from a JSON file and returns them as a list of Note objects.
     *
     * @param fileName the name of the JSON file to read from
     * @return a list of Note objects read from the JSON file, or an empty list if
     *         the file does not exist or contains no notes
     * @throws IOException if an I/O error occurs while reading the file
     */
    public List<Note> readAllNotesFromJson(String fileName) throws IOException {
        if (!new File(fileName).exists()) {
            System.out.println("The file does not exist");
            return new ArrayList<>();
        }

        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(new FileInputStream(fileName), StandardCharsets.UTF_8))) {
            Type type = new TypeToken<List<Note>>() {
            }.getType();
            List<Note> notesList = gson.fromJson(reader, type);

            if (notesList == null || notesList.isEmpty()) {
                System.out.println("No notes available");
                return new ArrayList<>();
            }

            List<Note> notes = new ArrayList<>();
            for (Note note : notesList) {
                String title = note.getTitle();
                String content = note.getContent();

                Note newNote = new Note(title, content);

                notes.add(newNote);
            }
            }

            return new ArrayList<>(notes);
        } catch (IOException e) {
            System.err.println("An error occurred while reading notes: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    /**
     * Deletes a note with the specified title from the JSON file.
     *
     * @param title    the title of the note to be deleted
     * @param fileName the name of the JSON file from which the note will be deleted
     * @throws IOException if an I/O error occurs while reading or writing the file
     */
    public void deleteNoteFromJson(String title, String fileName) throws IOException {
        List<Note> notes = readAllNotesFromJson(fileName);

        boolean noteRemoved = notes.removeIf(note -> note.getTitle().equalsIgnoreCase(title));

        if (noteRemoved) {
            try (BufferedWriter writer = new BufferedWriter(
                    new OutputStreamWriter(new FileOutputStream(fileName), StandardCharsets.UTF_8))) {
                gson.toJson(notes, writer);
                System.out.println("Note titled '" + title + "' has been deleted from " + fileName);
            } catch (Exception e) {
                System.out.println("Error writing to file: " + e.getMessage());
            }
        } else {
            System.out.println("No note found with the title: " + title);
        }
    }
}
