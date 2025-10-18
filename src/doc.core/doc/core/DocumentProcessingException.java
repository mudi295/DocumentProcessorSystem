package doc.core;

// Pengecualian Kustom untuk Menangani Error Pemrosesan
public class DocumentProcessingException extends Exception {
    public DocumentProcessingException(String message) {
        super(message);
    }
}
