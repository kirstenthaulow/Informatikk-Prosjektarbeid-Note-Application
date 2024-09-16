package note.core;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.OutputStream;

public class NoteHandler {
    
    public void write(String text, String fileName) throws IOException{
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName, true))){
            writer.write(text);
            System.out.println("Your note is saved");
        }
        catch (Exception e) {
            System.err.println("An error happened while saving note: " + e.getMessage());
        }
    }
}
