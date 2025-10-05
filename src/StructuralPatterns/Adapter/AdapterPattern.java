package StructuralPatterns.Adapter;
interface PaymentGateway{
    void pay(String orderId , double amount) ;
}

class PayUGateway implements PaymentGateway{
    public void pay(String orderId , double amount){
        System.out.println("Paid Rs: " + amount + " using PayU for order: " + orderId);
    }
}

// now lets say, we have this third party API, that we want to integrate in our code, but it doesn't implement the pay method of our paymentGateway, that's the problem we are trying to solve, and that's where adapter pattern comes to use.
class RazorpayAPI{
    public void makePayment(String invoiceId , double amountInRupees){
        System.out.println("Paid Rs: " + amountInRupees + " using RazorpayAPI for order: " + invoiceId);
    }
}

class RazorpayAdapter implements PaymentGateway{
    private RazorpayAPI razorpayAPI ;
    public RazorpayAdapter(){
        this.razorpayAPI = new RazorpayAPI() ;
    }
    @Override
    public void pay(String orderId , double amount){
        razorpayAPI.makePayment(orderId , amount);
    }
}

class CheckoutService{
    private PaymentGateway paymentGateway ;
    public CheckoutService(PaymentGateway paymentGateway){
        this.paymentGateway = paymentGateway ;
    }
    public void checkout(String orderId , double amount){
        paymentGateway.pay(orderId, amount) ;
    }
}


public class AdapterPattern {
    public static void main(String[] args) {

    }
}
