package note.core;

import java.time.LocalDateTime;

public class Note {

    private String title;
    private String content;
    private LocalDateTime timeStamp;

    public Note(String title, String content) {
        this.title = title;
        this.content = content;
        this.timeStamp = timeStamp.now();
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
        setTimeStamp();
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
        setTimeStamp();
    }

    public LocalDateTime getTimeStamp() {
        return timeStamp;
    }

    public void setTimeStamp() {
        this.timeStamp = timeStamp.now();
    }

    

    



    
    
}
