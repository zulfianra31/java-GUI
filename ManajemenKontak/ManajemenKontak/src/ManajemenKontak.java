import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JTable;
import javax.swing.JScrollPane;
import javax.swing.table.DefaultTableModel;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;

public class ManajemenKontak {

    public static void main(String[] args) {

        JFrame jendela = new JFrame("Manajemen Kontak");

        JPanel panelUtama = new JPanel();
        JPanel panelForm = new JPanel();
        JPanel panelTombol = new JPanel();

        JLabel labelNama = new JLabel("Nama:");
        JLabel labelTelepon = new JLabel("Nomor Telepon:");
        JLabel labelEmail = new JLabel("Email:");

        JTextField inputNama = new JTextField(20);
        JTextField inputTelepon = new JTextField(20);
        JTextField inputEmail = new JTextField(20);

        JButton tombolTambah = new JButton("Tambah");
        JButton tombolEdit = new JButton("Edit");
        JButton tombolHapus = new JButton("Hapus");

        DefaultTableModel modelTabel = new DefaultTableModel(
                new Object[]{"Nama", "Nomor Telepon", "Email"}, 0
        );

        JTable tabelKontak = new JTable(modelTabel);
        JScrollPane scrollTabel = new JScrollPane(tabelKontak);

        panelUtama.setLayout(new BorderLayout(10, 10));

        panelForm.setLayout(new GridLayout(3, 2, 5, 5));

        panelForm.add(labelNama);
        panelForm.add(inputNama);

        panelForm.add(labelTelepon);
        panelForm.add(inputTelepon);

        panelForm.add(labelEmail);
        panelForm.add(inputEmail);

        panelTombol.setLayout(new FlowLayout(FlowLayout.RIGHT));

        panelTombol.add(tombolTambah);
        panelTombol.add(tombolEdit);
        panelTombol.add(tombolHapus);

        panelUtama.add(panelForm, BorderLayout.NORTH);
        panelUtama.add(scrollTabel, BorderLayout.CENTER);
        panelUtama.add(panelTombol, BorderLayout.SOUTH);

        jendela.add(panelUtama);

        jendela.setSize(700, 450);
        jendela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        jendela.setLocationRelativeTo(null);

        
        jendela.setVisible(true);

    }
}
