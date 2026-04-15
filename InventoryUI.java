import javax.swing.*;
import java.awt.*;

public class InventoryUI extends JFrame {
    public InventoryUI() {
        // System Interface Requirements
        setTitle("BSIT Inventory and Monitoring System");
        setSize(600, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Simple dashboard with inventory list
        String[] columns = {"ID", "Item Name", "Status"};
        Object[][] data = {
            {"1", "Projector", "Available"},
            {"2", "HDMI Cable", "Borrowed"}
        };
        JTable table = new JTable(data, columns);
        add(new JScrollPane(table), BorderLayout.CENTER);

        // Buttons for borrow/return
        JPanel buttonPanel = new JPanel();
        JButton btnBorrow = new JButton("Borrow Item");
        JButton btnReturn = new JButton("Return Item");
        
        buttonPanel.add(btnBorrow);
        buttonPanel.add(btnReturn);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new InventoryUI().setVisible(true);
        });
    }
}