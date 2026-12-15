import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JButton;
import java.awt.FlowLayout;
import javax.swing.JTextField;
import java.util.ArrayList;
import javax.swing.JList;
import javax.swing.DefaultListModel;

public class ToDoList {
    public static void main(String[] args) {

        JFrame jendela = new JFrame("To-Do List");
        JPanel layar = new JPanel();
        JButton tombol = new JButton("Tambah");
        JTextField inputTugas = new JTextField(15);



        ArrayList<String> daftarTugas = new ArrayList<>();

        daftarTugas.add("Belajar Java");
        daftarTugas.add("Mengerjakan tugas");
        daftarTugas.add("Membaca materi");

        JList<String> daftarTampilan = new JList<>();
        DefaultListModel<String> modelDaftar = new DefaultListModel<>();

        for (String tugas : daftarTugas) {
            modelDaftar.addElement(tugas);
        }

        jendela.setSize(400,500);
        jendela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        jendela.setLocationRelativeTo(null);

        layar.setLayout(new FlowLayout());

        jendela.add(layar);
        layar.add(inputTugas);
        layar.add(tombol);
        layar.add(daftarTampilan);
        daftarTampilan.setModel(modelDaftar);

        tombol.addActionListener(e -> {
            String tugasBaru = inputTugas.getText().trim();

            if(!tugasBaru.isEmpty()){
                daftarTugas.add(tugasBaru);
                modelDaftar.addElement(tugasBaru);

                inputTugas.setText("");
            }
        });

        jendela.setVisible(true);


    }
}
