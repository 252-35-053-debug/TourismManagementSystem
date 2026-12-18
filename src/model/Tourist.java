package model;

public class Tourist extends Person {
    private final String touristId;
    private String phone;

    public Tourist(String touristId, String name, String email, String phone) {
        super(name, email);
        this.touristId = touristId;
        this.phone = phone;
    }

    public String getTouristId() { return touristId; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    @Override
    public void displayDetails() {
        System.out.println("Tourist ID: " + touristId);
        System.out.println("Name: " + getName());
        System.out.println("Email: " + getEmail());
        System.out.println("Phone: " + phone);
    }
}
