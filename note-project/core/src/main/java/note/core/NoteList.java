package note.core;

import java.util.ArrayList;
import java.util.List;

/**
 * A class representing a list of notes.
 */
public class NoteList {

    private List<Note> noteList = new ArrayList<>();

    /**
     * Adds a note to the list of notes.
     * 
     * @param note the note to be added
     * @throws IllegalArgumentException if the note is null or already exists in the
     *                                  list
     */
    public void addNote(Note note) {
        if (note == null) {
            throw new IllegalArgumentException("Note is null");
        }
        if (noteList.contains(note)) {
            throw new IllegalArgumentException("NoteList already contains note");
        }
        noteList.add(note);
    }

    /**
     * Removes a note from the list of notes.
     * 
     * @param note the note to be removed
     * @throws IllegalArgumentException if the note does not exist in the list
     */
    public void removeNote(Note note) {
        if (!noteList.contains(note)) {
            throw new IllegalArgumentException("Note not in note list");
        }
        noteList.remove(note);
    }

    /**
     * Returns a copy of the list of notes.
     * 
     * @return a list of notes
     */
    public List<Note> getNoteList() {
        return new ArrayList<>(noteList);
    }

}
