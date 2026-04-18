public class MainGateway {

    public static void main(String[] args) {

        //!UPCASTING - objek EWallet dan CreditCard disimpan dalam array bertipe Payment
        Payment[] gateways = { new EWallet(), new CreditCard() };

        for (Payment p : gateways) {

            p.process(100000);

            // Cek instanceof, jika EWallet lakukan DOWNCASTING lalu panggil inputPin()
            if (p instanceof EWallet) {

                //!DOWNCASTING - kembalikan tipe Payment ke EWallet
                EWallet ew = (EWallet) p;
                ew.inputPin();
            }
        }
    }
}