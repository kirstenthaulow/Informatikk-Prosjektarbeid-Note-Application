package note.rest;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import note.core.Note;
import org.springframework.stereotype.Service;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class NoteService {
    private final Gson gson = new Gson();
    private String fileName = "notes.json"; // Default file name

    /**
     * Sets the file name for storing notes.
     *
     * @param fileName The name of the file.
     */
    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    /**
     * Retrieves all notes from the file.
     *
     * @return A list of all notes.
     */
    public List<Note> getAllNotes() {
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(new FileInputStream(fileName), StandardCharsets.UTF_8))) {
            Type type = new TypeToken<List<Note>>() {
            }.getType();
            List<Note> notes = gson.fromJson(reader, type);
            return notes != null ? notes : new ArrayList<>();
        } catch (IOException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    /**
     * Retrieves a note by its title.
     *
     * @param title The title of the note to retrieve.
     * @return An Optional containing the note if found, or empty if not found.
     */
    public Optional<Note> getNoteByTitle(String title) {
        return getAllNotes().stream()
                .filter(note -> note.getTitle().equalsIgnoreCase(title))
                .findFirst();
    }

    /**
     * Saves a new note to the file.
     *
     * @param note The note to save.
     * @return true if the note was saved successfully, false if a note with the
     *         same title already exists.
     */
    public boolean saveNote(Note note) {
        if (noteExists(note.getTitle())) {
            return false;
        }
        List<Note> notes = getAllNotes();
        notes.add(note);
        writeNotesToFile(notes);
        return true;
    }

    /**
     * Checks if a note with the given title exists.
     *
     * @param title The title of the note to check.
     * @return true if a note with the title exists, false otherwise.
     */
    public boolean noteExists(String title) {
        return getNoteByTitle(title).isPresent();
    }

    /**
     * Updates an existing note by its title.
     *
     * @param title       The title of the note to update.
     * @param updatedNote The updated note.
     */
    public void updateNoteByTitle(String title, Note updatedNote) {
        List<Note> notes = getAllNotes();
        for (Note note : notes) {
            if (note.getTitle().equalsIgnoreCase(title)) {
                note.setTitle(updatedNote.getTitle());
                note.setContent(updatedNote.getContent());
                break;
            }
        }
        writeNotesToFile(notes);
    }

    /**
     * Deletes a note by its title.
     *
     * @param title The title of the note to delete.
     * @return true if the note was deleted successfully, false if the note was not
     *         found.
     */
    public boolean deleteNoteByTitle(String title) {
        List<Note> notes = getAllNotes();
        boolean removed = notes.removeIf(note -> note.getTitle().equalsIgnoreCase(title));
        if (removed) {
            writeNotesToFile(notes);
        }
        return removed;
    }

    /**
     * Writes the list of notes to the file.
     *
     * @param notes The list of notes to write.
     */
    private void writeNotesToFile(List<Note> notes) {
        try (BufferedWriter writer = new BufferedWriter(
                new OutputStreamWriter(new FileOutputStream(fileName), StandardCharsets.UTF_8))) {
            gson.toJson(notes, writer);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}