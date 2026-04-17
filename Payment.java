public class Payment {

    // ! METHOD UMUM: memproses pembayaran biasa
    public void process(int amount) {
        System.out.println("Memproses pembayaran umum: Rp " + amount);
    }

    // ! OVERLOADING: method dengan parameter tambahan (promo)
    public void process(int amount, String promoCode) {
        System.out.println("Memproses pembayaran: Rp " + amount + " dengan diskon kode " + promoCode);
    }
}