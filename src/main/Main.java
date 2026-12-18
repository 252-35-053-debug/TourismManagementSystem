package main;

import javax.swing.SwingUtilities;
import ui.TourismManagementGUI;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(TourismManagementGUI::new);
    }
}
