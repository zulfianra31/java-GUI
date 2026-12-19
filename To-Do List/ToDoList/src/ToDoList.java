import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JButton;
import java.awt.FlowLayout;
import javax.swing.JTextField;
import java.util.ArrayList;
import javax.swing.JList;
import javax.swing.DefaultListModel;
import java.awt.BorderLayout;
import javax.swing.JScrollPane;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.io.IOException;
import javax.swing.JOptionPane;

public class ToDoList {
    public static void main(String[] args) {

        JFrame jendela = new JFrame("To-Do List");
        JPanel layar = new JPanel();
        JButton tombol = new JButton("Tambah");
        JButton tombolHapus = new JButton("Hapus");
        JButton tombolStatus = new JButton("Selesai / Batal");
        JButton tombolEdit = new JButton("Edit");
        JTextField inputTugas = new JTextField(15);


        ArrayList<String> daftarTugas = new ArrayList<>();

        Path lokasiFile = Paths.get("daftar-tugas.txt");

        try {
            if (Files.exists(lokasiFile)) {
                daftarTugas.addAll(Files.readAllLines(lokasiFile));
            } else {
                daftarTugas.add("Belajar Java");
                daftarTugas.add("Mengerjakan tugas");
                daftarTugas.add("Membaca materi");

                Files.write(lokasiFile, daftarTugas);
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(jendela,
                    "Gagal memuat tugas: " + e.getMessage());
        }

        JList<String> daftarTampilan = new JList<>();
        DefaultListModel<String> modelDaftar = new DefaultListModel<>();

        JPanel panelInput = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JPanel panelAksi = new JPanel(new FlowLayout(FlowLayout.RIGHT));

        JScrollPane scrollDaftar = new JScrollPane(daftarTampilan);

        for (String tugas : daftarTugas) {
            modelDaftar.addElement(tugas);
        }

//        jendela.setSize(400,500);
//        jendela.setLocationRelativeTo(null);
        jendela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        layar.setLayout(new BorderLayout(10, 10));

        daftarTampilan.setModel(modelDaftar);
        daftarTampilan.setVisibleRowCount(8);

        panelInput.add(inputTugas);
        panelInput.add(tombol);

        panelAksi.add(tombolEdit);
        panelAksi.add(tombolHapus);
        panelAksi.add(tombolStatus);

        layar.add(panelInput, BorderLayout.NORTH);
        layar.add(scrollDaftar, BorderLayout.CENTER);
        layar.add(panelAksi, BorderLayout.SOUTH);

        jendela.add(layar);

        jendela.setSize(500,500);
        jendela.setLocationRelativeTo(null);

        tombolHapus.addActionListener(e -> {
            int indeksDipilih = daftarTampilan.getSelectedIndex();

            if (indeksDipilih != -1) {
                int konfirmasi = JOptionPane.showConfirmDialog(
                        jendela,
                        "Apakah kamu yakin ingin menghapus tugas ini?",
                        "Konfirmasi Hapus",
                        JOptionPane.YES_NO_OPTION
                );

                if (konfirmasi == JOptionPane.YES_OPTION) {
                    daftarTugas.remove(indeksDipilih);
                    modelDaftar.remove(indeksDipilih);

                    simpanTugas(daftarTugas, lokasiFile, jendela);
                }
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

                simpanTugas(daftarTugas, lokasiFile, jendela);
            }
        });

        tombol.addActionListener(e -> {
            String tugasBaru = inputTugas.getText().trim();

            if(!tugasBaru.isEmpty()){
                daftarTugas.add(tugasBaru);
                modelDaftar.addElement(tugasBaru);

                simpanTugas(daftarTugas, lokasiFile, jendela);

                inputTugas.setText("");
            }
        });

        inputTugas.addActionListener(e -> tombol.doClick());

        tombolEdit.addActionListener(e -> {
            int indeksDipilih = daftarTampilan.getSelectedIndex();

            if (indeksDipilih != -1) {
                String tugasLama = daftarTugas.get(indeksDipilih);

                boolean sudahSelesai = tugasLama.startsWith("✓ ");
                String teksAwal = tugasLama;

                if (sudahSelesai) {
                    teksAwal = tugasLama.substring(2);
                }

                String teksBaru = JOptionPane.showInputDialog(
                        jendela,
                        "Masukkan nama tugas baru:",
                        teksAwal
                );

                if (teksBaru != null) {
                    teksBaru = teksBaru.trim();

                    if (!teksBaru.isEmpty()) {
                        if (sudahSelesai) {
                            teksBaru = "✓ " + teksBaru;
                        }

                        daftarTugas.set(indeksDipilih, teksBaru);
                        modelDaftar.setElementAt(teksBaru, indeksDipilih);

                        simpanTugas(daftarTugas, lokasiFile, jendela);
                    }
                }
            } else {
                JOptionPane.showMessageDialog(
                        jendela,
                        "Pilih tugas yang ingin diedit terlebih dahulu."
                );
            }
        });

        jendela.setVisible(true);


    }
    private static void simpanTugas(ArrayList<String> daftarTugas,
                                    Path lokasiFile,
                                    JFrame jendela) {
        try {
            Files.write(lokasiFile, daftarTugas);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(jendela,
                    "Gagal menyimpan tugas: " + e.getMessage());
        }
    }
}
