package BusResv;

import java.util.*;

public class BookingManager {
    private List<Booking> bookings = new ArrayList<>();

    public boolean addBooking(Booking booking, List<Bus> buses) {
        if (booking.isAvailable(bookings, buses)) {
            bookings.add(booking);
            return true;
        }
        return false;
    }
}
