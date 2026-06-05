package collegemanagementsystem;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;
 
class FeeWindow extends JFrame {
    private JTextField t1, t2, t4;
    private JComboBox<String> statusBox;

    public FeeWindow() {
        setTitle("Fee Management");
        setSize(620, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // Base panel
        JPanel contentPane = new JPanel(new BorderLayout(15, 15));
        contentPane.setBackground(new Color(240, 248, 255));
        contentPane.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        setContentPane(contentPane);

        // Header
        JLabel headerLabel = new JLabel("Fee Management");
        headerLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        headerLabel.setHorizontalAlignment(SwingConstants.CENTER);
        headerLabel.setForeground(new Color(45, 62, 80));
        contentPane.add(headerLabel, BorderLayout.NORTH);

        // Form panel
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(new Color(255, 255, 255));
        formPanel.setBorder(new CompoundBorder(
                new LineBorder(new Color(200, 200, 200), 1, true),
                new EmptyBorder(20, 20, 20, 20)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(12, 12, 12, 12);
        gbc.anchor = GridBagConstraints.WEST;

        Font labelFont = new Font("Segoe UI", Font.PLAIN, 16);

        // Roll Number
        gbc.gridx = 0; gbc.gridy = 0;
        JLabel l1 = new JLabel("Roll Number:");
        l1.setFont(labelFont);
        formPanel.add(l1, gbc);
        gbc.gridx = 1;
        t1 = new JTextField(18);
        t1.setFont(labelFont);
        formPanel.add(t1, gbc);

        // Amount
        gbc.gridx = 0; gbc.gridy = 1;
        JLabel l2 = new JLabel("Amount:");
        l2.setFont(labelFont);
        formPanel.add(l2, gbc);
        gbc.gridx = 1;
        t2 = new JTextField(18);
        t2.setFont(labelFont);
        formPanel.add(t2, gbc);

        // Status
        gbc.gridx = 0; gbc.gridy = 2;
        JLabel l3 = new JLabel("Status:");
        l3.setFont(labelFont);
        formPanel.add(l3, gbc);
        gbc.gridx = 1;
        statusBox = new JComboBox<>(new String[]{"Paid", "Unpaid"});
        statusBox.setFont(labelFont);
        formPanel.add(statusBox, gbc);

        // Due Date
        gbc.gridx = 0; gbc.gridy = 3;
        JLabel l4 = new JLabel("Due Date (YYYY-MM-DD):");
        l4.setFont(labelFont);
        formPanel.add(l4, gbc);
        gbc.gridx = 1;
        t4 = new JTextField(18);
        t4.setFont(labelFont);
        formPanel.add(t4, gbc);

        contentPane.add(formPanel, BorderLayout.CENTER);

        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 15));
        buttonPanel.setBackground(new Color(240, 248, 255));

        Font btnFont = new Font("Segoe UI", Font.BOLD, 14);
        addButton(buttonPanel, "Add", new Color(46, 204, 113), btnFont, e -> addFee());
        addButton(buttonPanel, "Update", new Color(52, 152, 219), btnFont, e -> updateFee());
        addButton(buttonPanel, "Delete", new Color(231, 76, 60), btnFont, e -> deleteFee());
        addButton(buttonPanel, "View All", new Color(241, 196, 15), btnFont, e -> viewFees());

        contentPane.add(buttonPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    private void addButton(JPanel panel, String text, Color color, Font font, java.awt.event.ActionListener action) {
        JButton btn = new JButton(text);
        btn.setPreferredSize(new Dimension(120, 40));
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFont(font);
        btn.setFocusPainted(false);
        btn.setBorder(new LineBorder(color.darker(), 1, true));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.addActionListener(action);
        panel.add(btn);
    }

    private void clearFields() {
        t1.setText("");
        t2.setText("");
        statusBox.setSelectedIndex(0);
        t4.setText("");
    }

    private void addFee() {
        try {
            String sql = "INSERT INTO fees (roll_no, amount, status, due_date) VALUES (?, ?, ?, ?)";
            PreparedStatement pst = DBUtil.getConnection().prepareStatement(sql);
            pst.setString(1, t1.getText());
            pst.setString(2, t2.getText());
            pst.setString(3, statusBox.getSelectedItem().toString());
            pst.setString(4, t4.getText());
            pst.executeUpdate();
            JOptionPane.showMessageDialog(this, "Fee record added.");
            clearFields();
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error adding record.");
        }
    }

    private void updateFee() {
        try {
            String sql = "UPDATE fees SET amount = ?, status = ?, due_date = ? WHERE roll_no = ?";
            PreparedStatement pst = DBUtil.getConnection().prepareStatement(sql);
            pst.setString(1, t2.getText());
            pst.setString(2, statusBox.getSelectedItem().toString());
            pst.setString(3, t4.getText());
            pst.setString(4, t1.getText());
            int rows = pst.executeUpdate();
            if (rows > 0) {
                JOptionPane.showMessageDialog(this, "Fee record updated.");
            } else {
                JOptionPane.showMessageDialog(this, "No record found.");
            }
            clearFields();
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error updating record.");
        }
    }

    private void deleteFee() {
        try {
            String sql = "DELETE FROM fees WHERE roll_no = ?";
            PreparedStatement pst = DBUtil.getConnection().prepareStatement(sql);
            pst.setString(1, t1.getText());
            pst.executeUpdate();
            JOptionPane.showMessageDialog(this, "Fee record deleted.");
            clearFields();
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error deleting record.");
        }
    }

    private void viewFees() {
        JFrame viewFrame = new JFrame("All Fee Records");
        viewFrame.setSize(700, 400);
        viewFrame.setLocationRelativeTo(null);

        DefaultTableModel model = new DefaultTableModel(new String[]{"ID", "Roll No", "Amount", "Status", "Due Date"}, 0);
        JTable table = new JTable(model);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.setRowHeight(22);
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 15));
        table.getTableHeader().setBackground(new Color(230, 230, 250));
        table.setGridColor(new Color(200, 200, 200));

        try {
            String sql = "SELECT * FROM fees";
            PreparedStatement pst = DBUtil.getConnection().prepareStatement(sql);
            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("id"),
                    rs.getString("roll_no"),
                    rs.getString("amount"),
                    rs.getString("status"),
                    rs.getString("due_date")
                });
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        viewFrame.add(scroll);
        viewFrame.setVisible(true);
    }
}