import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class GradeChecker extends JFrame implements ActionListener {

    JLabel titleLabel, scoreLabel, resultLabel;
    JTextField scoreField;
    JButton checkButton;

    public GradeChecker() {

        setTitle("Grade Checker");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(null);

        titleLabel = new JLabel("Student Grade Checker");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setBounds(90, 20, 250, 30);

        scoreLabel = new JLabel("Enter Score:");
        scoreLabel.setBounds(50, 80, 100, 25);

        scoreField = new JTextField();
        scoreField.setBounds(150, 80, 150, 30);

        checkButton = new JButton("Check Grade");
        checkButton.setBounds(120, 130, 140, 35);
        checkButton.addActionListener(this);

        resultLabel = new JLabel("");
        resultLabel.setFont(new Font("Arial", Font.BOLD, 16));
        resultLabel.setBounds(120, 180, 200, 30);

        panel.add(titleLabel);
        panel.add(scoreLabel);
        panel.add(scoreField);
        panel.add(checkButton);
        panel.add(resultLabel);

        add(panel);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        try {
            int score = Integer.parseInt(scoreField.getText());

            String grade;

            if (score >= 80) {
                grade = "A";
            } else if (score >= 70) {
                grade = "B";
            } else if (score >= 60) {
                grade = "C";
            } else if (score >= 50) {
                grade = "D";
            } else {
                grade = "FAIL";
            }

            resultLabel.setText("Your Grade: " + grade);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    "Please enter a valid number!");
        }
    }

    public static void main(String[] args) {
        new GradeChecker();
    }
}