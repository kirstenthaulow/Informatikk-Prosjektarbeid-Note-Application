package note.persistence;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.*;
import java.lang.reflect.Type;
import java.util.*;

public class NoteHandler {
    private final Gson gson = new Gson();

    public void writeToJson(Map<String, String> noteData, String fileName) throws IOException {
        Map<String, Map<String, String>> notes = new HashMap<>(); // Map of notes, where each note has a unique ID
    
        if (new File(fileName).exists()) {
            try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
                Type type = new TypeToken<Map<String, Map<String, String>>>() {}.getType();
                notes = gson.fromJson(reader, type);
            }
        }
    
        String noteId = String.valueOf(System.currentTimeMillis());
    
        notes.put(noteId, noteData);
    
        // Write the updated notes map back to the JSON file
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            gson.toJson(notes, writer);
            System.out.println("Your note has been saved to " + fileName);
        }
    }

    public String readAllNotesFromJson(String fileName) throws IOException {
        if (!new File(fileName).exists()) {
            return "No notes available.";
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            Type type = new TypeToken<Map<String, String>>() {}.getType();
            Map<String, String> notes = gson.fromJson(reader, type);

            if (notes == null || notes.isEmpty()) {
                return "No notes available.";
            }

            StringBuilder noteContent = new StringBuilder();
            notes.forEach((key, value) -> noteContent.append(key).append(": ").append(value).append("\n"));
            return noteContent.toString();
        } catch (IOException e) {
            System.err.println("An error occurred while reading notes: " + e.getMessage());
            return "Error reading notes.";
        }
    }
}
