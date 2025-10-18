package doc.core;

// Kontrak (Antarmuka) Pemrosesan Dokumen
public interface DocumentProcessor {
    /**
     * Metode untuk memproses dokumen berdasarkan format spesifik.
     * @param document Objek dokumen yang akan diproses.
     */
    void process(Document document) throws DocumentProcessingException;
}
