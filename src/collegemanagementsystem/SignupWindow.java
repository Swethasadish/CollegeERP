package collegemanagementsystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class SignupWindow extends JFrame {
    private JTextField nameField, usernameField, emailField, mobileField;
    private JPasswordField passwordField;

    public SignupWindow() {
        setTitle("College Signup Portal");
        setSize(650, 450);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel leftPanel = new JPanel();
        leftPanel.setBackground(new Color(15, 52, 96));
        leftPanel.setBounds(0, 0, 250, 450);
        leftPanel.setLayout(null);

        JLabel logo = new JLabel("College Portal");
        logo.setFont(new Font("Segoe UI", Font.BOLD, 20));
        logo.setForeground(Color.WHITE);
        logo.setBounds(40, 180, 200, 30);
        leftPanel.add(logo);

        JPanel rightPanel = new JPanel();
        rightPanel.setBounds(250, 0, 400, 450);
        rightPanel.setLayout(null);

        JLabel titleLabel = new JLabel("Create a New Account");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        titleLabel.setForeground(new Color(0, 51, 153));
        titleLabel.setBounds(100, 20, 250, 30);
        rightPanel.add(titleLabel);

        JLabel nameLabel = new JLabel("Full Name:");
        nameLabel.setBounds(50, 70, 100, 25);
        rightPanel.add(nameLabel);

        nameField = new JTextField();
        nameField.setBounds(160, 70, 180, 25);
        rightPanel.add(nameField);

        JLabel usernameLabel = new JLabel("Username:");
        usernameLabel.setBounds(50, 110, 100, 25);
        rightPanel.add(usernameLabel);

        usernameField = new JTextField();
        usernameField.setBounds(160, 110, 180, 25);
        rightPanel.add(usernameField);

        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setBounds(50, 150, 100, 25);
        rightPanel.add(passwordLabel);

        passwordField = new JPasswordField();
        passwordField.setBounds(160, 150, 180, 25);
        rightPanel.add(passwordField);

        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setBounds(50, 190, 100, 25);
        rightPanel.add(emailLabel);

        emailField = new JTextField();
        emailField.setBounds(160, 190, 180, 25);
        rightPanel.add(emailField);

        JLabel mobileLabel = new JLabel("Mobile:");
        mobileLabel.setBounds(50, 230, 100, 25);
        rightPanel.add(mobileLabel);

        mobileField = new JTextField();
        mobileField.setBounds(160, 230, 180, 25);
        rightPanel.add(mobileField);

        JButton registerBtn = new JButton("Register");
        registerBtn.setBounds(80, 290, 100, 30);
        registerBtn.setBackground(new Color(0, 102, 204));
        registerBtn.setForeground(Color.WHITE);
        rightPanel.add(registerBtn);

        JButton backBtn = new JButton("Back");
        backBtn.setBounds(200, 290, 100, 30);
        backBtn.setBackground(new Color(0, 102, 204));
        backBtn.setForeground(Color.WHITE);
        rightPanel.add(backBtn);

        backBtn.addActionListener(e -> {
            dispose();
            new LoginWindow();
        });

        registerBtn.addActionListener(e -> {
            String name = nameField.getText();
            String username = usernameField.getText();
            String password = new String(passwordField.getPassword());
            String email = emailField.getText();
            String mobile = mobileField.getText();

            try {
                Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/college_db", "root", "sitaram2**5"
                );
                String query = "INSERT INTO user (name, username, password, email, mobile) VALUES (?, ?, ?, ?, ?)";
                PreparedStatement pst = con.prepareStatement(query);
                pst.setString(1, name);
                pst.setString(2, username);
                pst.setString(3, password);
                pst.setString(4, email);
                pst.setString(5, mobile);

                int rows = pst.executeUpdate();
                if (rows > 0) {
                    JOptionPane.showMessageDialog(null, "Registration successful! Please log in.");
                    dispose();
                    new LoginWindow();
                } else {
                    JOptionPane.showMessageDialog(null, "Registration failed. Try again.");
                }

                pst.close();
                con.close();
            } catch (SQLIntegrityConstraintViolationException ex) {
                JOptionPane.showMessageDialog(null, "Username already exists.");
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(null, "Error during registration."+ ex.getMessage());
            }
        });

        add(leftPanel);
        add(rightPanel);
        setVisible(true);
    }

    public static void main(String[] args) {
        new SignupWindow();
    }
}