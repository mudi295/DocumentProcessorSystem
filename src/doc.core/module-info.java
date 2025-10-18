module doc.core {
    // Mengekspor paket doc.core agar dapat diakses oleh modul lain
    exports doc.core;

    // Mendefinisikan antarmuka DocumentProcessor sebagai 'service'
    // agar ServiceLoader di modul doc.app tahu service apa yang dicari
    uses doc.core.DocumentProcessor;
}
