import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SortedList test = new SortedList();
        test.DEBUG_TEST();
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new GUI();
            }
        });
    }
}