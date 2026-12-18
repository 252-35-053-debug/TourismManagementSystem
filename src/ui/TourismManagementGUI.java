package ui;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;
import model.Booking;
import model.TourPackage;
import model.Tourist;
import service.TourismService;

public class TourismManagementGUI extends JFrame {
    private final TourismService service = new TourismService();

    private final JTextField packageId = new JTextField();
    private final JTextField destination = new JTextField();
    private final JTextField days = new JTextField();
    private final JTextField price = new JTextField();
    private final JTextField seats = new JTextField();
    private DefaultTableModel packageModel;

    private final JTextField touristId = new JTextField();
    private final JTextField touristName = new JTextField();
    private final JTextField email = new JTextField();
    private final JTextField phone = new JTextField();
    private DefaultTableModel touristModel;

    private final JTextField bookingPackageId = new JTextField();
    private final JTextField bookingTouristId = new JTextField();
    private final JTextField cancelBookingId = new JTextField();
    private DefaultTableModel bookingModel;

    public TourismManagementGUI() {
        setTitle("Tourism Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(950, 620);
        setLocationRelativeTo(null);
        JLabel heading = new JLabel("TOURISM MANAGEMENT SYSTEM", SwingConstants.CENTER);
        heading.setBorder(BorderFactory.createEmptyBorder(12, 8, 12, 8));
        heading.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 23));
        add(heading, BorderLayout.NORTH);

        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Tour Packages", buildPackagePanel());
        tabs.addTab("Tourists", buildTouristPanel());
        tabs.addTab("Bookings", buildBookingPanel());
        add(tabs, BorderLayout.CENTER);
        addSampleData();
        refreshAll();
        setVisible(true);
    }

    private JPanel buildPackagePanel() {
        JPanel panel = new JPanel(new BorderLayout(8, 8));
        JPanel form = new JPanel(new GridLayout(5, 2, 8, 8));
        form.setBorder(BorderFactory.createTitledBorder("Tour Package Information"));
        addField(form, "Package ID:", packageId);
        addField(form, "Destination:", destination);
        addField(form, "Duration (days):", days);
        addField(form, "Price:", price);
        addField(form, "Total seats:", seats);
        panel.add(form, BorderLayout.NORTH);

        packageModel = readOnlyModel(new String[]{"Package ID", "Destination", "Days", "Price", "Available", "Total Seats"});
        JTable table = new JTable(packageModel);
        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && table.getSelectedRow() >= 0) {
                int r = table.getSelectedRow();
                packageId.setText(packageModel.getValueAt(r, 0).toString());
                destination.setText(packageModel.getValueAt(r, 1).toString());
                days.setText(packageModel.getValueAt(r, 2).toString());
                price.setText(packageModel.getValueAt(r, 3).toString());
                seats.setText(packageModel.getValueAt(r, 5).toString());
            }
        });
        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        JPanel buttons = new JPanel();
        JButton add = new JButton("Add Package");
        JButton update = new JButton("Update");
        JButton delete = new JButton("Delete");
        JButton search = new JButton("Search");
        JButton clear = new JButton("Clear");
        buttons.add(add); buttons.add(update); buttons.add(delete); buttons.add(search); buttons.add(clear);
        add.addActionListener(e -> addPackage());
        update.addActionListener(e -> updatePackage());
        delete.addActionListener(e -> deletePackage());
        search.addActionListener(e -> searchPackage());
        clear.addActionListener(e -> clearPackageForm());
        panel.add(buttons, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel buildTouristPanel() {
        JPanel panel = new JPanel(new BorderLayout(8, 8));
        JPanel form = new JPanel(new GridLayout(4, 2, 8, 8));
        form.setBorder(BorderFactory.createTitledBorder("Tourist Information"));
        addField(form, "Tourist ID:", touristId);
        addField(form, "Name:", touristName);
        addField(form, "Email:", email);
        addField(form, "Phone:", phone);
        panel.add(form, BorderLayout.NORTH);
        touristModel = readOnlyModel(new String[]{"Tourist ID", "Name", "Email", "Phone"});
        panel.add(new JScrollPane(new JTable(touristModel)), BorderLayout.CENTER);
        JPanel buttons = new JPanel();
        JButton register = new JButton("Register Tourist");
        JButton clear = new JButton("Clear");
        buttons.add(register); buttons.add(clear);
        register.addActionListener(e -> registerTourist());
        clear.addActionListener(e -> clearTouristForm());
        panel.add(buttons, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel buildBookingPanel() {
        JPanel panel = new JPanel(new BorderLayout(8, 8));
        JPanel form = new JPanel(new GridLayout(3, 2, 8, 8));
        form.setBorder(BorderFactory.createTitledBorder("Booking Actions"));
        addField(form, "Package ID:", bookingPackageId);
        addField(form, "Tourist ID:", bookingTouristId);
        addField(form, "Booking ID to cancel:", cancelBookingId);
        panel.add(form, BorderLayout.NORTH);
        bookingModel = readOnlyModel(new String[]{"Booking ID", "Tourist ID", "Tourist Name", "Package ID", "Destination", "Date", "Price"});
        JTable table = new JTable(bookingModel);
        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && table.getSelectedRow() >= 0)
                cancelBookingId.setText(bookingModel.getValueAt(table.getSelectedRow(), 0).toString());
        });
        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        JPanel buttons = new JPanel();
        JButton book = new JButton("Book Package");
        JButton cancel = new JButton("Cancel Booking");
        buttons.add(book); buttons.add(cancel);
        book.addActionListener(e -> createBooking());
        cancel.addActionListener(e -> cancelBooking());
        panel.add(buttons, BorderLayout.SOUTH);
        return panel;
    }

    private void addSampleData() {
        service.addPackage(new TourPackage("P001", "Cox's Bazar", 3, 8500, 20));
        service.addPackage(new TourPackage("P002", "Sajek Valley", 4, 12000, 15));
        service.addPackage(new TourPackage("P003", "Sundarbans", 3, 9500, 18));
        service.addPackage(new TourPackage("P004", "Bandarban", 4, 11000, 16));
        service.addPackage(new TourPackage("P005", "Sylhet", 2, 6500, 25));
        service.addTourist(new Tourist("T001", "Sample Tourist", "tourist@example.com", "01700000000"));
    }

    private void addPackage() {
        try {
            String id = required(packageId, "Package ID");
            String place = required(destination, "Destination");
            int d = Integer.parseInt(required(days, "Duration"));
            double p = Double.parseDouble(required(price, "Price"));
            int s = Integer.parseInt(required(seats, "Seats"));
            if (d <= 0 || p < 0 || s <= 0) throw new IllegalArgumentException("Days and seats must be positive; price cannot be negative.");
            boolean ok = service.addPackage(new TourPackage(id, place, d, p, s));
            if (!ok) throw new IllegalArgumentException("That Package ID already exists.");
            refreshAll(); clearPackageForm(); message("Tour package added successfully.");
        } catch (NumberFormatException ex) { error("Days and seats must be whole numbers, and price must be numeric."); }
        catch (IllegalArgumentException ex) { error(ex.getMessage()); }
    }

    private void updatePackage() {
        try {
            String id = required(packageId, "Package ID");
            boolean ok = service.updatePackage(id, required(destination, "Destination"),
                    Integer.parseInt(required(days, "Duration")),
                    Double.parseDouble(required(price, "Price")),
                    Integer.parseInt(required(seats, "Seats")));
            if (!ok) throw new IllegalArgumentException("Package not found, or total seats cannot be fewer than seats already booked.");
            refreshAll(); message("Tour package updated successfully.");
        } catch (NumberFormatException ex) { error("Enter valid numbers for days, price and seats."); }
        catch (IllegalArgumentException ex) { error(ex.getMessage()); }
    }

    private void deletePackage() {
        String id = packageId.getText().trim();
        if (id.isEmpty()) { error("Enter a Package ID first."); return; }
        if (!service.deletePackage(id)) { error("Package not found or has booking history; it cannot be deleted."); return; }
        refreshAll(); clearPackageForm(); message("Package deleted.");
    }

    private void searchPackage() {
        TourPackage p = service.findPackage(packageId.getText().trim());
        if (p == null) { error("Package not found."); return; }
        destination.setText(p.getDestination()); days.setText(String.valueOf(p.getDurationDays()));
        price.setText(String.valueOf(p.getPrice())); seats.setText(String.valueOf(p.getTotalSeats()));
    }

    private void registerTourist() {
        try {
            Tourist t = new Tourist(required(touristId, "Tourist ID"), required(touristName, "Name"),
                    required(email, "Email"), required(phone, "Phone"));
            if (!service.addTourist(t)) throw new IllegalArgumentException("That Tourist ID already exists.");
            refreshAll(); clearTouristForm(); message("Tourist registered successfully.");
        } catch (IllegalArgumentException ex) { error(ex.getMessage()); }
    }

    private void createBooking() {
        String p = bookingPackageId.getText().trim();
        String t = bookingTouristId.getText().trim();
        if (p.isEmpty() || t.isEmpty()) { error("Enter both Package ID and Tourist ID."); return; }
        Booking b = service.createBooking(p, t);
        if (b == null) { error("Booking could not be made. Check both IDs and package seat availability."); return; }
        refreshAll(); message("Booking created. Booking ID: " + b.getBookingId() + " | Total: " + String.format("%.2f", b.getPrice()));
    }

    private void cancelBooking() {
        String id = cancelBookingId.getText().trim();
        if (id.isEmpty()) { error("Select a booking or enter its Booking ID."); return; }
        if (!service.cancelBooking(id)) { error("Booking ID not found."); return; }
        refreshAll(); cancelBookingId.setText(""); message("Booking cancelled and seat released.");
    }

    private void refreshAll() {
        if (packageModel != null) {
            packageModel.setRowCount(0);
            for (TourPackage p : service.getAllPackages()) packageModel.addRow(new Object[]{p.getPackageId(), p.getDestination(), p.getDurationDays(), String.format("%.2f", p.getPrice()), p.getAvailableSeats(), p.getTotalSeats()});
        }
        if (touristModel != null) {
            touristModel.setRowCount(0);
            for (Tourist t : service.getAllTourists()) touristModel.addRow(new Object[]{t.getTouristId(), t.getName(), t.getEmail(), t.getPhone()});
        }
        if (bookingModel != null) {
            bookingModel.setRowCount(0);
            for (Booking b : service.getAllBookings()) bookingModel.addRow(new Object[]{b.getBookingId(), b.getTourist().getTouristId(), b.getTourist().getName(), b.getTourPackage().getPackageId(), b.getTourPackage().getDestination(), b.getBookingDate(), String.format("%.2f", b.getPrice())});
        }
    }

    private static DefaultTableModel readOnlyModel(String[] columns) {
        return new DefaultTableModel(columns, 0) {
            @Override public boolean isCellEditable(int row, int column) { return false; }
        };
    }
    private static void addField(JPanel panel, String label, JTextField field) { panel.add(new JLabel(label)); panel.add(field); }
    private static String required(JTextField field, String label) {
        String value = field.getText().trim();
        if (value.isEmpty()) throw new IllegalArgumentException(label + " is required.");
        return value;
    }
    private void clearPackageForm() { packageId.setText(""); destination.setText(""); days.setText(""); price.setText(""); seats.setText(""); }
    private void clearTouristForm() { touristId.setText(""); touristName.setText(""); email.setText(""); phone.setText(""); }
    private void message(String text) { JOptionPane.showMessageDialog(this, text, "Tourism Management System", JOptionPane.INFORMATION_MESSAGE); }
    private void error(String text) { JOptionPane.showMessageDialog(this, text, "Input / Operation Error", JOptionPane.ERROR_MESSAGE); }
}
