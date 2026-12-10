import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JButton;
import java.awt.FlowLayout;
import javax.swing.JTextField;

public class ToDoList {
    public static void main(String[] args) {

        JFrame jendela = new JFrame("To-Do List");
        JPanel layar = new JPanel();
        JButton tombol = new JButton("Tambah");
        JTextField inputTugas = new JTextField(15);


        jendela.setSize(400,500);
        jendela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        jendela.setLocationRelativeTo(null);

        layar.setLayout(new FlowLayout());

        jendela.add(layar);
        layar.add(tombol);
        layar.add(inputTugas);
        layar.add(tombol);

        jendela.setVisible(true);
    }
}
