package Service;

public class Payment {
	public void makePayment(String paymentMode) {

        if (paymentMode.equals("UPI")) {
            System.out.println("Payment successful using UPI");
        }
        else if (paymentMode.equals("Card")) {
            System.out.println("Payment successful using Card");
        }
        else {
            System.out.println("Invalid payment method");
        }
    }
}
