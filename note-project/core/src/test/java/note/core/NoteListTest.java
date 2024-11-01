package note.core;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Test class for the NoteList class.
 */
public class NoteListTest {

    /**
     * The NoteList instance used for testing.
     */
    private NoteList noteList;

    /**
     * Sets up the test environment before each test.
     * Initializes a new NoteList instance.
     */
    @BeforeEach
    public void setUp() {
        noteList = new NoteList();
    }

    /**
     * Tests the addNote method of the NoteList class.
     * Ensures that a note can be added to the list, 
     * and that adding a null note or a duplicate note throws an IllegalArgumentException.
     */
    @Test
    public void testAddNote() {
        Note note = new Note("Test", "Test content");
        noteList.addNote(note);
        assertTrue(noteList.getNoteList().contains(note)); // tests if the list contains the note
        assertThrows(IllegalArgumentException.class, () -> noteList.addNote(null));
        assertThrows(IllegalArgumentException.class, () -> noteList.addNote(note));
    }

    /**
     * Tests the removeNote method of the NoteList class.
     * Ensures that a note can be removed from the list,
     * and that removing a note that is not in the list throws an IllegalArgumentException.
     */
    @Test
    public void testRemoveNote() {
        Note note = new Note("Test", "Test content");
        noteList.addNote(note);
        noteList.removeNote(note);
        assertFalse(noteList.getNoteList().contains(note));
        assertThrows(IllegalArgumentException.class, () -> noteList.removeNote(note));
    }
}
