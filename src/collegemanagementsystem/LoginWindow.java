package collegemanagementsystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class LoginWindow extends JFrame {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JCheckBox showPassword;

    public LoginWindow() {
        setTitle("College Login Portal");
        setSize(600, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);

        // Left Panel
        JPanel leftPanel = new JPanel();
        leftPanel.setBackground(new Color(0, 51, 102));
        leftPanel.setBounds(0, 0, 200, 350);
        leftPanel.setLayout(null);

        JLabel logoLabel = new JLabel("College Portal");
        logoLabel.setForeground(Color.WHITE);
        logoLabel.setFont(new Font("Arial", Font.BOLD, 18));
        logoLabel.setBounds(30, 140, 150, 30);
        leftPanel.add(logoLabel);
        add(leftPanel);

        // Right Panel
        JPanel rightPanel = new JPanel();
        rightPanel.setBounds(200, 0, 400, 350);
        rightPanel.setLayout(null);
        add(rightPanel);

        JLabel titleLabel = new JLabel("Login to Your Account");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setBounds(100, 20, 250, 30);
        rightPanel.add(titleLabel);

        JLabel usernameLabel = new JLabel("Username:");
        usernameLabel.setBounds(50, 70, 100, 30);
        rightPanel.add(usernameLabel);

        usernameField = new JTextField();
        usernameField.setBounds(160, 70, 180, 30);
        rightPanel.add(usernameField);

        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setBounds(50, 120, 100, 30);
        rightPanel.add(passwordLabel);

        passwordField = new JPasswordField();
        passwordField.setBounds(160, 120, 180, 30);
        rightPanel.add(passwordField);

        showPassword = new JCheckBox("Show Password");
        showPassword.setBounds(160, 160, 150, 25);
        showPassword.addActionListener(e -> {
            passwordField.setEchoChar(showPassword.isSelected() ? (char) 0 : '•');
        });
        rightPanel.add(showPassword);

        JButton loginBtn = new JButton("Login");
        loginBtn.setBounds(70, 200, 100, 30);
        loginBtn.setBackground(new Color(0, 102, 204));
        loginBtn.setForeground(Color.WHITE);
        rightPanel.add(loginBtn);

        JButton resetBtn = new JButton("Reset");
        resetBtn.setBounds(200, 200, 100, 30);
        resetBtn.setBackground(new Color(0, 102, 204));
        resetBtn.setForeground(Color.WHITE);
        rightPanel.add(resetBtn);

        JLabel signupLabel = new JLabel("New user? Register here");
        signupLabel.setBounds(110, 250, 200, 30);
        signupLabel.setForeground(Color.BLUE);
        signupLabel.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        rightPanel.add(signupLabel);

        // Button Actions
        loginBtn.addActionListener(e -> loginAction());
        resetBtn.addActionListener(e -> {
            usernameField.setText("");
            passwordField.setText("");
        });
        signupLabel.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                new SignupWindow();
                dispose();
            }
            
        });

        setVisible(true);
    }

    private void loginAction() {
        String username = usernameField.getText();
        String password = String.valueOf(passwordField.getPassword());

        try {
            Connection con = DBUtil.getConnection();
            String sql = "SELECT * FROM user WHERE username = ? AND password = ?";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, username);
            pst.setString(2, password);
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                JOptionPane.showMessageDialog(this, "Login Successful!");
                dispose();
                new MainMenu(); // replace with your MainMenu class
            } else {
                JOptionPane.showMessageDialog(this, "User not found. Please register first.");
            }
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Database Error.");
        }
    }

    public static void main(String[] args) {
        new LoginWindow();
    }
}