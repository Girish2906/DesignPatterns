package BehaviouralPatterns.Strategy;

// let's say we are matching riders based on some strategies, like airport strategy, or surge_priority_strategy, or nearest_strategy
// in such cases, we use the SDP
interface MatchingStrategy{
    void match(String riderLocation) ;
}

class NearestDriverStrategy implements MatchingStrategy{
    public void match(String riderLocation){
        System.out.println("Matching with the nearest available driver to: " + riderLocation);
    }
}

class AirportQueueStrategy implements MatchingStrategy{
    public void match(String riderLocation){
        System.out.println("Matching using FIFO airport queue for " + riderLocation);
    }
}

class SurgePriorityStrategy implements MatchingStrategy{
    public void match(String riderLocation){
        System.out.println("Watching rider using surge pricing priority near: " + riderLocation);
    }
}

class RideMatchingService{
    private MatchingStrategy strategy ;
    public RideMatchingService(MatchingStrategy strategy){
        this.strategy = strategy ;
    }
    public void setStrategy(MatchingStrategy strategy){
        this.strategy = strategy ;
    }
    public void matchRider(String location){
        strategy.match(location);
    }
}

public class Strategy {
    public static void main(String[] args) {
        RideMatchingService rideMatchingService = new RideMatchingService(new AirportQueueStrategy()) ;
        rideMatchingService.matchRider("Terminal 1");
        RideMatchingService rideMatchingService2 = new RideMatchingService(new NearestDriverStrategy()) ;
        rideMatchingService2.matchRider("Downtown");
        rideMatchingService2.setStrategy(new SurgePriorityStrategy());
        rideMatchingService2.matchRider("Downtown");
    }

}
