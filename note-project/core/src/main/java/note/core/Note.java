package note.core;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Note {

    private String title;
    private String content;
    private LocalDateTime timeStamp;
    private String noteId;

    public Note(String title, String content) {
        this.title = title;
        this.content = content;
        this.timeStamp = LocalDateTime.now();
    }

    public Note(String title, String content, LocalDateTime timeStamp, String noteId){
        this.title = title;
        this.content = content;
        this.timeStamp = timeStamp;
        this.noteId = noteId;
    }

    /**
     * Set note id
     * 
     * @param noteId
     */
    public void setId(String noteId) {
        this.noteId = noteId;
    }
    

    /** 
     * @return the note id
     */
    public String getId() {
        return noteId;
    }

    /**
     * 
     * @return title of note
     */
    public String getTitle() {
        return title;
    }

    /**
     * Set title of note and update timestamp
     * 
     * @param title
     */
    public void setTitle(String title) {
        this.title = title;
        setTimeStamp();
    }

    /**
     * 
     * @return content of note
     */
    public String getContent() {
        return content;
    }

    /**
     * Set content of note and update timestamp
     * 
     * @param content
     */
    public void setContent(String content) {
        this.content = content;
        setTimeStamp();
    }

    /**
     * 
     * @return timestamp of latest change to note
     */
    public LocalDateTime getTimeStamp() {
        return timeStamp;
    }

    /**
     * Update timestamp
     */
    public void setTimeStamp() {
        this.timeStamp = LocalDateTime.now();
    }

    @Override
    public String toString() {
        return title + " | " + content + " | " + timeStamp.format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss")) + "\n";
    }

    

    

    



    
    
}
