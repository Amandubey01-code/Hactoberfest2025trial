import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class OnlineExaminationSystem extends JFrame implements ActionListener {
    JLabel qLabel;
    JRadioButton opt1, opt2, opt3, opt4;
    JButton nextBtn, submitBtn;
    ButtonGroup bg;
    int count = 0, current = 0;
    int score = 0;

    // Questions and Answers
    String[][] questions = new String[5][5];
    String[][] answers = new String[5][2];

    OnlineExaminationSystem() {
        setTitle("Online Examination System");
        setSize(600, 400);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        qLabel = new JLabel();
        qLabel.setBounds(50, 50, 500, 30);
        add(qLabel);

        bg = new ButtonGroup();

        opt1 = new JRadioButton();
        opt1.setBounds(100, 100, 400, 25);
        add(opt1);

        opt2 = new JRadioButton();
        opt2.setBounds(100, 130, 400, 25);
        add(opt2);

        opt3 = new JRadioButton();
        opt3.setBounds(100, 160, 400, 25);
        add(opt3);

        opt4 = new JRadioButton();
        opt4.setBounds(100, 190, 400, 25);
        add(opt4);

        bg.add(opt1);
        bg.add(opt2);
        bg.add(opt3);
        bg.add(opt4);

        nextBtn = new JButton("Next");
        nextBtn.setBounds(150, 250, 100, 30);
        nextBtn.addActionListener(this);
        add(nextBtn);

        submitBtn = new JButton("Submit");
        submitBtn.setBounds(300, 250, 100, 30);
        submitBtn.addActionListener(this);
        submitBtn.setEnabled(false);
        add(submitBtn);

        loadQuestions();
        setQuestion();

        setVisible(true);
    }

    void loadQuestions() {
        // Q, Option1, Option2, Option3, Option4
        questions[0] = new String[]{"Which keyword is used to inherit a class in Java?", "this", "super", "extends", "implements"};
        questions[1] = new String[]{"Which of these is not a Java feature?", "Object-oriented", "Use of pointers", "Portable", "Dynamic"};
        questions[2] = new String[]{"What is the default value of a boolean variable?", "true", "false", "0", "1"};
        questions[3] = new String[]{"Which package contains the Random class?", "java.util", "java.lang", "java.io", "java.net"};
        questions[4] = new String[]{"Which of these is used to generate documentation?", "javap", "javadoc", "javah", "javac"};

        answers[0][1] = "extends";
        answers[1][1] = "Use of pointers";
        answers[2][1] = "false";
        answers[3][1] = "java.util";
        answers[4][1] = "javadoc";
    }

    void setQuestion() {
        qLabel.setText("Q" + (current + 1) + ": " + questions[current][0]);
        opt1.setText(questions[current][1]);
        opt2.setText(questions[current][2]);
        opt3.setText(questions[current][3]);
        opt4.setText(questions[current][4]);
        bg.clearSelection();
    }

    boolean checkAnswer() {
        String selected = null;
        if (opt1.isSelected()) selected = opt1.getText();
        else if (opt2.isSelected()) selected = opt2.getText();
        else if (opt3.isSelected()) selected = opt3.getText();
        else if (opt4.isSelected()) selected = opt4.getText();

        if (selected != null && selected.equals(answers[current][1])) {
            score++;
            return true;
        }
        return false;
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == nextBtn) {
            if (checkAnswer()) count++;
            current++;
            if (current == 4) {
                nextBtn.setEnabled(false);
                submitBtn.setEnabled(true);
            }
            setQuestion();
        }

        if (e.getSource() == submitBtn) {
            if (checkAnswer()) count++;
            JOptionPane.showMessageDialog(this, "Your Score: " + score + "/5");
            System.exit(0);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new OnlineExaminationSystem());
    }
}
