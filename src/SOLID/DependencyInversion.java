package SOLID;

interface PaymentProcessor{
    void processPayment() ;
}

class CreditCardProcessor implements PaymentProcessor{
    public void processPayment(){
        System.out.println("Processing credit card payment");
    }
}

class UPIPaymentProcessor implements PaymentProcessor{
    public void processPayment(){
        System.out.println("Processing UPI payment");
    }
}

class CashOnDelivery implements PaymentProcessor{
    public void processPayment(){
        System.out.println("Processing COD payment");
    }
}

class PaymentService{
    private PaymentProcessor processor ;
    public PaymentService(PaymentProcessor processor){
        this.processor = processor ;
    }
    public void makePayment(){
        processor.processPayment() ;
    }
}
public class DependencyInversion {
    public static void main(String[] args) {
        PaymentProcessor creditCard = new CreditCardProcessor() ;
        PaymentService paymentService = new PaymentService(creditCard) ;
        paymentService.makePayment();
        PaymentService paymentService1 = new PaymentService(new UPIPaymentProcessor()) ;
        paymentService1.makePayment();
    }
}