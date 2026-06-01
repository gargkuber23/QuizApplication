import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class Quiz extends JFrame implements ActionListener {
    JLabel questionLabel;
    JRadioButton opt1, opt2, opt3, opt4;
    ButtonGroup bg;
    JButton nextButton;
    int currentQuestion = 0;
    int score = 0;
    String[] questions = {
            "Which keyword is used to inherit a class in Java?",
            "Which package contains Swing classes?",
            "Which method is the entry point of a Java program?",
            "Which data type stores true or false values?",
            "Which operator is used for comparison?"
    };
    String[][] options = {
            {"implements", "extends", "inherit", "super"},
            {"java.io", "java.util", "javax.swing", "java.awt"},
            {"start()", "main()", "run()", "init()"},
            {"int", "char", "boolean", "double"},
            {"=", "==", "+", "%"}
    };
    int[] answers = {1, 2, 1, 2, 1};
    public Quiz() {
        setTitle("Quiz Application");
        setSize(600, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        questionLabel = new JLabel();
        questionLabel.setFont(new Font("Arial", Font.BOLD, 16));
        opt1 = new JRadioButton();
        opt2 = new JRadioButton();
        opt3 = new JRadioButton();
        opt4 = new JRadioButton();
        bg = new ButtonGroup();
        bg.add(opt1);
        bg.add(opt2);
        bg.add(opt3);
        bg.add(opt4);
        JPanel optionPanel = new JPanel();
        optionPanel.setLayout(new GridLayout(4, 1));
        optionPanel.add(opt1);
        optionPanel.add(opt2);
        optionPanel.add(opt3);
        optionPanel.add(opt4);
        nextButton = new JButton("Next");
        nextButton.addActionListener(this);
        add(questionLabel, BorderLayout.NORTH);
        add(optionPanel, BorderLayout.CENTER);
        add(nextButton, BorderLayout.SOUTH);
        loadQuestion();
        setVisible(true);
    }
    public void loadQuestion() {
        if (currentQuestion < questions.length) {
            questionLabel.setText(
                    "Q" + (currentQuestion + 1) + ": " +
                    questions[currentQuestion]);
            opt1.setText(options[currentQuestion][0]);
            opt2.setText(options[currentQuestion][1]);
            opt3.setText(options[currentQuestion][2]);
            opt4.setText(options[currentQuestion][3]);
            bg.clearSelection();
        }
    }
    public void actionPerformed(ActionEvent e) {
        int selected = -1;
        if (opt1.isSelected()) selected = 0;
        if (opt2.isSelected()) selected = 1;
        if (opt3.isSelected()) selected = 2;
        if (opt4.isSelected()) selected = 3;
        if (selected == answers[currentQuestion]) {
            score++;
        }
        currentQuestion++;
        if (currentQuestion < questions.length) {
            loadQuestion();
        } else {
            JOptionPane.showMessageDialog(
                    this,
                    "Quiz Completed!\n\nScore: " +
                    score + " / " + questions.length
            );
            System.exit(0);
        }
    }
    public static void main(String[] args) {
        new Quiz();
    }
}