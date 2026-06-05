package collegemanagementsystem;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import java.sql.*;

class DBUtil {
    public static final String URL = "jdbc:mysql://localhost:3306/college_db";
    public static final String USER = "root";
    public static final String PASSWORD = "YOUR_PASSWORD";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");//loads the mysql jdbc driver into memory
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}

public class CollegeManagementApp {
	
    public static void main(String[] args) {
        new LoginWindow();
        new SignupWindow();
    }
}


//final
//SQLexception-means the method might throws an sqlexception if the connection fails(wrong url,.....
//exception handling -deals with errors that can occur when a program is running...


class MainMenu extends JFrame {
    MainMenu() {
    	JButton jb1,jb2,jb3,jb4,jb5,jb6;
        setTitle("COLLEGE MANAGEMENT SYSTEM - MAIN MENU");
        setSize(600, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
   
        setLocationRelativeTo(null);

        JPanel outerPanel = new JPanel(new GridBagLayout());
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
       
        Dimension buttonSize = new Dimension(300, 45);
        Font buttonFont = new Font("Arial", Font.BOLD, 15);

         jb1 = new JButton("Manage Students");
         jb2 = new JButton("Manage Courses");
         jb3 = new JButton("Manage Faculty");
         jb4 = new JButton("Fee Management");
         jb5 = new JButton("library & Attendance Management");
         jb6 = new JButton("Exit");

        JButton[] buttons = { jb1, jb2, jb3, jb4, jb5, jb6 };

        for (JButton button : buttons) {
            button.setMaximumSize(buttonSize);
            button.setFont(buttonFont);
            button.setAlignmentX(Component.CENTER_ALIGNMENT);
            panel.add(button);
            panel.add(Box.createVerticalStrut(10)); //adds a vertical gap btw buttons to improve spacing
        }

        jb1.addActionListener(e -> new StudentWindow());
        jb2.addActionListener(e -> new CourseWindow());
        jb3.addActionListener(e -> new FacultyWindow());
        jb4.addActionListener(e -> new FeeWindow());
        jb5.addActionListener(e -> new LibraryAttendanceWindow());
        jb6.addActionListener(e -> System.exit(0));

        outerPanel.add(panel);
        add(outerPanel);
        setVisible(true);
    }
}

//1.
class StudentWindow extends JFrame {  
    JTextField t1, t2, t4, t5;  
    JComboBox<String> deptBox;  
  
    public StudentWindow() {  
        setTitle("Student Management");  
        setSize(750, 500);  
        setLocationRelativeTo(null);  
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);  
  
        JPanel panel = new JPanel(null);  
        panel.setBackground(new Color(240, 228, 255));  
  
