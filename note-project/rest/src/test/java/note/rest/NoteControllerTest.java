package note.rest;

import static org.junit.jupiter.api.Assertions.assertEquals;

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
        note1 = new Note();
        note1.setTitle("Shopping List");
        note1.setContent("Buy milk, eggs, and bread.");

        note2 = new Note();
        note2.setTitle("Workout Plan");
        note2.setContent("Push-ups, Squats, and Running.");

        note3 = new Note();
        note3.setTitle("Recipe");
        note3.setContent("2 cups flour, 1 cup sugar.");

        clearNotes();
        setupDefaultNotes();
    }

    /**
     * Verifies retrieval of all notes.
     * Sends a GET request to /note-project/notes and checks that the response
     * contains three notes with the correct titles.
     */
    @Test
    public void testGetAllNotes() throws Exception {
        List<Note> notes = getNotes("/note-project/notes");
        assertEquals(3, notes.size());
        it = notes.iterator();
        assertEquals("Shopping List", it.next().getTitle());
        assertEquals("Workout Plan", it.next().getTitle());
        assertEquals("Recipe", it.next().getTitle());
    }

    /**
     * Tests creation of a new note and handling of duplicate notes.
     * Sends a POST request to /note-project/notes with a duplicate note and expects
     * a 409 Conflict status.
     * Verifies that the note count remains the same.
     */
    @Test
    public void testCreateNote() throws Exception {
        Note duplicateNote = new Note();
        duplicateNote.setTitle("Shopping List");
        duplicateNote.setContent("Buy milk, eggs, and bread.");

        mockMvc.perform(MockMvcRequestBuilders.post("/note-project/notes")
                .contentType(MediaType.APPLICATION_JSON)
                .content(gson.toJson(duplicateNote)))
                .andExpect(MockMvcResultMatchers.status().isConflict())
                .andReturn();

        List<Note> notes = getNotes("/note-project/notes");
        assertEquals(3, notes.size());
    }

    /**
     * Tests deletion of a note and handling of non-existent notes.
     * Sends a DELETE request to /note-project/notes/title/Workout Plan and checks
     * that the note is deleted.
     * Also sends a DELETE request for a non-existent note and expects a 404 Not
     * Found status.
     */
    @Test
    public void testDeleteNote() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.delete("/note-project/notes/title/" + note2.getTitle())
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andReturn();

        List<Note> notes = getNotes("/note-project/notes");
        assertEquals(2, notes.size());
        assertEquals("Shopping List", notes.get(0).getTitle());
        assertEquals("Recipe", notes.get(1).getTitle());

        mockMvc.perform(MockMvcRequestBuilders.delete("/note-project/notes/title/NonExistentNote")
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(MockMvcResultMatchers.status().isNotFound())
                .andReturn();
    }

    /**
     * Verifies updating an existing note.
     * Sends a PUT request to /note-project/notes/title/Shopping List with updated
     * content and checks that the note's content is updated correctly.
     */
    @Test
    public void testUpdateNote() throws Exception {
        note1.setContent("Buy milk, eggs, bread, and coffee.");

        mockMvc.perform(MockMvcRequestBuilders.put("/note-project/notes/title/" + note1.getTitle())
                .contentType(MediaType.APPLICATION_JSON)
                .content(gson.toJson(note1)))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andReturn();

        Note updatedNote = getSingleNote("/note-project/notes/title/" + note1.getTitle());
        assertEquals("Buy milk, eggs, bread, and coffee.", updatedNote.getContent());
    }

    /**
     * Tests retrieval of a note by its title.
     * Sends a GET request to /note-project/notes/title/Recipe and checks that the
     * note's title and content are correct.
     */
    @Test
    public void testGetNoteByTitle() throws Exception {
        Note fetchedNote = getSingleNote("/note-project/notes/title/Recipe");
        assertEquals("Recipe", fetchedNote.getTitle());
        assertEquals("2 cups flour, 1 cup sugar.", fetchedNote.getContent());
    }

    private List<Note> getNotes(String url) throws Exception {
        String jsonNotes = mockMvc.perform(MockMvcRequestBuilders.get(url)
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andReturn()
                .getResponse()
                .getContentAsString();
        return List.of(gson.fromJson(jsonNotes, Note[].class));
    }

    private Note getSingleNote(String url) throws Exception {
        String jsonNote = mockMvc.perform(MockMvcRequestBuilders.get(url)
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andReturn()
                .getResponse()
                .getContentAsString();
        return gson.fromJson(jsonNote, Note.class);
    }

    private void setupDefaultNotes() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.post("/note-project/notes")
                .contentType(MediaType.APPLICATION_JSON)
                .content(gson.toJson(note1)))
                .andExpect(MockMvcResultMatchers.status().isCreated())
                .andReturn();

        mockMvc.perform(MockMvcRequestBuilders.post("/note-project/notes")
                .contentType(MediaType.APPLICATION_JSON)
                .content(gson.toJson(note2)))
                .andExpect(MockMvcResultMatchers.status().isCreated())
                .andReturn();

        mockMvc.perform(MockMvcRequestBuilders.post("/note-project/notes")
                .contentType(MediaType.APPLICATION_JSON)
                .content(gson.toJson(note3)))
                .andExpect(MockMvcResultMatchers.status().isCreated())
                .andReturn();
    }

    private void clearNotes() throws Exception {
        List<Note> notes = getNotes("/note-project/notes");
        for (Note note : notes) {
            mockMvc.perform(MockMvcRequestBuilders.delete("/note-project/notes/title/" + note.getTitle())
                    .accept(MediaType.APPLICATION_JSON))
                    .andExpect(MockMvcResultMatchers.status().isOk())
                    .andReturn();
        }
    }
}