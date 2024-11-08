package note.rest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import java.util.Iterator;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

import com.google.gson.Gson;

import note.core.Note;

@WebMvcTest(NoteController.class)
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@ContextConfiguration(classes = { NoteController.class, NoteService.class })
@AutoConfigureMockMvc
public class NoteControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private Gson gson;

    private Note note1;
    private Note note2;
    private Note note3;
    private Iterator<Note> it;

    @BeforeEach
    public void setup() throws Exception {
        // Initialize some notes
        note1 = new Note();
        note1.setTitle("Shopping List");
        note1.setContent("Buy milk, eggs, and bread.");

        note2 = new Note();
        note2.setTitle("Workout Plan");
        note2.setContent("Push-ups, Squats, and Running.");

        note3 = new Note();
        note3.setTitle("Recipe");
        note3.setContent("2 cups flour, 1 cup sugar.");

        setupDefaultNotes();
    }

    @Test
    public void testGetAllNotes() throws Exception {
        List<Note> notes = getNotes("/note-project/notes");
        assertEquals(2, notes.size());
        it = notes.iterator();
        assertEquals("Shopping List", it.next().getTitle());
        assertEquals("Workout Plan", it.next().getTitle());
    }

    @Test
    public void testCreateNote() throws Exception {
        // Add a new note (recipe)
        mockMvc.perform(MockMvcRequestBuilders.post("/note-project/notes")
                .contentType(MediaType.APPLICATION_JSON)
                .content(gson.toJson(note3)))
                .andExpect(MockMvcResultMatchers.status().isCreated())
                .andReturn();

        // Check if the note was added
        List<Note> notes = getNotes("/note-project/notes");
        assertEquals(3, notes.size());
    }

    @Test
    public void testDeleteNote() throws Exception {
        // Delete Workout Plan
        mockMvc.perform(MockMvcRequestBuilders.delete("/note-project/notes/title/" + note2.getTitle())
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andReturn();

        // Check if the note was deleted
        List<Note> notes = getNotes("/note-project/notes");
        assertEquals(1, notes.size());
        assertEquals("Shopping List", notes.get(0).getTitle());
    }

    @Test
    public void testUpdateNote() throws Exception {
        // Update content of Shopping List
        note1.setContent("Buy milk, eggs, bread, and coffee.");

        mockMvc.perform(MockMvcRequestBuilders.put("/note-project/notes/title/" + note1.getTitle())
                .contentType(MediaType.APPLICATION_JSON)
                .content(gson.toJson(note1)))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andReturn();

        // Verify update
        Note updatedNote = getNotes("/note-project/notes/title/" + note1.getTitle()).get(0);
        assertEquals("Buy milk, eggs, bread, and coffee.", updatedNote.getContent());
    }

    @Test
    public void testGetNoteByTitle() throws Exception {
        Note fetchedNote = getNotes("/note-project/notes/title/Shopping%20List").get(0);
        assertEquals("Shopping List", fetchedNote.getTitle());
        assertEquals("Buy milk, eggs, and bread.", fetchedNote.getContent());
    }

    private List<Note> getNotes(String url) {
        String jsonNotes;
        try {
            jsonNotes = mockMvc.perform(MockMvcRequestBuilders.get(url)
                    .accept(MediaType.APPLICATION_JSON))
                    .andExpect(MockMvcResultMatchers.status().isOk())
                    .andReturn()
                    .getResponse()
                    .getContentAsString();
        } catch (Exception e) {
            throw new RuntimeException("Could not fetch notes", e);
        }
        return List.of(gson.fromJson(jsonNotes, Note[].class));
    }

    private void setupDefaultNotes() throws Exception {
        // Add note1
        mockMvc.perform(MockMvcRequestBuilders.post("/note-project/notes")
                .contentType(MediaType.APPLICATION_JSON)
                .content(gson.toJson(note1)))
                .andExpect(MockMvcResultMatchers.status().isCreated())
                .andReturn();
    
        // Add note2
        mockMvc.perform(MockMvcRequestBuilders.post("/note-project/notes")
                .contentType(MediaType.APPLICATION_JSON)
                .content(gson.toJson(note2)))
                .andExpect(MockMvcResultMatchers.status().isCreated())
                .andReturn();
    }
    
}