        JLabel title = new JLabel("Student Management");  
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));  
        title.setBounds(240, 10, 300, 30);  
        panel.add(title);  
  
        Font labelFont = new Font("Segoe UI", Font.PLAIN, 15);  
  
        int lblX = 120, fieldX = 260, width = 300, height = 30, gap = 45, startY = 70;  //defined for consistent layout placement...
  
        JLabel l1 = new JLabel("Name:");  
        l1.setBounds(lblX, startY, 120, height);  // it will display name at a specific coordinate..
        l1.setFont(labelFont);  
        panel.add(l1);  
  
        t1 = new JTextField();  
        t1.setBounds(fieldX, startY, width, height);  
        panel.add(t1);  
  
        JLabel l2 = new JLabel("Roll Number:");  
        l2.setBounds(lblX, startY + gap, 120, height);  
        l2.setFont(labelFont);  
        panel.add(l2);  
  
        t2 = new JTextField();  
        t2.setBounds(fieldX, startY + gap, width, height);  
        panel.add(t2);  
  
        JLabel l3 = new JLabel("Department:");  
        l3.setBounds(lblX, startY + 2 * gap, 120, height);  
        l3.setFont(labelFont);  
        panel.add(l3);  
  
        deptBox = new JComboBox<>(new String[]{"CSE", "ECE", "EEE", "Civil", "MECH","IT"});  
        deptBox.setBounds(fieldX, startY + 2 * gap, width, height);  
        panel.add(deptBox);  
  
        JLabel l4 = new JLabel("Email:");  
        l4.setBounds(lblX, startY + 3 * gap, 120, height);  
        l4.setFont(labelFont);  
        panel.add(l4);  
  
        t4 = new JTextField();  
        t4.setBounds(fieldX, startY + 3 * gap, width, height);  
        panel.add(t4);  
  
        JLabel l5 = new JLabel("Phone Number:");  
        l5.setBounds(lblX, startY + 4 * gap, 120, height);  
        l5.setFont(labelFont);  
        panel.add(l5);  
  
        t5 = new JTextField();  
        t5.setBounds(fieldX, startY + 4 * gap, width, height);  
        panel.add(t5);  
  
        JButton addBtn = styleButton("Add");  
        addBtn.setBounds(120, 340, 100, 35);  
        panel.add(addBtn);  
  
        JButton updateBtn = styleButton("Update");  
        updateBtn.setBounds(230, 340, 100, 35);  
        panel.add(updateBtn);  
  
        JButton deleteBtn = styleButton("Delete");  
        deleteBtn.setBounds(340, 340, 100, 35);  
        panel.add(deleteBtn);  
  
        JButton viewBtn = styleButton("View All");  
        viewBtn.setBounds(450, 340, 100, 35);  
        panel.add(viewBtn);  
  
        add(panel);  
        setVisible(true);  
  
        addBtn.addActionListener(e -> {  
            String sql = "INSERT INTO students(name, roll_no, department, email, phone) VALUES (?, ?, ?, ?, ?)";  
            try (PreparedStatement pst = DBUtil.getConnection().prepareStatement(sql)) {  
                pst.setString(1, t1.getText());  
                pst.setString(2, t2.getText());  
                pst.setString(3, deptBox.getSelectedItem().toString());  
                pst.setString(4, t4.getText());  
                pst.setString(5, t5.getText());  
                pst.executeUpdate();    //it sends the sql command to the database...
                JOptionPane.showMessageDialog(this, "Student added.");  
                clearFields();  
            } catch (Exception ex) {  
                ex.printStackTrace();  
                JOptionPane.showMessageDialog(this, "Error adding student.");  
            }  
        });  
  
        updateBtn.addActionListener(e -> {  
            String sql = "UPDATE students SET name=?, department=?, email=?, phone=? WHERE roll_no=?";  
            try (PreparedStatement pst = DBUtil.getConnection().prepareStatement(sql)) {  
                pst.setString(1, t1.getText());  
                pst.setString(2, deptBox.getSelectedItem().toString());  
                pst.setString(3, t4.getText());  
                pst.setString(4, t5.getText());  
                pst.setString(5, t2.getText());  
                int rows = pst.executeUpdate();  
                JOptionPane.showMessageDialog(this, rows > 0 ? "Student updated." : "Roll number not found.");  
                clearFields();  
            } catch (Exception ex) {  
                ex.printStackTrace();  
                JOptionPane.showMessageDialog(this, "Update error.");  
            }  
        });  
  
        deleteBtn.addActionListener(e -> {  
            try {  
                String sql = "DELETE FROM students WHERE roll_no=?";  
                PreparedStatement pst = DBUtil.getConnection().prepareStatement(sql);  
                pst.setString(1, t2.getText());  
                pst.executeUpdate();  
                JOptionPane.showMessageDialog(this, "Student deleted.");  
                clearFields();  
            } catch (Exception ex) {  
                ex.printStackTrace();  
                JOptionPane.showMessageDialog(this, "Deletion error.");  
            }  
        });  
  
        viewBtn.addActionListener(e -> {  
            JFrame viewFrame = new JFrame("Student Records");  //opens a new frame titled studentrecords
            viewFrame.setSize(700, 300);  
            viewFrame.setLocationRelativeTo(null);  
  
            String[] columns = {"Name", "Roll No", "Department", "Email", "Phone"};  //defining the column headers
            DefaultTableModel model = new DefaultTableModel(columns, 0); //it is created with appropriate column names & initially 0 rows...
            JTable table = new JTable(model);  //creates a new Jtable using the model defined above..
  
            try (Connection conn = DBUtil.getConnection();  
                 Statement stmt = conn.createStatement();  
                 ResultSet rs = stmt.executeQuery("SELECT * FROM students")) {  
  
                while (rs.next()) {  
                    model.addRow(new Object[]{  
                        rs.getString("name"),  
                        rs.getString("roll_no"),  
                        rs.getString("department"),  
                        rs.getString("email"),  
                        rs.getString("phone")  
                    });  
                }  
  
            } catch (Exception ex) {  
                ex.printStackTrace();  
                JOptionPane.showMessageDialog(this, "Error fetching data.");  
            }  
  
            viewFrame.add(new JScrollPane(table));  
            viewFrame.setVisible(true);  
        });  
    }  
  
    private JButton styleButton(String text) {  
        JButton btn = new JButton(text);  //creating a new button using the text passed as a label
        btn.setBackground(new Color(178, 143, 255));  //rgb values...purple shade
        btn.setForeground(Color.WHITE);  
      //  btn.setFocusPainted(false);  
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));  
        btn.setBorder(BorderFactory.createLineBorder(new Color(150, 120, 220), 1));  
        return btn;  
    }  
  
    private void clearFields() {  
        t1.setText("");  
        t2.setText("");  
        t4.setText("");  
        t5.setText("");  
        deptBox.setSelectedIndex(0);  
    }  
  
    public static void main(String[] args) {  
        new StudentWindow();  
    }  
}
//2.

class CourseWindow extends JFrame {
    private JTextField t1, t2, t4;
    private JComboBox<String> creditBox;
    private JButton btnAdd, btnUpdate, btnDelete, btnView;

