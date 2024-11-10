package note.rest;

import note.core.Note;
import note.rest.NoteService;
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

@RestController
@RequestMapping("/note-project")
public class NoteController {

    @Autowired
    private NoteService noteService;

    @GetMapping("/notes")
    public ResponseEntity<List<Note>> getAllNotes() {
        List<Note> notes = noteService.getAllNotes();
        return ResponseEntity.ok(notes);
    }

    @GetMapping("/notes/title/{title}")
    public ResponseEntity<Note> getNoteByTitle(@PathVariable String title) {
        Optional<Note> note = noteService.getNoteByTitle(title);
        return note.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping("/notes")
    public ResponseEntity<String> createNote(@RequestBody Note newNote) {
        if (noteService.saveNote(newNote)) {
            return ResponseEntity.status(HttpStatus.CREATED).body("Note created successfully");
        } else {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Note with this title already exists.");
        }
    }

    @PutMapping("/notes/title/{title}")
    public ResponseEntity<String> updateNote(@PathVariable String title, @RequestBody Note updatedNote) {
        noteService.updateNoteByTitle(title, updatedNote);
        return ResponseEntity.ok("Note updated successfully");
    }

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