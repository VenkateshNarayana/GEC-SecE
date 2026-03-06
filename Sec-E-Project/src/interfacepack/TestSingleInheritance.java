package interfacepack;

public class TestSingleInheritance {
    public static void main(String[] args) {
        UPIPayement upiPayment = new UPIPayement();
        upiPayment.pay(1500.00);
        upiPayment.displayPaymentMethod();

        Payment pObj = new UPIPayement();
        pObj.pay(600);
        pObj.displayPaymentMethod();
    }
}
