package note.persistence;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;

import java.io.*;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.util.*;
import note.core.Note;
import note.serializers.NoteTypeAdapter;


public class NoteHandler {
    private final Gson gson = new GsonBuilder()
    .registerTypeAdapter(Note.class, new NoteTypeAdapter())
    .create();


    /**
     * Method for writing notes to Json-file
     * 
     * @param noteData
     * @param fileName
     * @throws IOException
     */
    public void writeToJson(Note newNote, String fileName) throws IOException {
        List<Note> notes = new ArrayList<>();
    
        // Check if file exists and load existing notes
        File file = new File(fileName);
        if (file.exists()) {
            try (BufferedReader reader = new BufferedReader(new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8))) {
                Type type = new TypeToken<List<Note>>() {}.getType();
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
        try (BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(fileName), StandardCharsets.UTF_8))) {
            gson.toJson(notes, writer);
            writer.close();
            System.out.println("Your note has been saved to " + fileName);
        } catch (Exception e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }
    

    public List<Note> readAllNotesFromJson(String fileName) throws IOException {
        if (!new File(fileName).exists()) {
            System.out.println("The file does not exist");
            return new ArrayList<>();
        }

        try (BufferedReader reader = new BufferedReader(new InputStreamReader(new FileInputStream(fileName), StandardCharsets.UTF_8))) {
            Type type = new TypeToken<List<Note>>() {}.getType();
            List<Note> notesList = gson.fromJson(reader, type);

            if (notesList == null || notesList.isEmpty()) {
                System.out.println("No notes available");
                return new ArrayList<>();
            }

            List<Note> notes = new ArrayList<>();
            for (Note note : notesList){
                String title = note.getTitle();
                String content = note.getContent();

                Note newNote = new Note(title, content);

                notes.add(newNote);
                }

            return notes;
        } catch (IOException e) {
            System.err.println("An error occurred while reading notes: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    public void deleteNoteFromJson(String title, String fileName) throws IOException {
        List<Note> notes = new ArrayList<>();
    
        File file = new File(fileName);
        if (file.exists()) {
            try (BufferedReader reader = new BufferedReader(new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8))) {
                Type type = new TypeToken<List<Note>>() {}.getType();
                notes = gson.fromJson(reader, type);
    
                
                if (notes == null) {
                    notes = new ArrayList<>();
                }
            } catch (Exception e) {
                System.out.println("Error reading file: " + e.getMessage());
                return; 
            }
        }
    
        
        boolean noteRemoved = notes.removeIf(note -> note.getTitle().equals(title));
    
        if (noteRemoved) {
            try (BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(fileName), StandardCharsets.UTF_8))) {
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
