package note.persistence;

import note.core.Note;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.time.format.DateTimeFormatter;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for NoteHandler-class.
 * The class tests the functionality of writing to and reading from a JSON-file.
 */
public class NoteHandlerTest {

    private NoteHandler noteHandler;
    private final String testFileName = "testNotes.json";

    /**
     * Setting up the test environment
     */
    @BeforeEach
    public void setUp() {
        noteHandler = new NoteHandler();
    }


    /**
     * Deletes file after each test, so that previous tests don't
     * interfere with other tests
     */
    @AfterEach
    public void tearDown() {
        File testFile = new File(testFileName);
        if (testFile.exists()) {
            testFile.delete();
        }
    }

    /**
     * Tests if writeToJson writes all notes correctly to the json-file,
     * and if the title and content matches what is expected
     * 
     * @throws IOException if an IO error happens while writing to file
     */
    @Test
    public void testAddNewNote() throws IOException {
        // File should not exist at the start
        File testFile = new File(testFileName);
        if (testFile.exists()) {
            testFile.delete();
        }
    
        Note newNote = new Note("Note 1", "This is a new note.");
        noteHandler.writeToJson(newNote, testFileName);
    
        // Verify the file is created and the note is added
        assertTrue(testFile.exists(), "File should be created after adding a note");
        List<Note> notesFromFile = noteHandler.readAllNotesFromJson(testFileName);
        assertEquals(1, notesFromFile.size(), "There should be 1 note in the file");
        assertEquals("Note 1", notesFromFile.get(0).getTitle());
        assertEquals("This is a new note.", notesFromFile.get(0).getContent());
    }


    @Test
    public void testUpdateNote() throws IOException {
        // Add a note and then update it
        Note note1 = new Note("Note 1", "Initial content");
        noteHandler.writeToJson(note1, testFileName);
    
        // Update the note
        Note updatedNote = new Note("Note 1", "Updated content");
        noteHandler.writeToJson(updatedNote, testFileName);
    
        // Verify the content is updated
        List<Note> notesFromFile = noteHandler.readAllNotesFromJson(testFileName);
        assertEquals(1, notesFromFile.size(), "There should still be 1 note after updating");
        assertEquals("Note 1", notesFromFile.get(0).getTitle());
        assertEquals("Updated content", notesFromFile.get(0).getContent());
    }

    @Test
    public void testFileDoesNotExist() throws IOException {
        // Ensure the file does not exist
        String nonExistentFile = "nonExistentNotes.json";
        File testFile = new File(nonExistentFile);
        if (testFile.exists()) {
            testFile.delete();
        }
    
        // Reading from a non-existent file should return an empty list
        List<Note> notes = noteHandler.readAllNotesFromJson(nonExistentFile);
        assertNotNull(notes, "The list should not be null");
        assertTrue(notes.isEmpty(), "The list should be empty for a non-existent file");
    }

    @Test
    public void testWriteMultipleNotes() throws IOException {
        // Add multiple notes
        Note note1 = new Note("Note 1", "First note");
        Note note2 = new Note("Note 2", "Second note");
    
        noteHandler.writeToJson(note1, testFileName);
        noteHandler.writeToJson(note2, testFileName);
    
        // Verify both notes are added
        List<Note> notesFromFile = noteHandler.readAllNotesFromJson(testFileName);
        assertEquals(2, notesFromFile.size(), "There should be 2 notes in the file");
        assertEquals("Note 1", notesFromFile.get(0).getTitle());
        assertEquals("First note", notesFromFile.get(0).getContent());
        assertEquals("Note 2", notesFromFile.get(1).getTitle());
        assertEquals("Second note", notesFromFile.get(1).getContent());
    }


    @Test
    public void testReadFromNonExistentFile() throws IOException {
        // Ensure file does not exist
        String nonExistentFile = "nonExistentFile.json";
        File testFile = new File(nonExistentFile);
        if (testFile.exists()) {
            testFile.delete();
        }
    
        // Attempt to read from a non-existent file
        List<Note> notes = noteHandler.readAllNotesFromJson(nonExistentFile);
        
        // Verify that an empty list is returned
        assertNotNull(notes, "The list should not be null");
        assertTrue(notes.isEmpty(), "The list should be empty if the file does not exist");
    }


