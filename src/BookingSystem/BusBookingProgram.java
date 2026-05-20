package BookingSystem;

import java.time.LocalDateTime;

public class BusBookingProgram {
    public static void main(String[] args) {

        //Bus Creation
        Bus bus1=new Bus(101,"Chennai to Bangalore",
                LocalDateTime.of(2026,5,21,6,0),
                50);

        Bus bus2=new Bus(102,"Hyderabad to Chennai",
                LocalDateTime.of(2026,5,21,6,0),
                50);

        Bus bus3=new Bus(103,"Trivandrum to Trichy",
                LocalDateTime.of(2026,5,21,6,0),
                50);

        Bus bus4=new Bus(104,"Coimbatore to Kanyakumari",
                LocalDateTime.of(2026,5,21,6,0),
                50);

        BusBookingSystem system=new BusBookingSystem();

        //Adding Bus in Booking System
        system.addBusInCompany(bus1);
        system.addBusInCompany(bus2);
        system.addBusInCompany(bus3);
        system.addBusInCompany(bus4);

        //Available seat
        System.out.println("Available Seats :");
        system.showAvailableSeats(101);

        //Book Bus
        boolean booking1=system.bookBus(101,1);
        System.out.println(booking1?" Your Booking of Seat Number "+1+" in "+system.getBusById(101)+" is Successful":" Bus is not available");
        boolean booking2=system.bookBus(102,2);
        System.out.println(booking1?" Your Booking of Seat Number "+2+" in "+system.getBusById(102)+" is Successful":" Bus is not available");
        boolean booking3=system.bookBus(101,1);
        System.out.println(booking1?" Your Booking of Seat Number "+1+" in "+system.getBusById(101)+" is Successful":" Bus is not available");

        //Available seat
        System.out.println("Available Seats :");
        system.showAvailableSeats(101);
        system.showAvailableSeats(102);
        system.showAvailableSeats(103);

    }
}
