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
        JButton tombolHapus = new JButton("Hapus");
        JButton tombolStatus = new JButton("Selesai / Batal");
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
        layar.add(tombolHapus);
        layar.add(daftarTampilan);
        layar.add(tombolStatus);
        daftarTampilan.setModel(modelDaftar);

        tombolHapus.addActionListener(e -> {
            int indeksDipilih = daftarTampilan.getSelectedIndex();

            if (indeksDipilih != -1) {
                daftarTugas.remove(indeksDipilih);
                modelDaftar.remove(indeksDipilih);
            }
        });

        tombolStatus.addActionListener(e -> {
            int indeksDipilih = daftarTampilan.getSelectedIndex();

            if (indeksDipilih != -1) {
                String tugasDipilih = daftarTugas.get(indeksDipilih);
                String tugasBaru;

                if (tugasDipilih.startsWith("✓ ")) {
                    tugasBaru = tugasDipilih.substring(2);
                } else {
                    tugasBaru = "✓ " + tugasDipilih;
                }

                daftarTugas.set(indeksDipilih, tugasBaru);
                modelDaftar.setElementAt(tugasBaru, indeksDipilih);
            }
        });
        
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
