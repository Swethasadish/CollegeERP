package collegemanagementsystem;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

class FacultyWindow extends JFrame {
    private JTextField t1, t2, t3, t4, t5;
    private JButton btnAdd, btnUpdate, btnDelete, btnView;

    public FacultyWindow() {
        setTitle("Faculty Management");
        setSize(600, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBackground(new Color(230, 240, 250)); // Soft light blue
        mainPanel.setBorder(null);
        setContentPane(mainPanel);
        
        JLabel heading = new JLabel("Manage Faculty");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 26));
        heading.setHorizontalAlignment(JLabel.CENTER);
        heading.setForeground(new Color(70, 70, 70));
        mainPanel.add(heading, BorderLayout.NORTH);


        JPanel formPanel = new JPanel(new GridBagLayout()); 
        formPanel.setOpaque(false);
        formPanel.setBackground(new Color(255, 255, 255, 200)); // Slightly transparent white
        formPanel.setBorder(null);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        Font labelFont = new Font("Segoe UI", Font.BOLD, 14);

        JLabel lbl1 = new JLabel("Faculty ID:");
        lbl1.setFont(labelFont);
        t1 = createRoundedTextField();

        JLabel lbl2 = new JLabel("Name:");
        lbl2.setFont(labelFont);
        t2 = createRoundedTextField();

        JLabel lbl3 = new JLabel("Department:");
        lbl3.setFont(labelFont);
        t3 = createRoundedTextField();

        JLabel lbl4 = new JLabel("Email:");
        lbl4.setFont(labelFont);
        t4 = createRoundedTextField();

        JLabel lbl5 = new JLabel("Phone:");
        lbl5.setFont(labelFont);
        t5 = createRoundedTextField();

        // Adding components
        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(lbl1, gbc);
        gbc.gridx = 1;
        formPanel.add(t1, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(lbl2, gbc);
        gbc.gridx = 1;
        formPanel.add(t2, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        formPanel.add(lbl3, gbc);
        gbc.gridx = 1;
        formPanel.add(t3, gbc);

        gbc.gridx = 0; gbc.gridy = 3;
        formPanel.add(lbl4, gbc);
        gbc.gridx = 1;
        formPanel.add(t4, gbc);

        gbc.gridx = 0; gbc.gridy = 4;
        formPanel.add(lbl5, gbc);
        gbc.gridx = 1;
        formPanel.add(t5, gbc);

        mainPanel.add(formPanel, BorderLayout.CENTER);

        // Button Panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        buttonPanel.setBackground(new Color(210, 225, 245)); // Light blue
        buttonPanel.setBorder(new LineBorder(Color.LIGHT_GRAY, 1, true));

        btnAdd = createStyledButton("Add", new Color(76, 175, 80));    // Green
        btnUpdate = createStyledButton("Update", new Color(33, 150, 243)); // Blue
        btnDelete = createStyledButton("Delete", new Color(244, 67, 54)); // Red
        btnView = createStyledButton("View All", new Color(255, 193, 7));  // Yellow

        buttonPanel.add(btnAdd);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnView);

        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        // Actions
        btnAdd.addActionListener(e -> addFaculty());
        btnUpdate.addActionListener(e -> updateFaculty());
        btnDelete.addActionListener(e -> deleteFaculty());
        btnView.addActionListener(e -> viewAllFaculty());

        setVisible(true);
    }

    private JTextField createRoundedTextField() {
        JTextField field = new JTextField(20);
        field.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(Color.GRAY, 1, true),
                new EmptyBorder(8, 10, 8, 10)
        ));
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        return field;
    }

    private JButton createStyledButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setPreferredSize(new Dimension(110, 40));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return button;
    }

    private void clearFields() {
        t1.setText("");
        t2.setText("");
        t3.setText("");
        t4.setText("");
        t5.setText("");
    }

    private void addFaculty() {
        String sql = "INSERT INTO faculty(faculty_id, name, department, email, phone) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setString(1, t1.getText());
            pst.setString(2, t2.getText());
            pst.setString(3, t3.getText());
            pst.setString(4, t4.getText());
            pst.setString(5, t5.getText());
            pst.executeUpdate();

            JOptionPane.showMessageDialog(null, "Faculty added successfully.");
            clearFields();
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error adding faculty.");
        }
    }

    private void updateFaculty() {
        String sql = "UPDATE faculty SET name = ?, department = ?, email = ?, phone = ? WHERE faculty_id = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setString(1, t2.getText());
            pst.setString(2, t3.getText());
            pst.setString(3, t4.getText());
            pst.setString(4, t5.getText());
            pst.setString(5, t1.getText());

            int rows = pst.executeUpdate();
            if (rows > 0) {
                JOptionPane.showMessageDialog(null, "Record updated successfully.");
            } else {
                JOptionPane.showMessageDialog(null, "No matching faculty found.");
            }
            clearFields();
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error updating faculty.");
        }
    }

    private void deleteFaculty() {
        String sql = "DELETE FROM faculty WHERE faculty_id = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setString(1, t1.getText());
            pst.executeUpdate();

            JOptionPane.showMessageDialog(null, "Faculty deleted.");
            clearFields();
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error deleting faculty.");
        }
    }

    private void viewAllFaculty() {
        JFrame viewFrame = new JFrame("All Faculty Records");
        viewFrame.setSize(700, 350);
        viewFrame.setLocationRelativeTo(null);

        String[] columns = {"Faculty ID", "Name", "Department", "Email", "Phone"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        JTable table = new JTable(model);

        try (Connection conn = DBUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM faculty")) {

            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getString("faculty_id"),
                        rs.getString("name"),
                        rs.getString("department"),
                        rs.getString("email"),
                        rs.getString("phone")
                });
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error fetching faculty records.");
        }

        JScrollPane scrollPane = new JScrollPane(table);
        viewFrame.add(scrollPane);
        viewFrame.setVisible(true);
    }
}