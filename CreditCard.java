public class CreditCard extends Payment {

    // ! OVERRIDING: method dari superclass diubah sesuai kartu kredit
    @Override
    public void process(int amount) {
        System.out.println("Menghubungi Bank... Memotong Kartu Kredit Rp " + amount + "... Suksess!");
    }
}