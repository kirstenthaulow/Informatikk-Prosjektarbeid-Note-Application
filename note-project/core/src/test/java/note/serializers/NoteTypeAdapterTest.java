
package note.serializers;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import note.core.Note;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class NoteTypeAdapterTest {

    /**
     * Tests the serialization of a Note object to JSON format.
     * 
     * This test creates a Note object with a title and content,
     * then uses Gson with a custom NoteTypeAdapter to serialize
     * the Note object to a JSON string. The test verifies that
     * the resulting JSON string contains the expected title and
     * content fields.
     */
    @Test
    void testSerialization() {
        Note note = new Note("Test Title", "Test Content");
        Gson gson = new GsonBuilder().registerTypeAdapter(Note.class, new NoteTypeAdapter()).create();
        String json = gson.toJson(note);
        assertTrue(json.contains("\"title\":\"Test Title\""));
        assertTrue(json.contains("\"text\":\"Test Content\""));
    }

    /**
     * Tests the deserialization of a JSON string into a Note object.
     * The JSON string contains a title and text, which are expected to be
     * correctly deserialized into the corresponding fields of the Note object.
     * 
     * The test verifies that:
     * - The title of the deserialized Note object matches the expected title.
     * - The content of the deserialized Note object matches the expected content.
     */
    @Test
    void testDeserialization() {
        String json = "{\"title\":\"Test Title\",\"text\":\"Test Content\"}";
        Gson gson = new GsonBuilder().registerTypeAdapter(Note.class, new NoteTypeAdapter()).create();
        Note note = gson.fromJson(json, Note.class);
        assertEquals("Test Title", note.getTitle());
        assertEquals("Test Content", note.getContent());
    }

    /**
     * Tests the deserialization of a JSON string with unknown fields to a Note
     * object.
     * Ensures that the Note object has the expected title and content, and unknown
     * fields are skipped.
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