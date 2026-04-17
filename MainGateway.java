public class MainGateway {
    public static void main(String[] args) {

        // ! UPCASTING: objek EWallet dan CreditCard dimasukkan ke tipe Payment
        Payment[] payments = {
            new EWallet(),     // ! UPCASTING: EWallet -> Payment
            new CreditCard()   // ! UPCASTING: CreditCard -> Payment
        };

        // ! LOOPING: menjalankan polymorphism
        for (Payment p : payments) {

            // ! POLYMORPHISM: method yang dipanggil sesuai objek asli
            p.process(100000);

            // ! CEK TIPE ASLI OBJEK
            if (p instanceof EWallet) {

                // ! DOWNCASTING: Payment dikembalikan ke EWallet
                EWallet ew = (EWallet) p; // ! DOWNCASTING: Payment -> EWallet

                // ! MEMANGGIL METHOD KHUSUS
                ew.inputPin();
            }
        }
    }
}