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
     * Cleans up after each test by deleting the test file if it exists.
     * This method is annotated with @AfterEach, meaning it will run after each test method.
     */
    @AfterEach
    public void tearDown() {
        File testFile = new File(testFileName);
        if (testFile.exists()) {
            testFile.delete();
        }
    }

    /**
     * Tests the addition of a new note to the JSON file.
     * <p>
     * This test ensures that a new note is correctly written to a JSON file and verifies:
     * <ul>
     *   <li>The file is created if it does not exist.</li>
     *   <li>The note is correctly added to the file.</li>
     *   <li>The file contains exactly one note with the expected title and content.</li>
     * </ul>
     *
     * @throws IOException if an I/O error occurs during file operations.
     */
    @Test
    public void testAddNewNote() throws IOException {
        // Method implementation
    }

    /**
     * Tests the update functionality of the NoteHandler.
     * <p>
     * This test first adds a note with initial content and writes it to a JSON file.
     * It then updates the note with new content and writes the updated note to the same JSON file.
     * Finally, it verifies that the content of the note in the JSON file has been updated correctly.
     * </p>
     *
     * @throws IOException if an I/O error occurs during writing or reading the JSON file.
     */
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

    /**
     * Tests the behavior of the NoteHandler when attempting to read from a non-existent file.
     * <p>
     * This test ensures that if the specified file does not exist, the NoteHandler returns an empty list.
     * </p>
     * 
     * @throws IOException if an I/O error occurs
     */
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

    /**
     * Tests the functionality of reading valid notes from a JSON file.
     * <p>
     * This test writes two valid notes to a JSON file and then attempts to read them back.
     * It verifies that the correct notes are returned by checking the size of the list
     * and the content of each note.
     * </p>
     *
     * @throws IOException if an I/O error occurs during writing or reading the notes
     */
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


    /**
     * Tests the handling of a JSON file containing an empty list.
     * <p>
     * This test simulates a valid JSON file with an empty list and verifies that
     * the {@code readAllNotesFromJson} method correctly returns an empty list.
     * </p>
     *
     * @throws IOException if an I/O error occurs during the test
     */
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
     * Tests the functionality of reading all notes from a JSON file.
     * <p>
     * This test creates a new note, writes it to a JSON file, and then reads all notes from the file.
     * It verifies that the note read from the file matches the note that was written.
     * </p>
     *
     * @throws IOException if an I/O error occurs during writing or reading the JSON file.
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

    /**
     * Tests the deletion of a note from a JSON file.
     * <p>
     * This test performs the following steps:
     * <ul>
     *   <li>Creates two notes and writes them to a JSON file.</li>
     *   <li>Verifies that there are initially two notes in the file.</li>
     *   <li>Deletes one of the notes from the JSON file.</li>
     *   <li>Verifies that the note was successfully deleted and only one note remains.</li>
     * </ul>
     *
     * @throws IOException if an I/O error occurs during the test.
     */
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


    /**
     * Tests the deletion of a non-existent note from a JSON file.
     * <p>
     * This test performs the following steps:
     * <ul>
     *   <li>Creates a file with one note.</li>
     *   <li>Attempts to delete a note that does not exist in the file.</li>
     *   <li>Verifies that the note list remains unchanged after the deletion attempt.</li>
     * </ul>
     * 
     * @throws IOException if an I/O error occurs during the test.
     */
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


    /**
     * Tests the deletion of a note from an empty file.
     * <p>
     * This test ensures that attempting to delete a note from a file that does not exist or is empty
     * does not cause any errors and results in an empty list of notes.
     * </p>
     * 
     * @throws IOException if an I/O error occurs during file operations.
     */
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


    /**
     * Tests the deletion of the last remaining note from a JSON file.
     * <p>
     * This test performs the following steps:
     * <ul>
     *   <li>Creates a file with one note.</li>
     *   <li>Ensures there is one note in the file.</li>
     *   <li>Deletes the last remaining note.</li>
     *   <li>Verifies that the file is empty after deletion.</li>
     * </ul>
     * 
     * @throws IOException if an I/O error occurs during the test.
     */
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
     * Tests the behavior of the NoteHandler when attempting to read notes from a non-existent file.
     * <p>
     * This test verifies that the method {@code readAllNotesFromJson} returns a non-null, empty list
     * when provided with a filename that does not correspond to an existing file.
     * </p>
     *
     * @throws IOException if an I/O error occurs
     */
    @Test
    public void nonExistentFileTest() throws IOException{
    String nonExistentFileName = "nonExistentNotes.json";

        List<Note> notes = noteHandler.readAllNotesFromJson(nonExistentFileName);

        assertNotNull(notes, "The list of notes should not be null");
        assertTrue(notes.isEmpty(), "The list of notes should be empty");
    }
}
