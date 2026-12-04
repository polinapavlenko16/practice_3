import javax.swing.*;

class LabelDemo {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Hello Swing");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(300, 200);
        
        JLabel label = new JLabel("I'm a JLabel", JLabel.CENTER);
        frame.add(label);
        
        frame.setVisible(true);
    }
}
