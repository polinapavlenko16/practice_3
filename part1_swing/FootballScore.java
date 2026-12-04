package part1_swing;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


public class FootballScore extends JFrame {
    private int acMilan = 0, realMadrid = 0;
    private JLabel resultLabel = new JLabel("Result: 0 X 0");
    private JLabel scorerLabel = new JLabel("Last Scorer: N/A");
    private JLabel winnerLabel = new JLabel("Winner: DRAW");

    public FootballScore() {
        super("Football Score");
        setLayout(new FlowLayout());
        setSize(350, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JButton acButton = new JButton("AC Milan");
        JButton realButton = new JButton("Real Madrid");

        add(acButton);
        add(realButton);
        add(resultLabel);
        add(scorerLabel);
        add(winnerLabel);

        ActionListener goal = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (e.getSource() == acButton) {
                    acMilan++;
                    scorerLabel.setText("Last Scorer: AC Milan");
                } else {
                    realMadrid++;
                    scorerLabel.setText("Last Scorer: Real Madrid");
                }
                resultLabel.setText("Result: " + acMilan + " X " + realMadrid);

                if (acMilan >= 2 && acMilan > realMadrid) {
                    winnerLabel.setText("Winner: AC Milan");
                } else if (realMadrid >= 2 && realMadrid > acMilan) {
                    winnerLabel.setText("Winner: Real Madrid");
                } else {
                    winnerLabel.setText("Winner: DRAW");
                }
            }
        };
        acButton.addActionListener(goal);
        realButton.addActionListener(goal);
    }

    public static void main(String[] args) {
        // Запуск в потоке обработки событий, как требует Swing
        EventQueue.invokeLater(() -> new FootballScore().setVisible(true));
    }
}
