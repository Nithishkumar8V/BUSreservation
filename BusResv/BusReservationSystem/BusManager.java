package BusResv;

import java.util.*;

public class BusManager {
    private List<Bus> buses = new ArrayList<>();

    public BusManager() {
        buses.add(new Bus(1, true, 2));
        buses.add(new Bus(2, false, 1));
        buses.add(new Bus(3, false, 2));
        buses.add(new Bus(4, true, 1));
    }

    public List<Bus> getBuses() {
        return buses;
    }

    public void displayAllBuses() {
        for (Bus bus : buses) {
            bus.displayInfo();
        }
    }
}
