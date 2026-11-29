public class Struk implements Cetak {
    private String nomor;

    public Struk(String nomor) {
        this.nomor = nomor;
    }

    @Override
    public void cetak() {
        System.out.println("Mencetak struk nomor: " + nomor);
    }
}
