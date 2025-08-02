package BusResv;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

public class Booking {
    private String passengerName;
    private int busNo;
    private Date date;

    public Booking(Scanner scanner) {
        System.out.print("Enter your name: ");
        passengerName = scanner.next();

        System.out.print("Enter Bus Number: ");
        busNo = scanner.nextInt();

        boolean validDate = false;
        while (!validDate) {
            System.out.print("Enter date (dd-MM-yyyy): ");
            String dateInput = scanner.next();
            SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");
            dateFormat.setLenient(false);
            try {
                date = dateFormat.parse(dateInput);

                // Strip time from today's date for proper comparison
                Date today = new Date();
                today = dateFormat.parse(dateFormat.format(today));

                if (date.before(today)) {
                    System.out.println("Booking date cannot be in the past.");
                } else {
                    validDate = true;
                }
            } catch (ParseException e) {
                System.out.println("Invalid date format. Please use dd-MM-yyyy.");
            }
        }
    }

    public int getBusNo() {
        return busNo;
    }

    public Date getDate() {
        return date;
    }

    public boolean isAvailable(List<Booking> bookings, List<Bus> buses) {
        int capacity = 0;
        for (Bus bus : buses) {
            if (bus.getBusNo() == busNo) {
                capacity = bus.getCapacity();
            }
        }

        long booked = bookings.stream()
                .filter(b -> b.getBusNo() == busNo && b.getDate().equals(date))
                .count();

        return booked < capacity;
    }
}



































































//package BusResv;
//import java.util.*;
//import java.text.ParseException;
//import java.text.SimpleDateFormat;
//public class Booking {
//	String PassengerName;
//	int busNo;
//	Date date;
//	Booking()
//	{
//		Scanner s=new Scanner(System.in);
//		System.out.println("Enter ur name: ");
//		PassengerName=s.next();
//		System.out.println("Enter Bus Number: ");
//		busNo=s.nextInt();
//		System.out.println("Enter date dd-mm-yyyy");
//		String dateInput=s.next();
//		SimpleDateFormat dateFormat=new SimpleDateFormat("dd-MM-yyyy");
//		try {
//			date = dateFormat.parse(dateInput);
//		} catch (ParseException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
//	}
//	public boolean isAvailable(List<Booking> bookings,List<Bus> buses)
//	{
//		int capacity=0;
//		for(Bus bus:buses)
//		{
//			if(bus.getBusNo()==busNo)
//				capacity=bus.getCapacity();
//		}
//		
//		int booked=0;
//		for(Booking b:bookings)
//		{
//			if(b.busNo==busNo && b.date.equals(date))
//			{
//				booked++;
//			}
//		}
//		return booked<capacity? true:false;
//	}
//}
 