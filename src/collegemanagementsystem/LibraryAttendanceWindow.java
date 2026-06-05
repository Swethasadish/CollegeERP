package collegemanagementsystem;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class LibraryAttendanceWindow extends JFrame {
    private JTextField bookField, studentBookField;
    private JTextField attendanceRollField, dateField;

    public LibraryAttendanceWindow() {
        setTitle("Library & Attendance Management");
        setSize(800, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        getContentPane().setBackground(new Color(245, 248, 255)); // Light background
        setLayout(new BorderLayout(15, 15));

        JLabel header = new JLabel("Library & Attendance Management");
        header.setFont(new Font("Segoe UI", Font.BOLD, 24));
        header.setHorizontalAlignment(SwingConstants.CENTER);
        header.setForeground(new Color(50, 50, 50));
        add(header, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel(new GridLayout(1, 2, 20, 10));
        centerPanel.setBackground(new Color(245, 248, 255));
        centerPanel.setBorder(new EmptyBorder(10, 20, 20, 20));

        centerPanel.add(createLibraryPanel());
        centerPanel.add(createAttendancePanel());

        add(centerPanel, BorderLayout.CENTER);

        setVisible(true);
    }

    private JPanel createLibraryPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(255, 255, 255));
        panel.setBorder(createStyledBorder("Library Section"));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0;
        gbc.gridy = 0;
        panel.add(createLabel("Book Name:"), gbc);

        gbc.gridx = 1;
        bookField = new JTextField(15);
        panel.add(bookField, gbc);

        gbc.gridx = 0;
        gbc.gridy++;
        panel.add(createLabel("Student Roll No:"), gbc);

        gbc.gridx = 1;
        studentBookField = new JTextField(15);
        panel.add(studentBookField, gbc);

        gbc.gridx = 0;
        gbc.gridy++;
        panel.add(createButton("Add Book", e -> addBook()), gbc);

        gbc.gridx = 1;
        panel.add(createButton("Issue Book", e -> issueBook()), gbc);

        gbc.gridx = 0;
        gbc.gridy++;
        gbc.gridwidth = 2;
        panel.add(createButton("View Books", e -> showTable("SELECT * FROM books", new String[]{"ID", "Book Name"})), gbc);

        gbc.gridy++;
        panel.add(createButton("View Issued Books",e-> showTable("SELECT * FROM issued_books",new String[] {"Issue ID","Book Name","Roll No","Issue Date"})),gbc);
        return panel;
    }

    private JPanel createAttendancePanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(255, 255, 255));
        panel.setBorder(createStyledBorder("Attendance Section"));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0;
        gbc.gridy = 0;
        panel.add(createLabel("Roll No:"), gbc);

        gbc.gridx = 1;
        attendanceRollField = new JTextField(15);
        panel.add(attendanceRollField, gbc);

        gbc.gridx = 0;
        gbc.gridy++;
        panel.add(createLabel("Date (YYYY-MM-DD):"), gbc);

        gbc.gridx = 1;
        dateField = new JTextField(15);
        panel.add(dateField, gbc);

        gbc.gridx = 0;
        gbc.gridy++;
        panel.add(createButton("Mark Attendance", e -> markAttendance()), gbc);

        gbc.gridx = 1;
        panel.add(createButton("View Attendance", e -> showTable("SELECT * FROM attendance", new String[]{"ID", "Roll No", "Date"})), gbc);

        return panel;
    }

    private JButton createButton(String text, ActionListener listener) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setBackground(new Color(100, 149, 237)); // Light blue
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setBorder(new LineBorder(new Color(180, 200, 255), 1, true));
        btn.setPreferredSize(new Dimension(140, 40));
        btn.addActionListener(listener);
        return btn;
    }

    private JLabel createLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        label.setForeground(new Color(60, 60, 60));
        return label;
    }

    private TitledBorder createStyledBorder(String title) {
        TitledBorder border = BorderFactory.createTitledBorder(title);
        border.setTitleFont(new Font("Segoe UI", Font.BOLD, 17));
        border.setTitleColor(new Color(80, 80, 80));
        return border;
    }

    private void showMsg(String msg) {
        JOptionPane.showMessageDialog(this, msg);
    }

    private void showTable(String query, String[] columns) {
        JFrame tableFrame = new JFrame("View Data");
        tableFrame.setSize(500, 300);
        tableFrame.setLocationRelativeTo(null);

        DefaultTableModel model = new DefaultTableModel();
        JTable table = new JTable(model);

        for (String col : columns) {
            model.addColumn(col);
        }

        try {
            Connection con = DBUtil.getConnection();
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(query);
            while (rs.next()) {
                Object[] row = new Object[columns.length];
                for (int i = 0; i < columns.length; i++) {
                    row[i] = rs.getObject(i + 1);
                }
                model.addRow(row);
            }
        } catch (Exception e) {
            e.printStackTrace();
            showMsg("Error loading data.");
        }

        JScrollPane scrollPane = new JScrollPane(table);
        tableFrame.add(scrollPane);
        tableFrame.setVisible(true);
    }

    private void addBook() {
        try {
            PreparedStatement pst = DBUtil.getConnection().prepareStatement("INSERT INTO books(book_name) VALUES (?)");
            pst.setString(1, bookField.getText());
            pst.executeUpdate();
            showMsg("Book added.");
            bookField.setText("");
        } catch (Exception ex) {
            showMsg("Error adding book.");
        }
    }

    private void issueBook() {
        try {
            PreparedStatement pst = DBUtil.getConnection().prepareStatement("INSERT INTO issued_books(book_name, roll_no) VALUES (?, ?)");
            pst.setString(1, bookField.getText());
            pst.setString(2, studentBookField.getText());
            pst.executeUpdate();
            showMsg("Book issued.");
            bookField.setText("");
            studentBookField.setText("");
        } catch (Exception ex) {
            showMsg("Error issuing book.");
        }
    }

    private void markAttendance() {
        try {
            PreparedStatement pst = DBUtil.getConnection().prepareStatement("INSERT INTO attendance(roll_no, date) VALUES (?, ?)");
            pst.setString(1, attendanceRollField.getText());
            pst.setString(2, dateField.getText());
            pst.executeUpdate();
            showMsg("Attendance marked.");
            attendanceRollField.setText("");
            dateField.setText("");
        } catch (Exception ex) {
            showMsg("Error marking attendance.");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(LibraryAttendanceWindow::new);
    }
}