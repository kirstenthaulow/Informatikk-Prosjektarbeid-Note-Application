package note.core;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDateTime;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class NoteTest {
    
    Note note;

    @BeforeEach
    public void setUp(){
        note = new Note("Title", "Content");
    }

    @Test
    public void testSetTitle(){
        note.setTitle("New title");
        assertEquals("New title", note.getTitle());
    }

    @Test
    public void testSetContent(){
        note.setContent("New content");
        assertEquals("New content", note.getContent());
    }




}