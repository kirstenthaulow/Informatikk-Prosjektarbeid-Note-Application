

package note.access;

import note.core.Note;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.util.List;
import java.util.Optional;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

public class DataAccessLayerTest {

    private DataAccessLayer dataAccessLayer;
    private HttpURLConnection mockConnection;


    @BeforeEach
    public void setUp() throws IOException {
        dataAccessLayer = Mockito.spy(new DataAccessLayer());
        mockConnection = mock(HttpURLConnection.class);

        // Mock oppsett for HttpURLConnection
        doReturn(mockConnection).when(dataAccessLayer).setupConnection(anyString(), anyString());

        // Mock OutputStream
        java.io.OutputStream mockOutputStream = mock(java.io.OutputStream.class);
        when(mockConnection.getOutputStream()).thenReturn(mockOutputStream);
    }

    @Test
    public void testAddNoteSuccess() throws IOException {
        Note note = new Note();
        note.setTitle("Test Note");
        note.setContent("This is a test note.");

        when(mockConnection.getResponseCode()).thenReturn(HttpURLConnection.HTTP_CREATED);

        String result = dataAccessLayer.addNote(note);

        assertThat(result, is("CREATED"));
    }

    @Test
    public void testAddNoteConflict() throws IOException {
        Note note = new Note();
        note.setTitle("Test Note");
        note.setContent("This is a test note.");

        when(mockConnection.getResponseCode()).thenReturn(HttpURLConnection.HTTP_CONFLICT);

        String result = dataAccessLayer.addNote(note);

        assertThat(result, is("CONFLICT"));
    }

    @Test
    public void testAddNoteError() throws IOException {
        Note note = new Note();
        note.setTitle("Test Note");
        note.setContent("This is a test note.");

        when(mockConnection.getResponseCode()).thenReturn(HttpURLConnection.HTTP_BAD_REQUEST);

        String result = dataAccessLayer.addNote(note);

        assertThat(result, is("ERROR"));
    }

    @Test
    public void testGetAllNotesSuccess() throws IOException {
        String jsonResponse = "[{\"title\":\"Note 1\",\"content\":\"Content 1\"},{\"title\":\"Note 2\",\"content\":\"Content 2\"}]";
        when(mockConnection.getResponseCode()).thenReturn(HttpURLConnection.HTTP_OK);
        when(mockConnection.getInputStream()).thenReturn(new java.io.ByteArrayInputStream(jsonResponse.getBytes()));

        List<Note> notes = dataAccessLayer.getAllNotes();

        assertThat(notes, hasSize(2));
        assertThat(notes.get(0).getTitle(), is("Note 1"));
        assertThat(notes.get(1).getTitle(), is("Note 2"));
    }

    @Test
    public void testGetAllNotesError() throws IOException {
        when(mockConnection.getResponseCode()).thenReturn(HttpURLConnection.HTTP_BAD_REQUEST);

        List<Note> notes = dataAccessLayer.getAllNotes();

        assertThat(notes, is(empty()));
    }

    @Test
    public void testGetNoteByTitleSuccess() throws IOException {
        String jsonResponse = "{\"title\":\"Test Note\",\"content\":\"This is a test note.\"}";
        when(mockConnection.getResponseCode()).thenReturn(HttpURLConnection.HTTP_OK);
        when(mockConnection.getInputStream()).thenReturn(new java.io.ByteArrayInputStream(jsonResponse.getBytes()));

        Optional<Note> note = dataAccessLayer.getNoteByTitle("Test Note");

        assertThat(note.isPresent(), is(true));
        assertThat(note.get().getTitle(), is("Test Note"));
    }

    @Test
    public void testGetNoteByTitleNotFound() throws IOException {
        when(mockConnection.getResponseCode()).thenReturn(HttpURLConnection.HTTP_NOT_FOUND);

        Optional<Note> note = dataAccessLayer.getNoteByTitle("Nonexistent Note");

        assertThat(note.isPresent(), is(false));
    }

    @Test
    public void testUpdateNoteSuccess() throws IOException {
        Note updatedNote = new Note();
        updatedNote.setTitle("Updated Note");
        updatedNote.setContent("This is an updated note.");

        when(mockConnection.getResponseCode()).thenReturn(HttpURLConnection.HTTP_OK);

        boolean result = dataAccessLayer.updateNote("Test Note", updatedNote);

        assertThat(result, is(true));
    }

    @Test
    public void testUpdateNoteError() throws IOException {
        Note updatedNote = new Note();
        updatedNote.setTitle("Updated Note");
        updatedNote.setContent("This is an updated note.");

        when(mockConnection.getResponseCode()).thenReturn(HttpURLConnection.HTTP_BAD_REQUEST);

        boolean result = dataAccessLayer.updateNote("Test Note", updatedNote);

        assertThat(result, is(false));
    }

    @Test
    public void testDeleteNoteByTitleSuccess() throws IOException {
        when(mockConnection.getResponseCode()).thenReturn(HttpURLConnection.HTTP_OK);

        boolean result = dataAccessLayer.deleteNoteByTitle("Test Note");

        assertThat(result, is(true));
    }

    @Test
    public void testDeleteNoteByTitleError() throws IOException {
        when(mockConnection.getResponseCode()).thenReturn(HttpURLConnection.HTTP_BAD_REQUEST);

        boolean result = dataAccessLayer.deleteNoteByTitle("Test Note");

        assertThat(result, is(false));
    }
}

