package note.core;

public class Note {

    private String title;
    private String content;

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
