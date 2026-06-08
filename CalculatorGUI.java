import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

// Logic class (separate)
class CalculatorLogic {

    private double lastResult = 0;

    public double add(double a, double b) {
        lastResult = a + b;
        return lastResult;
    }

    public double sub(double a, double b) {
        lastResult = a - b;
        return lastResult;
    }

    public double mul(double a, double b) {
        lastResult = a * b;
        return lastResult;
    }

    public double div(double a, double b) {
        if (b == 0) return Double.NaN;
        lastResult = a / b;
        return lastResult;
    }

    public double power(double a, double b) {
        lastResult = Math.pow(a, b);
        return lastResult;
    }

    public double getLastResult() {
        return lastResult;
    }
}

// GUI class
public class CalculatorGUI extends JFrame {

    private JTextField num1Field, num2Field, resultField;
    private CalculatorLogic cal = new CalculatorLogic();

    public CalculatorGUI() {

        setTitle("Advanced Calculator");
        setSize(350, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(6, 2, 5, 5));

        add(new JLabel("Number 1:"));
        num1Field = new JTextField();
        add(num1Field);

        add(new JLabel("Number 2:"));
        num2Field = new JTextField();
        add(num2Field);

        JButton addBtn = new JButton("+");
        JButton subBtn = new JButton("-");
        JButton mulBtn = new JButton("*");
        JButton divBtn = new JButton("/");
        JButton powBtn = new JButton("^");
        JButton historyBtn = new JButton("Last Result");

        add(addBtn);
        add(subBtn);
        add(mulBtn);
        add(divBtn);
        add(powBtn);
        add(historyBtn);

        add(new JLabel("Result:"));
        resultField = new JTextField();
        resultField.setEditable(false);
        add(resultField);

        ActionListener action = e -> {
            try {
                double n1 = Double.parseDouble(num1Field.getText());
                double n2 = Double.parseDouble(num2Field.getText());
                double result = 0;

                if (e.getSource() == addBtn)
                    result = cal.add(n1, n2);
                else if (e.getSource() == subBtn)
                    result = cal.sub(n1, n2);
                else if (e.getSource() == mulBtn)
                    result = cal.mul(n1, n2);
                else if (e.getSource() == divBtn)
                    result = cal.div(n1, n2);
                else if (e.getSource() == powBtn)
                    result = cal.power(n1, n2);

                resultField.setText(String.valueOf(result));

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Invalid Input!");
            }
        };

        addBtn.addActionListener(action);
        subBtn.addActionListener(action);
        mulBtn.addActionListener(action);
        divBtn.addActionListener(action);
        powBtn.addActionListener(action);

        historyBtn.addActionListener(e -> {
            resultField.setText("Last: " + cal.getLastResult());
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        new CalculatorGUI();
    }
}