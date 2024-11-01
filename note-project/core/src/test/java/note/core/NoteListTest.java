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

}
