package doc.app;

import doc.core.Document;
import doc.core.DocumentProcessor;
import doc.core.DocumentProcessingException;
import java.util.ServiceLoader;

public class MainApp {
    public static void main(String[] args) {
        System.out.println("--- Sistem Pengolah Dokumen Multi-Format ---");

        // 1. Membuat contoh dokumen
        Document testDocument = new Document(
            "Laporan Akhir Tahun 2025",
            "Ini adalah konten dari laporan yang sangat penting dan berisi data-data keuangan yang perlu diolah dan dianalisis lebih lanjut oleh sistem."
        );

        // 2. Menggunakan ServiceLoader (JPMS Plug-ability)
        ServiceLoader<DocumentProcessor> loader = ServiceLoader.load(DocumentProcessor.class);
        
        boolean foundProcessor = false;
        
        // 3. Iterasi melalui semua prosesor yang ditemukan (termasuk doc.txt)
        for (DocumentProcessor processor : loader) {
            foundProcessor = true;
            System.out.println("\nMemuat Processor: " + processor.getClass().getName());
            try {
                // Memanggil proses pemrosesan
                processor.process(testDocument);
            } catch (DocumentProcessingException e) {
                System.err.println("Gagal memproses dokumen: " + e.getMessage());
            }
        }

        if (!foundProcessor) {
            System.out.println("\nTidak ada DocumentProcessor yang ditemukan. Pastikan modul implementasi telah dikompilasi dan dihubungkan.");
        }

        System.out.println("\nProses selesai.");
    }
}
