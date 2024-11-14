package note.serializers;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonWriter;
import com.google.gson.stream.JsonReader;
import java.io.IOException;
import note.core.Note;

/**
 * Serializer and deserializer for Note using Gson.
 */
public class NoteTypeAdapter extends TypeAdapter<Note> {
    public static final String TITLE_FIELD_NAME = "title";
    public static final String TEXT_FIELD_NAME = "text";

    /**
     * Writes a Note object to the provided JsonWriter.
     *
     * @param jsonWriter the JsonWriter to write the Note object to
     * @param note       the Note object to be written
     * @throws IOException if an I/O error occurs during writing
     */
    @Override
    public void write(JsonWriter jsonWriter, Note note) throws IOException {
        jsonWriter.beginObject();
        jsonWriter.name(TITLE_FIELD_NAME).value(note.getTitle());
        jsonWriter.name(TEXT_FIELD_NAME).value(note.getContent());
        jsonWriter.endObject();
    }

    /**
     * Deserializes a JSON object into a {@link Note} instance.
     *
     * @param jsonReader the {@link JsonReader} to read the JSON data from
     * @return a {@link Note} object with the deserialized data
     * @throws IOException if an I/O error occurs during reading
     */
    @Override
    public Note read(JsonReader jsonReader) throws IOException {
        String title = null;
        String text = null;

        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String name = jsonReader.nextName();
            if (name.equals(TITLE_FIELD_NAME)) {
                title = jsonReader.nextString();
            } else if (name.equals(TEXT_FIELD_NAME)) {
                text = jsonReader.nextString();
            } else {
                jsonReader.skipValue(); // Skip any unknown fields
            }
        }
        jsonReader.endObject();

        // Return the deserialized Note object
        return new Note(title, text);
    }
}
