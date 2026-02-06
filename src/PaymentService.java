public class PaymentService {

    public void processPayment(String paymentDetails, double amount) {
        System.out.println(
                "Payment of " + amount + " processed using: " + paymentDetails
        );
    }
}
