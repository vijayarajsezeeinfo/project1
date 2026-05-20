package BookingSystem;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

public class Bus {
    private final int busId;
    private final String route;
    private final LocalDateTime departureTime;
    private final int totalSeats;
    private final Set<Integer> bookedSeats=new HashSet<>();

    public Bus(int busId, String route,LocalDateTime departureTime,int totalSeats){
        this.busId=busId;
        this.route=route;
        this.departureTime=departureTime;
        this.totalSeats=totalSeats;
    }

    public int getBusId() {
        return busId;
    }

    public int getTotalSeats() {
        return totalSeats;
    }

    public LocalDateTime getDepartureTime() {
        return departureTime;
    }

    public String getRoute() {
        return route;
    }

    public boolean bookSeat(int seatNumber){
        if(seatNumber<=totalSeats && !bookedSeats.contains(seatNumber)){
            bookedSeats.add(seatNumber);
            return true;
        }
        else return false;
    }

    public Set<Integer> getAvailableSeats(){
        return new HashSet<>(
                java.util.stream.IntStream.rangeClosed(1,totalSeats)
                        .filter(seat-> !bookedSeats.contains(seat))
                        .boxed()
                        .collect(Collectors.toSet())
        );
    }

    //toString()
    public String toString(){
        return " Bus ID :"+busId+" ("+route+") on "+departureTime+". Capacity: "+totalSeats;
    }

}
