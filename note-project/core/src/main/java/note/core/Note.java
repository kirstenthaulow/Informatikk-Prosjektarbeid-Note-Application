package note.core;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Note {

    private String title;
    private String content;
    private LocalDateTime timeStamp;
    private String noteId;

    public Note(String title, String content){
        this.title = title;
        this.content = content;

        LocalDateTime time = LocalDateTime.now();
        this.timeStamp = time;

        this.noteId = String.valueOf(System.currentTimeMillis());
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
    public void setTimeStamp(LocalDateTime timeStamp) {
        this.timeStamp = timeStamp;
    }

    @Override
    public String toString() {
        return title + " | " + timeStamp.format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")) + "\n";
    }

    

    

    



    
    
}
