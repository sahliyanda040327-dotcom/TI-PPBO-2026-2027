import java.util.Scanner;

public class PembayaranDemo {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan nominal belanja: ");
        double jumlah = input.nextDouble();
        input.close();

        // Validasi: nominal harus lebih dari 0
        if (jumlah <= 0) {
            System.out.println("Nominal belanja harus lebih dari 0.");
            return;
        }

        MetodePembayaran[] daftar = {
                new Tunai(),
                new KartuKredit(),
                new EWallet(),
                new Tunai(),
        };

        MetodePembayaran termurah = null;
        double totalTermurah = Double.MAX_VALUE;

        // Satu perulangan: proses, cek cashback, cari total bersih terkecil
        for (MetodePembayaran m : daftar) {
            System.out.println("------------------------------");
            m.prosesPembayaran(jumlah);

            double cashback = 0;
            if (m instanceof BisaCashback) {
                cashback = ((BisaCashback) m).hitungCashback(jumlah);
                System.out.println("Cashback      : " + cashback);
            }

            double totalBersih = jumlah + m.hitungBiayaAdmin(jumlah) - cashback;
            System.out.println("Total bersih  : " + totalBersih);

            // Jika sama besar, metode yang lebih dulu dipertahankan
            if (totalBersih < totalTermurah) {
                totalTermurah = totalBersih;
                termurah = m;
            }
        }

        System.out.println("==============================");
        System.out.println("Metode termurah: " + termurah.namaMetode
                + " (total bersih " + totalTermurah + ")");
    }
}