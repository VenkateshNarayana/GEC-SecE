package interfacepack;

public class Main {
    public static void main(String[] args) {
        Payment payment = new UPIPayement();
        payment.pay(100.0);
        payment = new NetBanking();
        payment.pay(200.0);
        payment.displayPaymentMethod();
    }
}
