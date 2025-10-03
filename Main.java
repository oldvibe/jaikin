import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Chaikin's Algorithm");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 600);

        ChaikinPanel panel = new ChaikinPanel();
        frame.add(panel);

        frame.setVisible(true);
    }
}
