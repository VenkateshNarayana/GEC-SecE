package interfacepack;

public interface Payment {
    void pay(double amount);// abstract method

    default void displayPaymentMethod() {
        System.out.printf("\nPayment details of user@bank");
    }
}
