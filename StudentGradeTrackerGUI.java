import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

class Student {
    private String name;
    private double grade;

    public Student(String name, double grade) {
        this.name = name;
        this.grade = grade;
    }

    public String getName() { return name; }

    public double getGrade() { return grade; }
}

public class StudentGradeTrackerGUI extends JFrame {

    private JTextField nameField, gradeField;
    private JTextArea resultArea;
    private ArrayList<Student> students = new ArrayList<>();

    public StudentGradeTrackerGUI() {
        setTitle("🎓 Student Grade Tracker");
        setSize(500, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Top input panel
        JPanel inputPanel = new JPanel(new GridLayout(3, 2, 10, 10));
        inputPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        inputPanel.add(new JLabel("Student Name:"));
        nameField = new JTextField();
        inputPanel.add(nameField);

        inputPanel.add(new JLabel("Grade:"));
        gradeField = new JTextField();
        inputPanel.add(gradeField);

        JButton addButton = new JButton("Add Student");
        inputPanel.add(addButton);

        JButton summaryButton = new JButton("Show Summary");
        inputPanel.add(summaryButton);

        add(inputPanel, BorderLayout.NORTH);

        // Result area
        resultArea = new JTextArea();
        resultArea.setEditable(false);
        resultArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        add(new JScrollPane(resultArea), BorderLayout.CENTER);

        // Add student action
        addButton.addActionListener(e -> {
            String name = nameField.getText();
            String gradeText = gradeField.getText();

            if (name.isEmpty() || gradeText.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter both name and grade.");
                return;
            }

            try {
                double grade = Double.parseDouble(gradeText);
                if (grade < 0 || grade > 100) {
                    JOptionPane.showMessageDialog(this, "Grade should be between 0 and 100.");
                    return;
                }
                students.add(new Student(name, grade));
                resultArea.append("✔ Added: " + name + " - " + grade + "\n");
                nameField.setText("");
                gradeField.setText("");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid grade. Enter a numeric value.");
            }
        });

        // Show summary action
        summaryButton.addActionListener(e -> showSummary());
    }

    private void showSummary() {
        if (students.isEmpty()) {
            resultArea.setText("❗ No student data available.\n");
            return;
        }

        double total = 0, highest = Double.MIN_VALUE, lowest = Double.MAX_VALUE;
        String topStudent = "", lowStudent = "";

        for (Student s : students) {
            double g = s.getGrade();
            total += g;

            if (g > highest) {
                highest = g;
                topStudent = s.getName();
            }

            if (g < lowest) {
                lowest = g;
                lowStudent = s.getName();
            }
        }

        double average = total / students.size();

        resultArea.append("\n📊 Grade Summary:\n");
        resultArea.append("Total Students: " + students.size() + "\n");
        resultArea.append(String.format("Average Grade: %.2f\n", average));
        resultArea.append(String.format("Highest Grade: %.2f (%s)\n", highest, topStudent));
        resultArea.append(String.format("Lowest Grade: %.2f (%s)\n", lowest, lowStudent));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            StudentGradeTrackerGUI tracker = new StudentGradeTrackerGUI();
            tracker.setVisible(true);
        });
    }
}
