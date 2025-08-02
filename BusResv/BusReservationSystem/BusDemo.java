package BusResv;

import java.util.*;

public class BusDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BusManager busManager = new BusManager();
        BookingManager bookingManager = new BookingManager();

        System.out.println("Available Buses:");
        busManager.displayAllBuses();

        int userOpt = 1;
        while (userOpt == 1) {
            System.out.print("\nEnter 1 to Book, 2 to Exit: ");
            userOpt = scanner.nextInt();
            if (userOpt == 1) {
                Booking booking = new Booking(scanner);
                if (bookingManager.addBooking(booking, busManager.getBuses())) {
                    System.out.println("Your Booking is confirmed!");
                } else {
                    System.out.println("Sorry! Bus is full or invalid input.");
                }
            }
        }
        scanner.close();
    }
}




























































//package BusResv;
//import java.util.*;
//public class BusDemo {
//		public static void main(String[] args)
//		{
//			ArrayList<Bus> buses=new ArrayList<Bus>();
//			ArrayList<Booking> bookings=new ArrayList<Booking>();
//			
//			buses.add(new Bus(1,true,2));
//			buses.add(new Bus(2,false,1));
//			buses.add(new Bus(3,false,2));
//			buses.add(new Bus(4,true,1));
//
//			int userOpt =1;
//			Scanner s=new Scanner(System.in);
//			
//			for(Bus b:buses)
//			{
//				b.displayInfo();
//			}
//			while(userOpt ==1)
//			{
//				System.out.println("Enter 1 to Book and 2 to exit");
//				userOpt=s.nextInt();
//				if(userOpt ==1)
//				{
//					Booking booking=new Booking();
//					if(booking.isAvailable(bookings,buses))
//					{
//						bookings.add(booking);
//						System.out.println("Your Booking is confirmed.....!");
//					}
//					else
//					{
//						System.out.println("Sorry !, Bus is full, try another Bus or Date...");
//					}
//				}
//			}
//			
//		}
//}
