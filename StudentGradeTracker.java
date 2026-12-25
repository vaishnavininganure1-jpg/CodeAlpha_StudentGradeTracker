
import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

public class StudentGradeTracker {

    static ArrayList<Student> students = new ArrayList<>();

    static JLabel totalValue;
    static JLabel averageValue;
    static JLabel topperValue;

    // Professional Colour Theme
    static Color NAVY = new Color(23, 37, 84);
    static Color DARK_NAVY = new Color(15, 23, 42);
    static Color TEAL = new Color(15, 118, 110);
    static Color BACKGROUND = new Color(248, 250, 252);
    static Color WHITE = Color.WHITE;
    static Color TEXT = new Color(51, 65, 85);
    static Color BORDER = new Color(226, 232, 240);

    // Student Class
    static class Student {
        String name, rollNo, subject;
        int marks;

        Student(String name, String rollNo, String subject, int marks) {
            this.name = name;
            this.rollNo = rollNo;
            this.subject = subject;
            this.marks = marks;
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> createDashboard());
    }

    // Main Dashboard
    public static void createDashboard() {

        JFrame frame = new JFrame("Student Grade Tracker");
        frame.setSize(1100, 700);
        frame.setMinimumSize(new Dimension(900, 600));
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new BorderLayout());

        // Sidebar
        JPanel sidebar = new JPanel();
        sidebar.setBackground(NAVY);
        sidebar.setPreferredSize(new Dimension(240, 700));
        sidebar.setLayout(new GridLayout(9, 1, 8, 8));
        sidebar.setBorder(new EmptyBorder(20, 15, 20, 15));

        JLabel logo = new JLabel("  STUDENT TRACKER");
        logo.setForeground(WHITE);
        logo.setFont(new Font("Arial", Font.BOLD, 19));

        JButton dashboardBtn = createButton("Dashboard");
        JButton addBtn = createButton("Add Student");
        JButton viewBtn = createButton("View Students");
        JButton searchBtn = createButton("Search Student");
        JButton resultBtn = createButton("Result Summary");
        JButton deleteBtn = createButton("Delete Student");

        dashboardBtn.addActionListener(e -> updateDashboard());

        addBtn.addActionListener(e -> showAddStudentForm(frame));

        viewBtn.addActionListener(e -> showStudents(frame));

        searchBtn.addActionListener(e -> searchStudent(frame));

        resultBtn.addActionListener(e -> showResultSummary(frame));

        deleteBtn.addActionListener(e -> deleteStudent(frame));

        sidebar.add(logo);
        sidebar.add(dashboardBtn);
        sidebar.add(addBtn);
        sidebar.add(viewBtn);
        sidebar.add(searchBtn);
        sidebar.add(resultBtn);
        sidebar.add(deleteBtn);

        // Main Panel
        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBackground(BACKGROUND);
        mainPanel.setBorder(new EmptyBorder(30, 30, 30, 30));

        // Heading
        JLabel heading = new JLabel("Welcome to Student Grade Tracker");
        heading.setFont(new Font("Arial", Font.BOLD, 28));
        heading.setForeground(DARK_NAVY);

        JLabel subtitle = new JLabel(
            "Smart Result Management System | Manage student performance"
        );
        subtitle.setFont(new Font("Arial", Font.PLAIN, 15));
        subtitle.setForeground(TEXT);

        JPanel topPanel = new JPanel(new GridLayout(2, 1, 5, 5));
        topPanel.setBackground(BACKGROUND);
        topPanel.add(heading);
        topPanel.add(subtitle);

        // Cards
        JPanel cardsPanel = new JPanel(new GridLayout(1, 3, 20, 20));
        cardsPanel.setBackground(BACKGROUND);
        cardsPanel.setBorder(new EmptyBorder(35, 0, 35, 0));

        JPanel card1 = createCard("TOTAL STUDENTS", "0");
        JPanel card2 = createCard("AVERAGE MARKS", "0");
        JPanel card3 = createCard("TOPPER MARKS", "0");

