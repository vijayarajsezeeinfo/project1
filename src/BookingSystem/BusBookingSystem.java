package BookingSystem;

import java.util.HashMap;
import java.util.Map;

public class BusBookingSystem {
    private final Map<Integer,Bus> buses=new HashMap<>();

    public Bus getBusById(int busId) {
        return buses.get(busId);
    }

    public void addBusInCompany(Bus bus){
        buses.put(bus.getBusId(), bus);
    }

    public boolean bookBus(int busId, int seatNumber){
        Bus bus=buses.get(busId);
        if(bus!=null){
            return bus.bookSeat(seatNumber);
        }
        else{
            return false;
        }
    }

    public void showAvailableSeats(int busId){
        Bus bus=buses.get(busId);
        if(bus!=null){
          System.out.println("Available seats for "+bus+" are "+bus.getAvailableSeats());
        }
        else{
            System.out.println("No such Bus Exists");
        }
    }
}
