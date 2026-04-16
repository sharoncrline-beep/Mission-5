public class Payment {

    public void process(int amount) {
        System.out.println("Memproses pembayaran umum: Rp " + amount);
    }

    // OVERLOADING - method process dengan 2 parameter
    public void process(int amount, String promoCode) {
        System.out.println("Memproses pembayaran: Rp " + amount + " dengan diskon kode " + promoCode);
    }
}