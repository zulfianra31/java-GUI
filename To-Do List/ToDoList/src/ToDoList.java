import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JButton;

public class ToDoList {
    public static void main(String[] args) {

        JFrame jendela = new JFrame("To-Do List");
        JPanel layar = new JPanel();
        JButton tombol = new JButton();

        jendela.setSize(400,500);
        jendela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        jendela.setLocationRelativeTo(null);

        jendela.add(layar);
        layar.add(tombol);

        jendela.setVisible(true);
    }
}
