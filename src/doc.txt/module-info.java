module doc.txt {
    // Membutuhkan modul inti untuk mengakses DocumentProcessor dan Document
    requires doc.core;

    // Menyediakan implementasi (provider) untuk service DocumentProcessor
    provides doc.core.DocumentProcessor with doc.txt.TextDocumentProcessor;
}
