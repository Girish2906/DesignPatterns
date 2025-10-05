package Factory;
interface Logistics{
    void send() ;
}

class Road implements Logistics{
    public void send(){
        System.out.println("Sending by road logic");
    }
}


class Air implements  Logistics{
    public void send(){
        System.out.println("Sending by air logic");
    }
}

class Train implements  Logistics{
    public void send(){
        System.out.println("Sending by train logic");
    }
}

class LogisticsFactory{
    public static Logistics getLogistics(String mode){
        if(mode == "Air"){
            return new Air() ;
        } else if(mode == "Road"){
            return new Road() ;
        }
        return new Train() ;
    }
}

// see this is the Factory pattern, resembling the API gateway thing
// similarly the notification service: email, text, whatsapp, call notification
// payment: razorpay, phonePe service
public class LogisticsService{
    public void send(String mode){
        Logistics logistics = LogisticsFactory.getLogistics(mode) ;
        logistics.send() ;
    }
}

class LogisticsServiceProblem {
    // see this is the problem, the class logisticsService is knowing these implementation details
    public void send(String mode){
        if(mode == "Air"){
            Logistics logistics = new Air() ;
            logistics.send() ;
        }
        else if(mode == "Road"){
            Logistics logistics = new Road() ;
            logistics.send() ;
        }
    }
    public static void main(String[] args) {

    }

}