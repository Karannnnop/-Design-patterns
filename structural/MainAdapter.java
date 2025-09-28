
package structural;

// Old interface
interface OldPayment {
    void payAmount(double amount);
}

// New system
class NewPaymentGateway {
    public void makePayment(double amount) {
        System.out.println("Payment of Rs." + amount + " done through new gateway");
    }
}

// Adapter
class PaymentAdapter implements OldPayment {
    private NewPaymentGateway newGateway = new NewPaymentGateway();
    public void payAmount(double amount) {
        newGateway.makePayment(amount);
    }
}

// Main
public class MainAdapter {
    public static void main(String[] args) {
        OldPayment payment = new PaymentAdapter();
        payment.payAmount(250);
    }
}

