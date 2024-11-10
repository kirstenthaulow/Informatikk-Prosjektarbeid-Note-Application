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

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public List<Note> getAllNotes() {
        try (BufferedReader reader
            = new BufferedReader(new InputStreamReader(new FileInputStream(fileName), StandardCharsets.UTF_8))) {
            Type type = new TypeToken<List<Note>>() {}.getType();
            List<Note> notes = gson.fromJson(reader, type);
            return notes != null ? notes : new ArrayList<>();
        } catch (IOException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public Optional<Note> getNoteByTitle(String title) {
        return getAllNotes().stream()
            .filter(note -> note.getTitle().equalsIgnoreCase(title))
            .findFirst();
    }

    public boolean saveNote(Note note) {
        if (noteExists(note.getTitle())) {
            return false;
        }
        List<Note> notes = getAllNotes();
        notes.add(note);
        writeNotesToFile(notes);
        return true;
    }

    public boolean noteExists(String title) {
        return getNoteByTitle(title).isPresent();
    }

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

    public boolean deleteNoteByTitle(String title) {
        List<Note> notes = getAllNotes();
        boolean removed = notes.removeIf(note -> note.getTitle().equalsIgnoreCase(title));
        if (removed) {
            writeNotesToFile(notes);
        }
        return removed;
    }

    private void writeNotesToFile(List<Note> notes) {
        try (BufferedWriter writer
            = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(fileName), StandardCharsets.UTF_8))) {
            gson.toJson(notes, writer);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}