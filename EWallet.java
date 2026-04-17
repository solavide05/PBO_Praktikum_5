public class EWallet extends Payment {

    // ! OVERRIDING: method dari superclass diubah sesuai E-Wallet
    @Override
    public void process(int amount) {
        System.out.println("Memotong saldo E-Wallet sebesar Rp " + amount + "... Suksess!");
    }

    // ! METHOD KHUSUS: hanya dimiliki oleh EWallet
    public void inputPin() {
        System.out.println("Memasukkan 6 digit PIN E-Wallet...");
    }
}