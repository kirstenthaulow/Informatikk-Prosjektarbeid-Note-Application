
package note.serializers;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import note.core.Note;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class NoteTypeAdapterTest {

    @Test
    void testSerialization() {
        Note note = new Note("Test Title", "Test Content");
        Gson gson = new GsonBuilder().registerTypeAdapter(Note.class, new NoteTypeAdapter()).create();
        String json = gson.toJson(note);
        assertTrue(json.contains("\"title\":\"Test Title\""));
        assertTrue(json.contains("\"text\":\"Test Content\""));
    }

    @Test
    void testDeserialization() {
        String json = "{\"title\":\"Test Title\",\"text\":\"Test Content\"}";
        Gson gson = new GsonBuilder().registerTypeAdapter(Note.class, new NoteTypeAdapter()).create();
        Note note = gson.fromJson(json, Note.class);
        assertEquals("Test Title", note.getTitle());
        assertEquals("Test Content", note.getContent());
    }

       /**
     * Tests the deserialization of a JSON string with unknown fields to a Note object.
     * Ensures that the Note object has the expected title and content, and unknown fields are skipped.
     */
    @Test
    void testDeserializationWithUnknownFields() {
        String json = "{\"title\":\"Test Title\",\"text\":\"Test Content\",\"unknownField\":\"Unknown Value\"}";
        Gson gson = new GsonBuilder().registerTypeAdapter(Note.class, new NoteTypeAdapter()).create();
        Note note = gson.fromJson(json, Note.class);
        assertEquals("Test Title", note.getTitle());
        assertEquals("Test Content", note.getContent());
    }
}