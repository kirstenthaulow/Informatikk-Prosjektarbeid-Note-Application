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
       /**
     * Constructs a new Note with the specified title and content.
     *
     * @param title   the title of the note
     * @param content the content of the note
     */
    public Note(String title, String content){
        this.title = title;
        this.content = content;
    }

    /**
     * Returns the title of the note.
     *
     * @return the title of the note
     */
    public String getTitle() {
        return title;
    }

    /**
     * Sets the title of the note.
     *
     * @param title the new title of the note
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * Returns the content of the note.
     *
     * @return the content of the note
     */
    public String getContent() {
        return content;
    }

    /**
     * Sets the content of the note.
     *
     * @param content the new content of the note
     */
    public void setContent(String content) {
        this.content = content;
    }

    /**
     * Returns a string representation of the note.
     * The string consists of the title followed by a newline character.
     *
     * @return a string representation of the note
     */
    @Override
    public String toString() {
        return title + "\n";
    }

}