    public CourseWindow() {
        setTitle("Course Management");
        setSize(600, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBackground(new Color(255, 253, 208));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        setContentPane(mainPanel);

        JLabel heading = new JLabel("Manage Courses");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 26));
        heading.setHorizontalAlignment(JLabel.CENTER);
        heading.setForeground(new Color(70, 70, 70));
        mainPanel.add(heading, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();           //define spacing and fill behaviour for layout..
        gbc.insets = new Insets(12, 12, 12, 12);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblCourseName = new JLabel("Course Name:");
        t1 = new JTextField(15);

        JLabel lblCourseCode = new JLabel("Course Code:");
        t2 = new JTextField(15);

        JLabel lblCredits = new JLabel("Credits:");
        creditBox = new JComboBox<>(new String[]{"1", "2", "3", "4", "5"});

        JLabel lblInstructor = new JLabel("Instructor:");
        t4 = new JTextField(15);

        Font labelFont = new Font("Segoe UI", Font.PLAIN, 15);
        lblCourseName.setFont(labelFont);
        lblCourseCode.setFont(labelFont);
        lblCredits.setFont(labelFont);
        lblInstructor.setFont(labelFont);

        gbc.gridx = 0; gbc.gridy = 0;                       //gridx and gridy positions the label and its input
        formPanel.add(lblCourseName, gbc);
        gbc.gridx = 1;
        formPanel.add(t1, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(lblCourseCode, gbc);
        gbc.gridx = 1;
        formPanel.add(t2, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        formPanel.add(lblCredits, gbc);
        gbc.gridx = 1;
        formPanel.add(creditBox, gbc);

        gbc.gridx = 0; gbc.gridy = 3;
        formPanel.add(lblInstructor, gbc);
        gbc.gridx = 1;
        formPanel.add(t4, gbc);

        mainPanel.add(formPanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        buttonPanel.setOpaque(false);

        btnAdd = new JButton("Add");
        styleButton(btnAdd, new Color(102, 205, 170));

        btnUpdate = new JButton("Update");
        styleButton(btnUpdate, new Color(100, 149, 237));

        btnDelete = new JButton("Delete");
        styleButton(btnDelete, new Color(255, 99, 71));

        btnView = new JButton("View All");
        styleButton(btnView, new Color(255, 215, 0));

        buttonPanel.add(btnAdd);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnView);

        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        btnAdd.addActionListener(e -> addCourse());
        btnUpdate.addActionListener(e -> updateCourse());
        btnDelete.addActionListener(e -> deleteCourse());
        btnView.addActionListener(e -> viewAllCourses());

        setVisible(true);
    }

    private void styleButton(JButton button, Color color) {
        button.setBackground(color);
        button.setForeground(Color.BLACK);
     //   button.setFocusPainted(false);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setPreferredSize(new Dimension(110, 40));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR)); //changes the mouse cursor to a hand when hovering over the button(a common indicator)..
    }

    private void clearFields() {
        t1.setText("");
        t2.setText("");
        creditBox.setSelectedIndex(0);
        t4.setText("");
    }

    private void addCourse() {
        String sql = "INSERT INTO courses(course_name, course_code, credits, instructor) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setString(1, t1.getText());
            pst.setString(2, t2.getText());
            pst.setString(3, creditBox.getSelectedItem().toString());
            pst.setString(4, t4.getText());
            pst.executeUpdate();

            JOptionPane.showMessageDialog(null, "Course added successfully.");
            clearFields();
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error adding course.");
        }
    }

    private void updateCourse() {
        String sql = "UPDATE courses SET course_name = ?, course_code = ?, credits = ? WHERE instructor = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setString(1, t1.getText());
            pst.setString(2, t2.getText());
            pst.setString(3, creditBox.getSelectedItem().toString());
            pst.setString(4, t4.getText());

            int rows = pst.executeUpdate();
            if (rows > 0) {
                JOptionPane.showMessageDialog(null, "Course updated successfully.");
            } else {
                JOptionPane.showMessageDialog(null, "No matching course found.");
            }
            clearFields();
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error updating course.");
        }
    }

    private void deleteCourse() {
        String sql = "DELETE FROM courses WHERE course_name = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setString(1, t1.getText());
            pst.executeUpdate();

            JOptionPane.showMessageDialog(null, "Course deleted.");
            clearFields();
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error deleting course.");
        }
    }

    private void viewAllCourses() {
        JFrame viewFrame = new JFrame("All Courses");
        viewFrame.setSize(700, 400);
        viewFrame.setLocationRelativeTo(null);

        String[] columns = {"Course_name", "Course_code", "Credits", "Instructor"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        JTable table = new JTable(model);

        try (Connection conn = DBUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM courses")) {

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getString("course_name"),
                    rs.getString("course_code"),
                    rs.getString("credits"),
                    rs.getString("instructor")
                });
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error fetching courses.");
        }

        JScrollPane scrollPane = new JScrollPane(table);
        viewFrame.add(scrollPane);
        viewFrame.setVisible(true);
    }
}