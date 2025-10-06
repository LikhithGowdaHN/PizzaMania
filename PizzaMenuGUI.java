import javax.swing.*;

public class PizzaMenuGUI {
    public static void main(String[] args) {
        // Pizza options
        String[] options = {"Veg", "Non-Veg", "Deluxe Veg", "Deluxe Non-Veg"};

        // Show dropdown menu
        String choice = (String) JOptionPane.showInputDialog(
                null,
                "Select The Type of Pizza:",
                "Pizza Menu",
                JOptionPane.QUESTION_MESSAGE,
                null,
                options,
                options[0]); // Default selection

        // Handle user selection
        if (choice != null) {
            JOptionPane.showMessageDialog(null, "You selected: " + choice + " Pizza.");
        } else {
            JOptionPane.showMessageDialog(null, "No selection made!");
        }
    }
}
