package interfacepack;

public class TestHierarchyInheritance {
    public static void main(String[] args) {
        UPIPayement upiPayment = new UPIPayement();
        upiPayment.pay(1500.00);
        upiPayment.displayPaymentMethod();

        Payment payment = upiPayment; // Upcasting to Payment interface
        payment.displayPaymentMethod(); // Using the Payment interface reference
        payment.pay(1500.00); // Using the Payment interface reference to call pay method

        NetBanking netBankingPayment = new NetBanking();
        netBankingPayment.pay(2500.00);
        netBankingPayment.displayPaymentMethod();

        payment = netBankingPayment; // Upcasting to Payment interface
        payment.displayPaymentMethod(); // Using the Payment interface reference
        payment.pay(2500.00); // Using the Payment interface reference to call pay method

        // CreditCardPayment creditCardPayment = new CreditCardPayment();
        // creditCardPayment.pay(3500.00);
        // creditCardPayment.displayPaymentMethod();

    }
}