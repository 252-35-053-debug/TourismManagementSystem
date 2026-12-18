package model;

public class TourPackage {
    private final String packageId;
    private String destination;
    private int durationDays;
    private double price;
    private int totalSeats;
    private int availableSeats;

    public TourPackage(String packageId, String destination, int durationDays,
                       double price, int totalSeats) {
        this.packageId = packageId;
        this.destination = destination;
        this.durationDays = durationDays;
        this.price = price;
        this.totalSeats = totalSeats;
        this.availableSeats = totalSeats;
    }

    public String getPackageId() { return packageId; }
    public String getDestination() { return destination; }
    public int getDurationDays() { return durationDays; }
    public double getPrice() { return price; }
    public int getTotalSeats() { return totalSeats; }
    public int getAvailableSeats() { return availableSeats; }
    public void setDestination(String destination) { this.destination = destination; }
    public void setDurationDays(int durationDays) { this.durationDays = durationDays; }
    public void setPrice(double price) { this.price = price; }

    public boolean setTotalSeats(int totalSeats) {
        int bookedSeats = this.totalSeats - availableSeats;
        if (totalSeats < bookedSeats) return false;
        this.totalSeats = totalSeats;
        this.availableSeats = totalSeats - bookedSeats;
        return true;
    }

    public boolean reserveSeat() {
        if (availableSeats <= 0) return false;
        availableSeats--;
        return true;
    }

    public void releaseSeat() {
        if (availableSeats < totalSeats) availableSeats++;
    }
}
