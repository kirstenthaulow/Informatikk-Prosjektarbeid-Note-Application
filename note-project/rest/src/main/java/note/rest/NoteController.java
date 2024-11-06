package note.rest;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import note.core.Note;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/note-project")
public class NoteController {

    private final NoteRepository noteRepository;

    public NoteController(NoteRepository noteRepository) {
        this.noteRepository = noteRepository;
    }

    // Get all notes
    @GetMapping("/notes")
    public ResponseEntity<List<Note>> getAllNotes() {
        return ResponseEntity.ok(noteRepository.findAll());
    }

    // Get a specific note by title
    @GetMapping("/notes/title/{title}")
    public ResponseEntity<Note> getNoteByTitle(@PathVariable String title) {
        Optional<Note> note = noteRepository.findByTitleIgnoreCase(title);
        return note.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Create a new note
    @PostMapping("/notes")
    public ResponseEntity<Note> createNote(@RequestBody Note newNote) {
        if (noteRepository.findByTitleIgnoreCase(newNote.getTitle()).isPresent()) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(null);
        }
        noteRepository.save(newNote);
        return ResponseEntity.status(HttpStatus.CREATED).body(newNote);
    }

    // Update a note by title
    @PutMapping("/notes/title/{title}")
    public ResponseEntity<String> updateNote(@PathVariable String title, @RequestBody Note updatedNote) {
        Optional<Note> existingNote = noteRepository.findByTitleIgnoreCase(title);
        if (existingNote.isPresent()) {
            noteRepository.delete(existingNote.get());
            noteRepository.save(updatedNote);
            return ResponseEntity.ok("Note updated successfully");
        }
        return ResponseEntity.notFound().build();
    }

    // Delete a note by title
    @DeleteMapping("/notes/title/{title}")
    public ResponseEntity<String> deleteNoteByTitle(@PathVariable String title) {
        Optional<Note> existingNote = noteRepository.findByTitleIgnoreCase(title);
        if (existingNote.isPresent()) {
            noteRepository.delete(existingNote.get());
            return ResponseEntity.ok("Note deleted successfully");
        }
        return ResponseEntity.notFound().build();
    }
}
