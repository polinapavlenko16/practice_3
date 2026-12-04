package part3_gui_events;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CalcPanel extends JFrame {
    private JTextField display = new JTextField();
    private double num1 = 0, num2 = 0, result = 0;
    private char operator;

    public CalcPanel() {
        super("Калькулятор");
        setLayout(new BorderLayout());
        setSize(280, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        display.setEditable(false);
        display.setHorizontalAlignment(JTextField.RIGHT);
        add(display, BorderLayout.NORTH);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(4, 4));
        String[] buttons = {
            "7", "8", "9", "/",
            "4", "5", "6", "*",
            "1", "2", "3", "-",
            "0", ".", "=", "+"
        };

        for (String b : buttons) {
            JButton btn = new JButton(b);
            btn.addActionListener(new ButtonHandler());
            panel.add(btn);
        }
        add(panel, BorderLayout.CENTER);
    }

    private class ButtonHandler implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String cmd = e.getActionCommand();
            if ("0123456789.".contains(cmd)) {
                display.setText(display.getText() + cmd);
            } else if ("+-*/".contains(cmd)) {
                num1 = Double.parseDouble(display.getText());
                operator = cmd.charAt(0);
                display.setText("");
            } else if ("=".equals(cmd)) {
                num2 = Double.parseDouble(display.getText());
                switch (operator) {
                    case '+': result = num1 + num2; break;
                    case '-': result = num1 - num2; break;
                    case '*': result = num1 * num2; break;
                    case '/':
                        if (num2 != 0) result = num1 / num2;
                        else { display.setText("Error"); return; }
                        break;
                }
                display.setText(String.valueOf(result));
            }
        }
    }

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> new CalcPanel().setVisible(true));
    }
}
