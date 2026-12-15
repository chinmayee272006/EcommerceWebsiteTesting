package Service;


public class paymentDetails {

    private String paymentMode;
    private double amount;

    public paymentDetails(String paymentMode, double amount) {
        this.paymentMode = paymentMode;
        this.amount = amount;
    }

    public String getPaymentMode() {
        return paymentMode;
    }

    public void setPaymentMode(String paymentMode) {
        this.paymentMode = paymentMode;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }
}

