package doc.txt;

import doc.core.Document;
import doc.core.DocumentProcessor;
import doc.core.DocumentProcessingException;

// Implementasi DocumentProcessor untuk dokumen Teks
public class TextDocumentProcessor implements DocumentProcessor {

    @Override
    public void process(Document document) throws DocumentProcessingException {
        // Logika pemrosesan dokumen TXT
        if (document.getContent() == null || document.getContent().isEmpty()) {
            throw new DocumentProcessingException("Teks dokumen kosong!");
        }

        System.out.println("Processing TXT Document:");
        System.out.println("  Title: " + document.getTitle());
        // Menampilkan 50 karakter pertama
        String preview = document.getContent().substring(0, Math.min(document.getContent().length(), 50));
        System.out.println("  Content Preview: " + preview + "...");
        System.out.println("  [LOG] TXT Processor: Successfully analyzed text length.");
    }
}
