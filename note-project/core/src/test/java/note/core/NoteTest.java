package note.core;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Test class for the Note class.
 */
public class NoteTest {

    Note note;

    /**
     * Sets up the test environment before each test.
     * Initializes a new Note object with a title and content.
     */
    @BeforeEach
    public void setUp() {
        note = new Note("Title", "Content");
    }

    /**
     * Tests the setTitle method of the Note class.
     * Ensures that the title is correctly updated.
     */
    @Test
    public void testSetTitle() {
        note.setTitle("New title");
        assertEquals("New title", note.getTitle());
    }

    /**
     * Tests the setContent method of the Note class.
     * Ensures that the content is correctly updated.
     */
    @Test
    public void testSetContent() {
        note.setContent("New content");
        assertEquals("New content", note.getContent());
    }

}