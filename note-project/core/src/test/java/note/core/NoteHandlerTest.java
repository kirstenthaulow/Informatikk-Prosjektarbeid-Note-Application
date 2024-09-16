package note.core;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.IOException;
import static org.junit.jupiter.api.Assertions.*;

class NoteHandlerTest {

    private NoteHandler noteHandler;
    private File tempFile;

    @BeforeEach
    void setUp() throws IOException {
        // Oppretter en midlertidig fil for testing
        tempFile = File.createTempFile("testNote", ".txt");
        // Sørg for at filen slettes når JVM avsluttes
        tempFile.deleteOnExit();

        noteHandler = new NoteHandler();
    }

    @AfterEach
    void tearDown() {
        // Sletter den midlertidige filen etter hver test
        if (tempFile.exists()) {
            tempFile.delete();
        }
    }

    @Test
    void testWriteAndReadAllNotes() {
        String testNote = "Dette er en testnotat.";
        
        // Tester skriveoperasjonen
        assertDoesNotThrow(() -> noteHandler.write(testNote, tempFile.getAbsolutePath()));

        // Tester leseoperasjonen
        String content = noteHandler.readAllNotes(tempFile.getAbsolutePath());
        assertTrue(content.contains(testNote), "Innholdet skal inneholde den skrevne notaten.");
    }

    @Test
    void testReadFromEmptyFile() {
        // Leser fra en tom fil
        String content = noteHandler.readAllNotes(tempFile.getAbsolutePath());
        assertEquals("", content, "Innholdet skal være tomt for en nyopprettet fil.");
    }
}

