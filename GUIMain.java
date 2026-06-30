import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
public class GUIMain
{
    private static GradeManager manager = new GradeManager();
    private static JTextArea reportArea;
    private static JTextField nameField;
    private static JTextField gradeField;
    public static void main(String[] args)
    {
        JFrame frame = new JFrame("Student Grade Tracker");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 500);
        frame.setLayout(new BorderLayout(10, 10));

        frame.add(buildInputPanel(), BorderLayout.NORTH);
        frame.add(buildReportArea(), BorderLayout.CENTER);
        frame.add(buildReportButton(), BorderLayout.SOUTH);

        frame.setLocationRelativeTo(null); // center on screen
        frame.setVisible(true);
    }
    private static JPanel buildInputPanel() {
        JPanel panel = new JPanel(new GridLayout(3, 2, 5, 5));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        nameField = new JTextField();
        gradeField = new JTextField();

        JButton addStudentBtn = new JButton("Add Student");
        JButton addGradeBtn = new JButton("Add Grade");

        addStudentBtn.addActionListener(GUIMain::handleAddStudent);
        addGradeBtn.addActionListener(GUIMain::handleAddGrade);

        panel.add(new JLabel("Student Name:"));
        panel.add(nameField);
        panel.add(new JLabel("Grade (0-100):"));
        panel.add(gradeField);
        panel.add(addStudentBtn);
        panel.add(addGradeBtn);

        return panel;
    }
    private static JScrollPane buildReportArea() {
        reportArea = new JTextArea();
        reportArea.setEditable(false);
        reportArea.setFont(new Font("Monospaced", Font.PLAIN, 13));
        return new JScrollPane(reportArea);
    }
    private static JPanel buildReportButton() {
        JPanel panel = new JPanel();
        JButton reportBtn = new JButton("Generate Summary Report");
        reportBtn.addActionListener(e -> reportArea.setText(manager.getReportText()));
        panel.add(reportBtn);
        return panel;
    }
    private static void handleAddStudent(ActionEvent e) {
        String name = nameField.getText().trim();

        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Please enter a student name.");
            return;
        }

        boolean added = manager.addStudent(name);
        if (added) {
            JOptionPane.showMessageDialog(null, "Student \"" + name + "\" added.");
            nameField.setText("");
        } else {
            JOptionPane.showMessageDialog(null, "Student \"" + name + "\" already exists.");
        }
    }

    private static void handleAddGrade(ActionEvent e) {
        String name = nameField.getText().trim();
        String gradeText = gradeField.getText().trim();

        if (name.isEmpty() || gradeText.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Enter both a name and a grade.");
            return;
        }

        try {
            double grade = Double.parseDouble(gradeText);

            if (grade < 0 || grade > 100) {
                JOptionPane.showMessageDialog(null, "Grade must be between 0 and 100.");
                return;
            }

            if (manager.findStudent(name) == null) {
                JOptionPane.showMessageDialog(null, "Student \"" + name + "\" not found. Add them first.");
                return;
            }

            manager.addGradeToStudent(name, grade);
            gradeField.setText("");
            JOptionPane.showMessageDialog(null, "Grade " + grade + " added to " + name + ".");

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null, "Please enter a valid number for the grade.");
        }
    }
}