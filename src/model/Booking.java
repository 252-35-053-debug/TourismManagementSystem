package model;

import java.time.LocalDate;

public class Booking {
    private final String bookingId;
    private final Tourist tourist;
    private final TourPackage tourPackage;
    private final LocalDate bookingDate;

    public Booking(String bookingId, Tourist tourist, TourPackage tourPackage) {
        this.bookingId = bookingId;
        this.tourist = tourist;
        this.tourPackage = tourPackage;
        this.bookingDate = LocalDate.now();
    }

    public String getBookingId() { return bookingId; }
    public Tourist getTourist() { return tourist; }
    public TourPackage getTourPackage() { return tourPackage; }
    public LocalDate getBookingDate() { return bookingDate; }
    public double getPrice() { return tourPackage.getPrice(); }
}
