package note.core;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "note")
public class Note {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String content;

    public Note(){}
    public Note(String title, String content){
        this.title = title;
        this.content = content;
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

    @Override
    public String toString() {
        return title + "\n";
    }
}
