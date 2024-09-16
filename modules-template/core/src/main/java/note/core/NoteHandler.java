package note.core;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.OutputStream;

public class NoteHandler {
    
    public void write(String text, String fileName) throws IOException{
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName, true))){
            writer.write(text + "\n");
            System.out.println("Your note is saved");
        }
        catch (Exception e) {
            System.err.println("An error happened while saving note: " + e.getMessage());
        }
    }

    public String readAllNotes(String fileName){
        StringBuilder noteContent = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))){
            String line;
            while ((line = reader.readLine()) != null){
                noteContent.append(line).append("\n");
            }
        } catch (Exception e) {
            System.err.println("An error happened while reading notes: " + e.getMessage());
        }
        return noteContent.toString();
    }
}
