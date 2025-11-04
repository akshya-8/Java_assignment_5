package ass;
import javax.swing.*;
import java.awt.*;

public class GradeView extends JFrame {
    private JTextField marksField = new JTextField(10);
    private JButton calcButton = new JButton("Calculate Grade");
    private JLabel gradeLabel = new JLabel("Grade: ");
    private JLabel remarkLabel = new JLabel("Remark: ");

    public GradeView() {
        setTitle("Enhanced Grade Calculator (MVC)");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(5, 1, 5, 5));
        setLocationRelativeTo(null);

        // Header
        JLabel titleLabel = new JLabel("Grade Calculator", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        add(titleLabel);

        // Input area
        JPanel inputPanel = new JPanel();
        inputPanel.add(new JLabel("Enter Marks (%): "));
        inputPanel.add(marksField);
        add(inputPanel);

        // Button
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(calcButton);
        add(buttonPanel);

        // Grade display
        gradeLabel.setFont(new Font("Arial", Font.BOLD, 16));
        gradeLabel.setHorizontalAlignment(SwingConstants.CENTER);
        add(gradeLabel);

        // Remark display
        remarkLabel.setHorizontalAlignment(SwingConstants.CENTER);
        remarkLabel.setFont(new Font("Arial", Font.ITALIC, 14));
        add(remarkLabel);
    }

    public String getMarksInput() {
        return marksField.getText();
    }

    public JButton getCalcButton() {
        return calcButton;
    }

    // Update GUI with new data
    public void setGradeAndRemark(String grade, String remark, Color color) {
        gradeLabel.setText("Grade: " + grade);
        gradeLabel.setForeground(color);
        remarkLabel.setText("Remark: " + remark);
    }

    public void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
    }
}
