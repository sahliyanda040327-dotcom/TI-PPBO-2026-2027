// Kerangka umum semua metode pembayaran
public abstract class MetodePembayaran {
    protected String namaMetode;

    public MetodePembayaran(String namaMetode) {
        this.namaMetode = namaMetode;
    }

    // Wajib diisi subclass: aturan biaya admin berbeda-beda
    public abstract double hitungBiayaAdmin(double jumlah);

    // Menampilkan rincian pembayaran
    public void prosesPembayaran(double jumlah) {
        double biayaAdmin = hitungBiayaAdmin(jumlah);
        System.out.println("Metode        : " + namaMetode);
        System.out.println("Jumlah belanja: " + jumlah);
        System.out.println("Biaya admin   : " + biayaAdmin);
        System.out.println("Total dibayar : " + (jumlah + biayaAdmin));
    }
}