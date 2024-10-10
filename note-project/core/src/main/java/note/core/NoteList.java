package note.core;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class NoteList {
    
    private List<Note> noteList = new ArrayList<>();

    /**
     * Add note to list of notes
     * 
     * @param note
     */
    public void addNote(Note note){
        if (note == null){
            throw new IllegalArgumentException("Note is null");
        }
        if (noteList.contains(note)){
            throw new IllegalArgumentException("NoteList already contains note");
        }
        noteList.add(note);
    }

    /**
     * Remove note from list of notes
     * 
     * @param note
     */
    public void removeNote(Note note){
        if (!noteList.contains(note)){
            throw new IllegalArgumentException("Note not in note list");
        }
        noteList.remove(note);
    }

    /**
     * 
     * @return list of notes
     */
    public List<Note> getNoteList() {
        return new ArrayList<>(noteList);
    }

    /**
     * Filter list of notes by search term
     * 
     * @param notes
     * @param searchTerm
     * @return filtered list
     */
    public List<Note> filterNotes(List<Note> notes, String searchTerm){
        return notes.stream()
                .filter(note -> note.getContent().toLowerCase().contains(searchTerm.toLowerCase()))
                .collect(Collectors.toList());
    }

   
    
}
