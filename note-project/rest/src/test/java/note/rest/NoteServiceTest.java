package note.rest;

import note.core.Note;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class NoteServiceTest {
    private NoteService noteService;
    private File tempFile;

    @BeforeEach
    void setUp() throws IOException {
        tempFile = File.createTempFile("test-notes", ".json");
        noteService = new NoteService();

        noteService.setFileName(tempFile.getAbsolutePath());
    }

    /**
     * Verifies that the list of notes is empty when the file is new.
     * Asserts that the list of notes is empty.
     */
    @Test
    void testGetAllNotes_EmptyFile() {
        List<Note> notes = noteService.getAllNotes();
        assertTrue(notes.isEmpty(), "Notes list should be empty for a new file");
    }

    /**
     * Tests saving a new note and handling of duplicate notes.
     * Saves a note and verifies that it is added. Attempts to save the same note
     * again and verifies that it fails.
     */
    @Test
    void testSaveNote() {
        Note note = new Note();
        note.setTitle("Test Note");
        note.setContent("This is a test note");

        // Save the note for the first time
        boolean firstSaveResult = noteService.saveNote(note);
        assertTrue(firstSaveResult, "First save should succeed");

        List<Note> notes = noteService.getAllNotes();
        assertEquals(1, notes.size(), "There should be one note in the list");
        assertEquals("Test Note", notes.get(0).getTitle());

        // Attempt to save the same note again
        boolean secondSaveResult = noteService.saveNote(note);
        assertFalse(secondSaveResult, "Second save should fail because the note already exists");

        // Verify that the list still contains only one note
        notes = noteService.getAllNotes();
        assertEquals(1, notes.size(), "There should still be only one note in the list");
    }

    /**
     * Verifies retrieval of a note by its title when it exists.
     * Saves a note and retrieves it by title. Asserts that the note is found and
     * the title matches.
     */
    @Test
    void testGetNoteByTitle_Found() {
        Note note = new Note();
        note.setTitle("Find Me");
        note.setContent("Content");

        noteService.saveNote(note);

        Optional<Note> foundNote = noteService.getNoteByTitle("Find Me");
        assertTrue(foundNote.isPresent(), "Note with title 'Find Me' should be found");
        assertEquals("Find Me", foundNote.get().getTitle());
    }

    /**
     * Verifies retrieval of a note by its title when it does not exist.
     * Attempts to retrieve a non-existent note by title. Asserts that the note is
     * not found.
     */
    @Test
    void testGetNoteByTitle_NotFound() {
        Optional<Note> foundNote = noteService.getNoteByTitle("Nonexistent");
        assertFalse(foundNote.isPresent(), "Note with title 'Nonexistent' should not be found");
    }

    /**
     * Verifies updating an existing note by its title.
     * Saves a note, updates its title and content, and verifies that the updated
     * note is found with the new title and content.
     */
    @Test
    void testUpdateNoteByTitle() {
        Note note = new Note();
        note.setTitle("Original Title");
        note.setContent("Original Content");

        noteService.saveNote(note);

        Note updatedNote = new Note();
        updatedNote.setTitle("Updated Title");
        updatedNote.setContent("Updated Content");

        noteService.updateNoteByTitle("Original Title", updatedNote);

        Optional<Note> foundNote = noteService.getNoteByTitle("Updated Title");
        assertTrue(foundNote.isPresent(), "Updated note should be found with new title");
        assertEquals("Updated Content", foundNote.get().getContent());
    }

    /**
     * Verifies deletion of a note by its title.
     * Saves a note, deletes it by title, and verifies that the note is deleted and
     * cannot be found.
     */
    @Test
    void testDeleteNoteByTitle() {
        Note note = new Note();
        note.setTitle("Delete Me");
        note.setContent("This note should be deleted");

        noteService.saveNote(note);

        boolean deleted = noteService.deleteNoteByTitle("Delete Me");
        assertTrue(deleted, "Note with title 'Delete Me' should be deleted");

        Optional<Note> foundNote = noteService.getNoteByTitle("Delete Me");
        assertFalse(foundNote.isPresent(), "Deleted note should not be found");
    }
}