package part4_gui_events;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Calculator extends JFrame {
    private JTextField tf1 = new JTextField(10);
    private JTextField tf2 = new JTextField(10);
    private JLabel resultLabel = new JLabel("Результат:");
    private JButton btnAdd, btnSub, btnMul, btnDiv;

    public Calculator() {
        super("Калькулятор");
        setLayout(new FlowLayout());
        setSize(300, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        add(new JLabel("1-е число:"));
        add(tf1);
        add(new JLabel("2-е число:"));
        add(tf2);

        JPanel panel = new JPanel();
        btnAdd = new JButton("+");
        btnSub = new JButton("-");
        btnMul = new JButton("*");
        btnDiv = new JButton("/");
        panel.add(btnAdd); panel.add(btnSub); panel.add(btnMul); panel.add(btnDiv);
        add(panel);
        add(resultLabel);

        ActionListener calc = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    double x1 = Double.parseDouble(tf1.getText().trim());
                    double x2 = Double.parseDouble(tf2.getText().trim());
                    double res = 0;
                    String op = ((JButton) e.getSource()).getText();
                    switch (op) {
                        case "+": res = x1 + x2; break;
                        case "-": res = x1 - x2; break;
                        case "*": res = x1 * x2; break;
                        case "/":
                            if (x2 == 0) throw new ArithmeticException("Деление на ноль!");
                            res = x1 / x2;
                            break;
                    }
                    resultLabel.setText("Результат: " + res);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(Calculator.this, "Введите числа!", "Ошибка", JOptionPane.ERROR_MESSAGE);
                } catch (ArithmeticException ex) {
                    JOptionPane.showMessageDialog(Calculator.this, ex.getMessage(), "Ошибка", JOptionPane.ERROR_MESSAGE);
                }
            }
        };
        btnAdd.addActionListener(calc);
        btnSub.addActionListener(calc);
        btnMul.addActionListener(calc);
        btnDiv.addActionListener(calc);
    }

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> new Calculator().setVisible(true));
    }
}
