package note.rest;

import note.core.Note;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

/**
 * REST controller for managing notes.
 */
@RestController
@RequestMapping("/note-project")
public class NoteController {

    @Autowired
    private NoteService noteService;

    /**
     * Retrieves all notes.
     *
     * @return ResponseEntity with a list of all notes and HTTP status 200 (OK).
     */
    @GetMapping("/notes")
    public ResponseEntity<List<Note>> getAllNotes() {
        List<Note> notes = noteService.getAllNotes();
        return ResponseEntity.ok(notes);
    }

    /**
     * Retrieves a note by its title.
     *
     * @param title The title of the note to retrieve.
     * @return ResponseEntity with the note and HTTP status 200 (OK) if found,
     *         or HTTP status 404 (Not Found) if the note does not exist.
     */
    @GetMapping("/notes/title/{title}")
    public ResponseEntity<Note> getNoteByTitle(@PathVariable String title) {
        Optional<Note> note = noteService.getNoteByTitle(title);
        return note.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    /**
     * Creates a new note.
     *
     * @param newNote The note to create.
     * @return ResponseEntity with a success message and HTTP status 201 (Created)
     *         if the note is created,
     *         or HTTP status 409 (Conflict) if a note with the same title already
     *         exists.
     */
    @PostMapping("/notes")
    public ResponseEntity<String> createNote(@RequestBody Note newNote) {
        if (noteService.saveNote(newNote)) {
            return ResponseEntity.status(HttpStatus.CREATED).body("Note created successfully");
        } else {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Note with this title already exists.");
        }
    }

    /**
     * Updates an existing note by its title.
     *
     * @param title       The title of the note to update.
     * @param updatedNote The updated note.
     * @return ResponseEntity with a success message and HTTP status 200 (OK) if the
     *         note is updated.
     */
    @PutMapping("/notes/title/{title}")
    public ResponseEntity<String> updateNote(@PathVariable String title, @RequestBody Note updatedNote) {
        noteService.updateNoteByTitle(title, updatedNote);
        return ResponseEntity.ok("Note updated successfully");
    }

    /**
     * Deletes a note by its title.
     *
     * @param title The title of the note to delete.
     * @return ResponseEntity with a success message and HTTP status 200 (OK) if the
     *         note is deleted,
     *         or HTTP status 404 (Not Found) if the note does not exist.
     */
    @DeleteMapping("/notes/title/{title}")
    public ResponseEntity<String> deleteNoteByTitle(@PathVariable String title) {
        boolean deleted = noteService.deleteNoteByTitle(title);
        if (deleted) {
            return ResponseEntity.ok("Note deleted successfully");
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}