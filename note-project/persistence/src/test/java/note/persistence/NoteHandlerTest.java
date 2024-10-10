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

public class NoteHandlerTest {

    private NoteHandler noteHandler;
    private final String testFileName = "testNotes.json";
    private final DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    @BeforeEach
    public void setUp() {
        noteHandler = new NoteHandler();
    }

    @AfterEach
    public void tearDown() {
        // Rydde opp etter tester ved å slette testfilen
        File testFile = new File(testFileName);
        if (testFile.exists()) {
            testFile.delete();
        }
    }

    @Test
    public void testWriteToJson() throws IOException {
        // Arrange
        String noteId = String.valueOf(System.currentTimeMillis());
        Map<String, String> noteData = new HashMap<>();
        noteData.put("title", "Test Note");
        noteData.put("content", "This is a test note.");
        noteData.put("timeStamp", LocalDateTime.now().format(dateTimeFormatter));

        // Act
        noteHandler.writeToJson(noteData, testFileName, noteId);

        // Assert
        List<Note> notes = noteHandler.readAllNotesFromJson(testFileName);
        assertEquals(1, notes.size(), "There should be one note in the file");
        assertEquals("Test Note", notes.get(0).getTitle(), "The title of the note should match");
        assertEquals("This is a test note.", notes.get(0).getContent(), "The content of the note should match");
    }

    @Test
    public void testReadAllNotesFromJson() throws IOException {
        // Arrange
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

        // Act
        List<Note> notes = noteHandler.readAllNotesFromJson(testFileName);

        // Assert
        assertEquals(2, notes.size(), "There should be two notes in the file");
        assertEquals("First Note", notes.get(0).getTitle(), "The title of the first note should match");
        assertEquals("Second Note", notes.get(1).getTitle(), "The title of the second note should match");
    }
}
