package note.persistence;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.*;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import note.core.Note;


public class NoteHandler {
    private final Gson gson = new Gson();


    /**
     * Method for writing notes to Json-file
     * 
     * @param noteData
     * @param fileName
     * @throws IOException
     */
    public void writeToJson(Map<String, String> noteData, String fileName, String noteId) throws IOException {
        Map<String, Map<String, String>> notes = new HashMap<>();
    
        if (new File(fileName).exists()) {
            try (BufferedReader reader = new BufferedReader(new InputStreamReader(new FileInputStream(fileName), StandardCharsets.UTF_8))) {
                Type type = new TypeToken<Map<String, Map<String, String>>>() {}.getType();
                notes = gson.fromJson(reader, type);
            }
        }
    
        notes.put(noteId, noteData);
    
        // Write the updated notes map back to the JSON file
        try (BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(fileName), StandardCharsets.UTF_8))) {
            gson.toJson(notes, writer);
            System.out.println("Your note has been saved to " + fileName);
        }
    }

    public List<Note> readAllNotesFromJson(String fileName) throws IOException {
        if (!new File(fileName).exists()) {
            System.out.println("The file does not exist");
            return new ArrayList<>();
        }

        try (BufferedReader reader = new BufferedReader(new InputStreamReader(new FileInputStream(fileName), StandardCharsets.UTF_8))) {
            Type type = new TypeToken<Map<String, Map<String, String>>>() {}.getType();
            Map<String, Map<String, String>> notesMap = gson.fromJson(reader, type);

            if (notesMap == null || notesMap.isEmpty()) {
                System.out.println("No notes available");
                return new ArrayList<>();
            }

            List<Note> notes = new ArrayList<>();
            for (Map<String, String> noteData : notesMap.values()){
                String timeStampString = noteData.get("timeStamp");
                String title = noteData.get("title");
                String content = noteData.get("content");
                
                LocalDateTime timeStamp = LocalDateTime.parse(timeStampString, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));

                Note note = new Note(title, content);

                String noteId = notesMap.keySet().iterator().next();

                note.setId(noteId);
                note.setTimeStamp(timeStamp);

                notes.add(note);
                }

            return notes;
        } catch (IOException e) {
            System.err.println("An error occurred while reading notes: " + e.getMessage());
            return new ArrayList<>();
        }
    }
}
