package doc.core;

// Model Data Dokumen
public class Document {
    private String title;
    private String content;

    // Konstruktor
    public Document(String title, String content) {
        this.title = title;
        this.content = content;
    }

    // Getter
    public String getTitle() { return title; }
    public String getContent() { return content; }

    // Setter (opsional, tergantung kebutuhan)
    public void setTitle(String title) { this.title = title; }
    public void setContent(String content) { this.content = content; }
}
