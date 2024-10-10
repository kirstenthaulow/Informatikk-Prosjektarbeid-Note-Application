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

public class NoteListTest {
    
    private NoteList noteList;

    @BeforeEach
    public void setUp(){
        noteList = new NoteList();
    }

    @Test
    public void testAddNote(){

        Note note = new Note("Test", "Test content");
        noteList.addNote(note);
        assertTrue(noteList.getNoteList().contains(note)); //tests if the list contains the note
        assertThrows(IllegalArgumentException.class, () -> noteList.addNote(null));
        assertThrows(IllegalArgumentException.class, () -> noteList.addNote(note));
    }

    @Test
    public void testRemoveNote(){
        Note note = new Note("Test", "Test content");
        noteList.addNote(note);
        noteList.removeNote(note);
        assertFalse(noteList.getNoteList().contains(note));
        assertThrows(IllegalArgumentException.class, () -> noteList.removeNote(note));
    }

    @Test
    public void testFilterNotes(){
        Note note = new Note("Test", "Remember to finish the project report by Friday.");
        Note note2 = new Note("Test2", "Lunch meeting with the marketing team at 1 PM.");
        Note note3 = new Note("Test3", "For lunch, buy milk, bread, and eggs from the grocery store.");
        Note note4 = new Note("Test4", "Plan vacation itinerary for next summer.");

        noteList.addNote(note);
        noteList.addNote(note2);
        noteList.addNote(note3);
        noteList.addNote(note4);

        List<Note> filteredNotes = noteList.filterNotes(noteList.getNoteList(), "Meeting");
        assertEquals(1, filteredNotes.size());
        assertEquals("Lunch meeting with the marketing team at 1 PM.", filteredNotes.get(0).getContent());

        List<Note> filteredNotes2 = noteList.filterNotes(noteList.getNoteList(), "Lunch");
        assertEquals(2, filteredNotes2.size());
        assertEquals("Lunch meeting with the marketing team at 1 PM.", filteredNotes2.get(0).getContent());
        assertEquals("For lunch, buy milk, bread, and eggs from the grocery store.", filteredNotes2.get(1).getContent());

        List<Note> filteredNotes3 = noteList.filterNotes(noteList.getNoteList(), "NotInText");
        assertEquals(0, filteredNotes3.size());

    }
}