        @Test
    public void testReadFromEmptyFile() throws IOException {
        // Create an empty file
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(testFileName))) {
            writer.write(""); // Write nothing to the file
        }

        // Attempt to read from the empty file
        List<Note> notes = noteHandler.readAllNotesFromJson(testFileName);
    
        // Verify that an empty list is returned
        assertNotNull(notes, "The list should not be null even if the file is empty");
        assertTrue(notes.isEmpty(), "The list should be empty when the file contains no data");
    }

    @Test
    public void testReadValidNotes() throws IOException {
        // Write valid notes to the file
        Note note1 = new Note("Note 1", "Content 1");
        Note note2 = new Note("Note 2", "Content 2");
    
        noteHandler.writeToJson(note1, testFileName);
        noteHandler.writeToJson(note2, testFileName);
    
        // Attempt to read the valid notes
        List<Note> notesFromFile = noteHandler.readAllNotesFromJson(testFileName);
        
        // Verify that the correct notes are returned
        assertEquals(2, notesFromFile.size(), "There should be 2 notes in the file");
        assertEquals("Note 1", notesFromFile.get(0).getTitle());
        assertEquals("Content 1", notesFromFile.get(0).getContent());
        assertEquals("Note 2", notesFromFile.get(1).getTitle());
        assertEquals("Content 2", notesFromFile.get(1).getContent());
    }


    @Test
    public void testHandleJsonWithEmptyList() throws IOException {
        // Simulate a valid but empty JSON list
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(testFileName))) {
            writer.write("[]"); // Empty list
        }
    
        // Attempt to read from the file
        List<Note> notes = noteHandler.readAllNotesFromJson(testFileName);
        
        // Verify that an empty list is returned
        assertNotNull(notes, "The list should not be null even if the JSON contains an empty list");
        assertTrue(notes.isEmpty(), "The list should be empty if the JSON is an empty list");
    }

    
    /**
     * Tests readAllNotesFromJson to ensure that it reads notes correctly
     * 
     * @throws IOException if IO error happens while reading from file
     */
    @Test
    public void testReadAllNotesFromJson() throws IOException {
        Note note1 = new Note("Test note 3", "this is a test note 3");
        noteHandler.writeToJson(note1, testFileName);
    
        List<Note> notesFromFile = noteHandler.readAllNotesFromJson(testFileName);
        assertEquals(1, notesFromFile.size(), "There should be 1 note in the file");
        assertEquals("Test note 3", notesFromFile.get(0).getTitle());
        assertEquals("this is a test note 3", notesFromFile.get(0).getContent());
        
    }

    @Test
    public void testDeleteNoteFromJson() throws IOException {
        Note note1 = new Note("Test note 4", "this is a test note 4");
        Note note2 = new Note("Test note 5", "this is a test note 5");
    
        // Write notes to the JSON file
        noteHandler.writeToJson(note1, testFileName);
        noteHandler.writeToJson(note2, testFileName);
    
        // Ensure there are 2 notes initially
        List<Note> notesFromFile = noteHandler.readAllNotesFromJson(testFileName);
        assertEquals(2, notesFromFile.size(), "There should be 2 notes in the file initially");
    
        // Delete one note
        noteHandler.deleteNoteFromJson("Test note 4", testFileName);
    
        // Verify the note was deleted
        notesFromFile = noteHandler.readAllNotesFromJson(testFileName);
        assertEquals(1, notesFromFile.size(), "There should be 1 note remaining after deletion");
        assertEquals("Test note 5", notesFromFile.get(0).getTitle(), "The remaining note should be 'Test note 5'");
    }


    @Test
    public void testDeleteNonExistentNote() throws IOException {
        // Create a file with one note
        Note note1 = new Note("Test note 6", "this is a test note 6");
        noteHandler.writeToJson(note1, testFileName);
    
        // Attempt to delete a non-existent note
        noteHandler.deleteNoteFromJson("Non-existent note", testFileName);
    
        // Verify that the note list remains unchanged
        List<Note> notesFromFile = noteHandler.readAllNotesFromJson(testFileName);
        assertEquals(1, notesFromFile.size(), "There should still be 1 note after attempting to delete a non-existent note");
        assertEquals("Test note 6", notesFromFile.get(0).getTitle());
    }


    @Test
    public void testDeleteFromEmptyFile() throws IOException {
        // Ensure the file does not exist or is empty
        File testFile = new File(testFileName);
        if (testFile.exists()) {
            testFile.delete();
        }
    
        // Attempt to delete from an empty file
        noteHandler.deleteNoteFromJson("Test note 7", testFileName);
    
        // Verify that nothing breaks and an empty list is returned
        List<Note> notesFromFile = noteHandler.readAllNotesFromJson(testFileName);
        assertTrue(notesFromFile.isEmpty(), "The notes list should be empty if the file is empty or doesn't exist");
    }


    @Test
    public void testDeleteLastRemainingNote() throws IOException {
        // Create a file with one note
        Note note1 = new Note("Test note 8", "this is a test note 8");
        noteHandler.writeToJson(note1, testFileName);
    
        // Ensure there is one note in the file
        List<Note> notesFromFile = noteHandler.readAllNotesFromJson(testFileName);
        assertEquals(1, notesFromFile.size(), "There should be 1 note initially");
    
        // Delete the last remaining note
        noteHandler.deleteNoteFromJson("Test note 8", testFileName);
    
        // Verify that the file is empty after deletion
        notesFromFile = noteHandler.readAllNotesFromJson(testFileName);
        assertTrue(notesFromFile.isEmpty(), "There should be no notes remaining after deleting the last note");
    }
    


    /**
     * Tests the readAllNotesFromJson-method for a non-existent file.
     * Tests that a non-null list is returned when file does not exist.
     * 
     * @throws IOException if an IO error occurs
     */
    @Test
    public void nonExistentFileTest() throws IOException{
    String nonExistentFileName = "nonExistentNotes.json";

        List<Note> notes = noteHandler.readAllNotesFromJson(nonExistentFileName);

        assertNotNull(notes, "The list of notes should not be null");
        assertTrue(notes.isEmpty(), "The list of notes should be empty");
    }
}
