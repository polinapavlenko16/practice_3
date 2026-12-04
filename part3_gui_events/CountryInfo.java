package part3_gui_events;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;

public class CountryInfo extends JFrame {
    private JComboBox<String> combo;
    private JTextArea infoArea;

    public CountryInfo() {
        super("Информация о странах");
        setLayout(new BorderLayout());
        setSize(380, 260);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        String[] countries = {"Австралия", "Китай", "Англия", "Россия"};
        combo = new JComboBox<>(countries);
        infoArea = new JTextArea(5, 25);
        infoArea.setEditable(false);
        JScrollPane scroll = new JScrollPane(infoArea);

        add(combo, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);

        combo.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent e) {
                if (e.getStateChange() == ItemEvent.SELECTED) {
                    String country = (String) combo.getSelectedItem();
                    String info = switch (country) {
                        case "Австралия" -> "Столица: Канберра. Континент: Австралия.";
                        case "Китай" -> "Столица: Пекин. Самая населённая страна мира.";
                        case "Англия" -> "Столица: Лондон. Входит в состав Великобритании.";
                        case "Россия" -> "Столица: Москва. Самая большая страна по площади.";
                        default -> "";
                    };
                    infoArea.setText(info);
                }
            }
        });
    }

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> new CountryInfo().setVisible(true));
    }
}
