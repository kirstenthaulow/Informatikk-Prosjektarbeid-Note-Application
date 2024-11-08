package note.rest;

import note.core.Note;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import java.util.Arrays;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(NoteController.class)
public class NoteControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private NoteService noteService;

    @Autowired
    private WebApplicationContext webApplicationContext;

    @BeforeEach
    public void setup() {
        mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();
    }

    @Test
    public void testGetAllNotes() throws Exception {
        Note note1 = new Note();
        note1.setTitle("Note 1");
        note1.setContent("Content 1");

        Note note2 = new Note();
        note2.setTitle("Note 2");
        note2.setContent("Content 2");

        Mockito.when(noteService.getAllNotes()).thenReturn(Arrays.asList(note1, note2));

        mockMvc.perform(get("/note-project/notes"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].title").value("Note 1"))
                .andExpect(jsonPath("$[1].title").value("Note 2"));
    }

    @Test
    public void testGetNoteByTitle_Found() throws Exception {
        Note note = new Note();
        note.setTitle("Test Note");
        note.setContent("Test Content");

        Mockito.when(noteService.getNoteByTitle(anyString())).thenReturn(Optional.of(note));

        mockMvc.perform(get("/note-project/notes/title/Test Note"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Test Note"))
                .andExpect(jsonPath("$.content").value("Test Content"));
    }

    @Test
    public void testGetNoteByTitle_NotFound() throws Exception {
        Mockito.when(noteService.getNoteByTitle(anyString())).thenReturn(Optional.empty());

        mockMvc.perform(get("/note-project/notes/title/Nonexistent"))
                .andExpect(status().isNotFound());
    }

    @Test
    public void testCreateNote_Success() throws Exception {
        Note note = new Note();
        note.setTitle("New Note");
        note.setContent("New Content");

        Mockito.when(noteService.saveNote(any(Note.class))).thenReturn(true);

        mockMvc.perform(post("/note-project/notes")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"title\":\"New Note\",\"content\":\"New Content\"}"))
                .andExpect(status().isCreated())
                .andExpect(content().string("Note created successfully"));
    }

    @Test
    public void testCreateNote_Conflict() throws Exception {
        Note note = new Note();
        note.setTitle("Existing Note");
        note.setContent("Existing Content");

        Mockito.when(noteService.saveNote(any(Note.class))).thenReturn(false);

        mockMvc.perform(post("/note-project/notes")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"title\":\"Existing Note\",\"content\":\"Existing Content\"}"))
                .andExpect(status().isConflict())
                .andExpect(content().string("Note with this title already exists."));
    }

    @Test
    public void testUpdateNote() throws Exception {
        Note updatedNote = new Note();
        updatedNote.setTitle("Updated Note");
        updatedNote.setContent("Updated Content");

        mockMvc.perform(put("/note-project/notes/title/Existing Note")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"title\":\"Updated Note\",\"content\":\"Updated Content\"}"))
                .andExpect(status().isOk())
                .andExpect(content().string("Note updated successfully"));
    }

    @Test
    public void testDeleteNoteByTitle_Success() throws Exception {
        Mockito.when(noteService.deleteNoteByTitle(anyString())).thenReturn(true);

        mockMvc.perform(delete("/note-project/notes/title/Delete Me"))
                .andExpect(status().isOk())
                .andExpect(content().string("Note deleted successfully"));
    }

    @Test
    public void testDeleteNoteByTitle_NotFound() throws Exception {
        Mockito.when(noteService.deleteNoteByTitle(anyString())).thenReturn(false);

        mockMvc.perform(delete("/note-project/notes/title/Nonexistent"))
                .andExpect(status().isNotFound());
    }
}