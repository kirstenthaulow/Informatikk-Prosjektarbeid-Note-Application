package note.persistence;

import note.core.Note;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.File;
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
    private final DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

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
    public void testWriteToJson() throws IOException {

        String noteId1 = String.valueOf(System.currentTimeMillis());
        Map<String, String> noteData1 = new HashMap<>();
        noteData1.put("title", "Test Note");
        noteData1.put("content", "This is a test note.");
        noteData1.put("timeStamp", LocalDateTime.now().format(dateTimeFormatter));

        String noteId2 = String.valueOf(System.currentTimeMillis() + 1);
        Map<String, String> noteData2 = new HashMap<>();
        noteData2.put("title", "Test Note2");
        noteData2.put("content", "This is a test note2.");
        noteData2.put("timeStamp", LocalDateTime.now().format(dateTimeFormatter));

        String noteId3 = String.valueOf(System.currentTimeMillis() + 2);
        Map<String, String> noteData3 = new HashMap<>();
        noteData3.put("title", "Test Note3");
        noteData3.put("content", "This is a test note3.");
        noteData3.put("timeStamp", LocalDateTime.now().format(dateTimeFormatter));

        noteHandler.writeToJson(noteData1, testFileName, noteId1);
        noteHandler.writeToJson(noteData2, testFileName, noteId2);
        noteHandler.writeToJson(noteData3, testFileName, noteId3);

        List<Note> notes = noteHandler.readAllNotesFromJson(testFileName);
        assertEquals(3, notes.size(), "There should be three notes in the file");
        assertEquals("Test Note", notes.get(0).getTitle(), "The title of the note should match");
        assertEquals("This is a test note.", notes.get(0).getContent(), "The content of the note should match");

        assertEquals("Test Note3", notes.get(2).getTitle(), "The title of the note should match");
        assertEquals("This is a test note3.", notes.get(2).getContent(), "The content of the note should match");
    }

    /**
     * Tests readAllNotesFromJson to ensure that it reads notes correctly
     * 
     * @throws IOException if IO error happens while reading from file
     */
    @Test
    public void testReadAllNotesFromJson() throws IOException {

        String noteId1 = String.valueOf(System.currentTimeMillis());
        Map<String, String> noteData1 = new HashMap<>();
        noteData1.put("title", "First Note");
        noteData1.put("content", "This is the first note.");
        noteData1.put("timeStamp", LocalDateTime.now().format(dateTimeFormatter));

        String noteId2 = String.valueOf(System.currentTimeMillis() + 1);
        Map<String, String> noteData2 = new HashMap<>();
        noteData2.put("title", "Second Note");
        noteData2.put("content", "This is the second note.");
        noteData2.put("timeStamp", LocalDateTime.now().format(dateTimeFormatter));

        noteHandler.writeToJson(noteData1, testFileName, noteId1);
        noteHandler.writeToJson(noteData2, testFileName, noteId2);

        List<Note> notes = noteHandler.readAllNotesFromJson(testFileName);

        assertEquals(2, notes.size(), "There should be two notes in the file");
        assertEquals("First Note", notes.get(0).getTitle(), "The title of the first note should match");
        assertEquals("Second Note", notes.get(1).getTitle(), "The title of the second note should match");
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
