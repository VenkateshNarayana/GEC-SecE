package interfacepack;

public class UPIPayement implements Payment {
    @Override
    public void pay(double amount) {
        System.out.printf("\nPayment of %.2f made using UPI.", amount);
    }

}