        totalValue = (JLabel) card1.getComponent(1);
        averageValue = (JLabel) card2.getComponent(1);
        topperValue = (JLabel) card3.getComponent(1);

        cardsPanel.add(card1);
        cardsPanel.add(card2);
        cardsPanel.add(card3);

        JLabel info = new JLabel(
            "  Student Performance Dashboard"
        );
        info.setFont(new Font("Arial", Font.BOLD, 19));
        info.setForeground(NAVY);

        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.setBackground(BACKGROUND);
        centerPanel.add(info, BorderLayout.NORTH);
        centerPanel.add(cardsPanel, BorderLayout.CENTER);

        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(centerPanel, BorderLayout.CENTER);

        frame.add(sidebar, BorderLayout.WEST);
        frame.add(mainPanel, BorderLayout.CENTER);

        frame.setVisible(true);
    }

    // Professional Buttons
    public static JButton createButton(String text) {

        JButton button = new JButton(text);
        button.setBackground(NAVY);
        button.setForeground(WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 15));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);
        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setBorder(new EmptyBorder(12, 15, 12, 10));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) {
                button.setBackground(TEAL);
            }

            public void mouseExited(java.awt.event.MouseEvent e) {
                button.setBackground(NAVY);
            }
        });

        return button;
    }

    // Dashboard Cards
    public static JPanel createCard(String title, String value) {

        JPanel card = new JPanel(new GridLayout(2, 1, 5, 5));
        card.setBackground(WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER, 1),
            new EmptyBorder(25, 10, 25, 10)
        ));

        JLabel titleLabel = new JLabel(title, SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        titleLabel.setForeground(TEXT);

        JLabel valueLabel = new JLabel(value, SwingConstants.CENTER);
        valueLabel.setFont(new Font("Arial", Font.BOLD, 34));
        valueLabel.setForeground(TEAL);

        card.add(titleLabel);
        card.add(valueLabel);

        return card;
    }

    // Update Dashboard
    public static void updateDashboard() {

        int total = students.size();
        int sum = 0;
        int highest = 0;

        for (Student s : students) {
            sum += s.marks;
            if (s.marks > highest) {
                highest = s.marks;
            }
        }

        double average = total > 0 ? (double) sum / total : 0;

        totalValue.setText(String.valueOf(total));
        averageValue.setText(String.format("%.2f", average));
        topperValue.setText(String.valueOf(highest));
    }

    // Add Student
    public static void showAddStudentForm(JFrame frame) {

        JTextField nameField = new JTextField(15);
        JTextField rollField = new JTextField(15);
        JTextField subjectField = new JTextField(15);
        JTextField marksField = new JTextField(15);

        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 12));
        panel.setBorder(new EmptyBorder(10, 10, 10, 10));
        panel.setBackground(BACKGROUND);

        panel.add(new JLabel("Student Name:"));
        panel.add(nameField);

        panel.add(new JLabel("Roll Number:"));
        panel.add(rollField);

        panel.add(new JLabel("Subject:"));
        panel.add(subjectField);

        panel.add(new JLabel("Marks (0-100):"));
        panel.add(marksField);

        int result = JOptionPane.showConfirmDialog(
            frame, panel, "Add New Student",
            JOptionPane.OK_CANCEL_OPTION,
            JOptionPane.PLAIN_MESSAGE
        );

        if (result == JOptionPane.OK_OPTION) {

            try {
                String name = nameField.getText().trim();
                String roll = rollField.getText().trim();
                String subject = subjectField.getText().trim();
                int marks = Integer.parseInt(marksField.getText().trim());

                if (name.isEmpty() || roll.isEmpty() || subject.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Please fill all fields!");
                    return;
                }

                if (marks < 0 || marks > 100) {
                    JOptionPane.showMessageDialog(frame, "Marks must be between 0 and 100!");
                    return;
                }

                for (Student s : students) {
                    if (s.rollNo.equalsIgnoreCase(roll)) {
                        JOptionPane.showMessageDialog(frame, "Roll Number already exists!");
                        return;
                    }
                }

                students.add(new Student(name, roll, subject, marks));
                updateDashboard();

                JOptionPane.showMessageDialog(
                    frame, "Student Added Successfully!",
                    "Success", JOptionPane.INFORMATION_MESSAGE
                );

            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(frame, "Please enter valid marks!");
            }
        }
    }

    // View Students
    public static void showStudents(JFrame frame) {

        if (students.isEmpty()) {
            JOptionPane.showMessageDialog(frame, "No student records available!");
            return;
        }

        String[] columns = {"Name", "Roll Number", "Subject", "Marks"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);

        for (Student s : students) {
            model.addRow(new Object[]{
                s.name, s.rollNo, s.subject, s.marks
            });
        }

        JTable table = new JTable(model);
        table.setRowHeight(30);
        table.setFont(new Font("Arial", Font.PLAIN, 14));
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));
        table.getTableHeader().setBackground(NAVY);
        table.getTableHeader().setForeground(WHITE);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setPreferredSize(new Dimension(600, 250));

        JOptionPane.showMessageDialog(
            frame, scrollPane, "Student Records",
            JOptionPane.INFORMATION_MESSAGE
        );
    }

    // Search Student
    public static void searchStudent(JFrame frame) {

        String rollNo = JOptionPane.showInputDialog(
            frame, "Enter Student Roll Number:"
        );

        if (rollNo == null || rollNo.trim().isEmpty()) return;

        for (Student s : students) {
            if (s.rollNo.equalsIgnoreCase(rollNo.trim())) {
                JOptionPane.showMessageDialog(
                    frame,
                    "STUDENT FOUND\n\n" +
                    "Name: " + s.name + "\n" +
                    "Roll Number: " + s.rollNo + "\n" +
                    "Subject: " + s.subject + "\n" +
                    "Marks: " + s.marks
                );
                return;
            }
        }

        JOptionPane.showMessageDialog(frame, "Student Not Found!");
    }

    // Result Summary
    public static void showResultSummary(JFrame frame) {

        if (students.isEmpty()) {
            JOptionPane.showMessageDialog(frame, "No student records available!");
            return;
        }

        int total = students.size();
        int sum = 0;
        int highest = 0;
        int lowest = 100;
        String topper = "";

        for (Student s : students) {
            sum += s.marks;

            if (s.marks > highest) {
                highest = s.marks;
                topper = s.name;
            }

            if (s.marks < lowest) {
                lowest = s.marks;
            }
        }

        double average = (double) sum / total;

        JOptionPane.showMessageDialog(
            frame,
            "RESULT SUMMARY\n\n" +
            "Total Students: " + total + "\n" +
            "Average Marks: " + String.format("%.2f", average) + "\n" +
            "Highest Marks: " + highest + "\n" +
            "Lowest Marks: " + lowest + "\n" +
            "Topper Name: " + topper
        );
    }

    // Delete Student
    public static void deleteStudent(JFrame frame) {

        if (students.isEmpty()) {
            JOptionPane.showMessageDialog(frame, "No student records available!");
            return;
        }

        String rollNo = JOptionPane.showInputDialog(
            frame, "Enter Roll Number to Delete:"
        );

        if (rollNo == null || rollNo.trim().isEmpty()) return;

        for (int i = 0; i < students.size(); i++) {

            Student s = students.get(i);

            if (s.rollNo.equalsIgnoreCase(rollNo.trim())) {

                int choice = JOptionPane.showConfirmDialog(
                    frame,
                    "Are you sure you want to delete " + s.name + "?",
                    "Confirm Delete",
                    JOptionPane.YES_NO_OPTION
                );

                if (choice == JOptionPane.YES_OPTION) {
                    students.remove(i);
                    updateDashboard();

                    JOptionPane.showMessageDialog(
                        frame, "Student Deleted Successfully!"
                    );
                }

                return;
            }
        }

        JOptionPane.showMessageDialog(frame, "Student Not Found!");
    }
}
