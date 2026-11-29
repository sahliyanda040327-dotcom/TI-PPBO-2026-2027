// Admin tetap 1000, cashback 5% maksimal 20000
public class EWallet extends MetodePembayaran implements BisaCashback {
    public EWallet() {
        super("EWallet");
    }

    @Override
    public double hitungBiayaAdmin(double jumlah) {
        return 1000;
    }

    @Override
    public double hitungCashback(double jumlah) {
        return Math.min(jumlah * 0.05, 20000);
    }
}