import javax.swing.JFrame;
import javax.swing.JLabel;

public class HelloWorld {
    public static void main(String[] args) {
        // Membuat window
        JFrame frame = new JFrame("Program JFC Pertama");
        frame.setSize(400, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Menambahkan label
        JLabel label = new JLabel("Hello, Akbar", JLabel.CENTER);
        frame.add(label);

        // Menampilkan window
        frame.setVisible(true);
    }
}
