package service;

import java.util.ArrayList;
import java.util.List;
import model.Booking;
import model.TourPackage;
import model.Tourist;

public class TourismService {
    private final ArrayList<Tourist> tourists = new ArrayList<>();
    private final ArrayList<TourPackage> packages = new ArrayList<>();
    private final ArrayList<Booking> bookings = new ArrayList<>();
    private int nextBookingNumber = 1;

    public boolean addTourist(Tourist tourist) {
        if (findTourist(tourist.getTouristId()) != null) return false;
        tourists.add(tourist);
        return true;
    }

    public Tourist findTourist(String id) {
        for (Tourist t : tourists)
            if (t.getTouristId().equalsIgnoreCase(id)) return t;
        return null;
    }

    public List<Tourist> getAllTourists() { return new ArrayList<>(tourists); }

    public boolean addPackage(TourPackage tourPackage) {
        if (findPackage(tourPackage.getPackageId()) != null) return false;
        packages.add(tourPackage);
        return true;
    }

    public TourPackage findPackage(String id) {
        for (TourPackage p : packages)
            if (p.getPackageId().equalsIgnoreCase(id)) return p;
        return null;
    }

    public List<TourPackage> getAllPackages() { return new ArrayList<>(packages); }

    public boolean updatePackage(String id, String destination, int days,
                                 double price, int seats) {
        TourPackage p = findPackage(id);
        if (p == null || days <= 0 || price < 0 || seats < 0) return false;
        if (!p.setTotalSeats(seats)) return false;
        p.setDestination(destination);
        p.setDurationDays(days);
        p.setPrice(price);
        return true;
    }

    public boolean deletePackage(String id) {
        TourPackage p = findPackage(id);
        if (p == null) return false;
        for (Booking b : bookings)
            if (b.getTourPackage() == p) return false;
        return packages.remove(p);
    }

    public Booking createBooking(String packageId, String touristId) {
        TourPackage p = findPackage(packageId);
        Tourist t = findTourist(touristId);
        if (p == null || t == null || !p.reserveSeat()) return null;
        Booking booking = new Booking(String.format("B%03d", nextBookingNumber++), t, p);
        bookings.add(booking);
        return booking;
    }

    public boolean cancelBooking(String bookingId) {
        for (Booking b : bookings) {
            if (b.getBookingId().equalsIgnoreCase(bookingId)) {
                b.getTourPackage().releaseSeat();
                bookings.remove(b);
                return true;
            }
        }
        return false;
    }

    public List<Booking> getAllBookings() { return new ArrayList<>(bookings); }
}
