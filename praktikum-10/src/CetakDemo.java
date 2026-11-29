public class CetakDemo {
    public static void main(String[] args) {
        Cetak[] daftar = {
                new Laporan("Penjualan November"),
                new Struk("TRX-001"),
        };

        for (Cetak c : daftar) {
            c.cetak();
        }
    }
}