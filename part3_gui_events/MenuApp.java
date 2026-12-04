package part3_gui_events;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MenuApp extends JFrame {
    private JTextArea textArea;

    public MenuApp() {
        super("Hello Swing");
        setSize(450, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        textArea = new JTextArea("This is the area you can write text.");
        JScrollPane scroll = new JScrollPane(textArea);
        add(scroll, BorderLayout.CENTER);

        // Панель меню
        JMenuBar menuBar = new JMenuBar();
        setJMenuBar(menuBar);

        // Меню Файл
        JMenu fileMenu = new JMenu("Файл");
        JMenuItem saveItem = new JMenuItem("Сохранить");
        JMenuItem exitItem = new JMenuItem("Выйти");
        fileMenu.add(saveItem);
        fileMenu.add(exitItem);
        menuBar.add(fileMenu);

        // Меню Правка
        JMenu editMenu = new JMenu("Правка");
        JMenuItem copyItem = new JMenuItem("Копировать");
        JMenuItem cutItem = new JMenuItem("Вырезать");
        JMenuItem pasteItem = new JMenuItem("Вставить");
        editMenu.add(copyItem);
        editMenu.add(cutItem);
        editMenu.add(pasteItem);
        menuBar.add(editMenu);

        // Меню Справка
        JMenu helpMenu = new JMenu("Справка");
        JMenuItem aboutItem = new JMenuItem("О программе");
        helpMenu.add(aboutItem);
        menuBar.add(helpMenu);

        // Панель с кнопками
        JPanel buttonPanel = new JPanel();
        JButton btn1 = new JButton("Button 1");
        JButton btn2 = new JButton("Button 2");
        buttonPanel.add(btn1);
        buttonPanel.add(btn2);
        add(buttonPanel, BorderLayout.SOUTH);

        // Обработчики
        saveItem.addActionListener(e -> JOptionPane.showMessageDialog(this, "Файл сохранён"));
        exitItem.addActionListener(e -> System.exit(0));
        copyItem.addActionListener(e -> textArea.copy());
        cutItem.addActionListener(e -> textArea.cut());
        pasteItem.addActionListener(e -> textArea.paste());
        aboutItem.addActionListener(e -> JOptionPane.showMessageDialog(this, "Практическая работа №15\nВложенные классы и GUI"));
        btn1.addActionListener(e -> textArea.append("\nНажата кнопка 1"));
        btn2.addActionListener(e -> textArea.append("\nНажата кнопка 2"));
    }

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> new MenuApp().setVisible(true));
    }
}
