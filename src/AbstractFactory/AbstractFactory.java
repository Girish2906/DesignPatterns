package AbstractFactory;

import org.w3c.dom.ls.LSOutput;

import javax.swing.plaf.synth.Region;

interface PaymentGateway{
    void processPayment(double amount) ;
}
interface Invoice{
    void generateInvoice() ;
}
interface RegionFactory{
    PaymentGateway createPaymentGateway(String gatewayType) ;
    Invoice createInvoice() ;
}

// concrete factories
class IndiaFactory implements RegionFactory {
    public PaymentGateway createPaymentGateway(String gatewayType){
        if(gatewayType.equalsIgnoreCase("razorpay")){
            return new RazorpayGateway() ;
        } else if(gatewayType.equalsIgnoreCase("payu")){
            return new PayUGateway() ;
        }
        throw new IllegalArgumentException("Unsupported gateway for India: " + gatewayType) ;
    }

    public Invoice createInvoice(){
        return new GSTInvoice() ;
    }
}

class USFactory implements RegionFactory {
    public PaymentGateway createPaymentGateway(String gatewayType){
        if(gatewayType.equalsIgnoreCase("paypal")){
            return new PaypalGateway() ;
        } else if(gatewayType.equalsIgnoreCase("stripe")){
            return new StipeGateway() ;
        }
        throw new IllegalArgumentException("Unsupported gateway for US: " + gatewayType) ;
    }

    public Invoice createInvoice(){
        return new GSTInvoice() ;
    }
}

class CheckoutService{
    private PaymentGateway paymentGateway ;
    private Invoice invoice ;
    private String gatewayType ;

    public CheckoutService(RegionFactory factory , String gatewayType){
        this.gatewayType = gatewayType ;
        this.paymentGateway = factory.createPaymentGateway(gatewayType) ;
        this.invoice = factory.createInvoice() ;
    }

    public void completeOrder(double amount){
        paymentGateway.processPayment(amount);
        invoice.generateInvoice();
    }
}

// india implementations
class RazorpayGateway implements  PaymentGateway{
    public void processPayment(double amount){
        System.out.println("Processing payment through Razorpay Gateway");
    }
}
class PayUGateway implements  PaymentGateway{
    public void processPayment(double amount){
        System.out.println("Processing payment through PayU Gateway");
    }
}
class GSTInvoice implements Invoice{
    public void generateInvoice(){
        System.out.println("Generating GST Invoice");
    }
}

//us implementations
class StipeGateway implements  PaymentGateway{
    public void processPayment(double amount){
        System.out.println("Processing payment through Stipe Gateway");
    }
}
class PaypalGateway implements  PaymentGateway{
    public void processPayment(double amount){
        System.out.println("Processing payment through Paypal Gateway");
    }
}
class UsInvoice implements Invoice{
    public void generateInvoice(){
        System.out.println("Generating US Invoice");
    }
}

public class AbstractFactory {
    public static void main(String[] args) {
        // india order
        CheckoutService indiaCheckout = new CheckoutService(new IndiaFactory() , "razorpay") ;
        indiaCheckout.completeOrder(2000);

        // us order
        CheckoutService usCheckout = new CheckoutService(new USFactory() , "paypal") ;
        usCheckout.completeOrder(1000);
    }
}
