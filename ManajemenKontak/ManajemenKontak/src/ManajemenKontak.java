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

import javax.swing.JOptionPane;

import java.util.ArrayList;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.io.IOException;

import javax.swing.RowFilter;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.TableRowSorter;
import java.util.regex.Pattern;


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
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        Path lokasiFile = Paths.get("kontak.txt");

        JTable tabelKontak = new JTable(modelTabel);
        JScrollPane scrollTabel = new JScrollPane(tabelKontak);

        TableRowSorter<DefaultTableModel> pengurutTabel =
                new TableRowSorter<>(modelTabel);

        tabelKontak.setRowSorter(pengurutTabel);
        tabelKontak.setRowHeight(25);
        tabelKontak.setFillsViewportHeight(true);

        tabelKontak.getColumnModel().getColumn(0).setPreferredWidth(180);
        tabelKontak.getColumnModel().getColumn(1).setPreferredWidth(150);
        tabelKontak.getColumnModel().getColumn(2).setPreferredWidth(220);

        JLabel labelCari = new JLabel("Cari Kontak:");

        JTextField inputCari = new JTextField(20);

        JPanel panelCari = new JPanel(new FlowLayout(FlowLayout.LEFT));

        JPanel panelAtas = new JPanel(new BorderLayout(5, 5));

        muatKontak(modelTabel, lokasiFile, jendela);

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



        panelCari.add(labelCari);
        panelCari.add(inputCari);

        panelAtas.add(panelForm, BorderLayout.CENTER);
        panelAtas.add(panelCari, BorderLayout.SOUTH);

        panelUtama.add(panelAtas, BorderLayout.NORTH);
        panelUtama.add(scrollTabel, BorderLayout.CENTER);
        panelUtama.add(panelTombol, BorderLayout.SOUTH);

        jendela.add(panelUtama);

        jendela.setSize(700, 450);
        jendela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        jendela.setLocationRelativeTo(null);

        tombolTambah.addActionListener(e -> {
            String nama = inputNama.getText().trim();
            String telepon = inputTelepon.getText().trim();
            String email = inputEmail.getText().trim();

            if (nama.isEmpty() || telepon.isEmpty() || email.isEmpty()) {
                JOptionPane.showMessageDialog(
                        jendela,
                        "Semua data kontak harus diisi!"
                );

            } else if (!validasiTelepon(telepon)) {
                JOptionPane.showMessageDialog(
                        jendela,
                        "Nomor telepon harus terdiri dari 8-15 digit angka!"
                );

            } else if (!validasiEmail(email)) {
                JOptionPane.showMessageDialog(
                        jendela,
                        "Format email tidak valid!"
                );

            } else {
                modelTabel.addRow(new Object[]{nama, telepon, email});

                simpanKontak(modelTabel, lokasiFile, jendela);

                inputNama.setText("");
                inputTelepon.setText("");
                inputEmail.setText("");
            }
        });

        tombolEdit.addActionListener(e -> {
            int barisDipilih = tabelKontak.getSelectedRow();

            if (barisDipilih != -1) {
                int barisModel = tabelKontak.convertRowIndexToModel(barisDipilih);
                String namaLama = String.valueOf(
                        modelTabel.getValueAt(barisModel, 0)
                );

                String teleponLama = String.valueOf(
                        modelTabel.getValueAt(barisModel, 1)
                );

                String emailLama = String.valueOf(
                        modelTabel.getValueAt(barisModel, 2)
                );

                String namaBaru = JOptionPane.showInputDialog(
                        jendela, "Nama:", namaLama
                );

                if (namaBaru == null) return;

                String teleponBaru = JOptionPane.showInputDialog(
                        jendela, "Nomor Telepon:", teleponLama
                );

                if (teleponBaru == null) return;

                String emailBaru = JOptionPane.showInputDialog(
                        jendela, "Email:", emailLama
                );

                if (emailBaru == null) return;

                namaBaru = namaBaru.trim();
                teleponBaru = teleponBaru.trim();
                emailBaru = emailBaru.trim();


                if (namaBaru.isEmpty()
                        || teleponBaru.isEmpty()
                        || emailBaru.isEmpty()) {

                    JOptionPane.showMessageDialog(
                            jendela,
                            "Semua data harus diisi!"
                    );

                } else if (!validasiTelepon(teleponBaru)) {

                    JOptionPane.showMessageDialog(
                            jendela,
                            "Nomor telepon harus terdiri dari 8-15 digit angka!"
                    );

                } else if (!validasiEmail(emailBaru)) {

                    JOptionPane.showMessageDialog(
                            jendela,
                            "Format email tidak valid!"
                    );

                } else {

                    modelTabel.setValueAt(namaBaru, barisModel, 0);
                    modelTabel.setValueAt(teleponBaru, barisModel, 1);
                    modelTabel.setValueAt(emailBaru, barisModel, 2);

                    simpanKontak(modelTabel, lokasiFile, jendela);
                }

            } else {
                JOptionPane.showMessageDialog(
                        jendela,
                        "Pilih kontak yang ingin diedit terlebih dahulu."
                );
            }
        });

        tombolHapus.addActionListener(e -> {
            int barisDipilih = tabelKontak.getSelectedRow();

            if (barisDipilih != -1) {
                int barisModel = tabelKontak.convertRowIndexToModel(barisDipilih);
                int konfirmasi = JOptionPane.showConfirmDialog(
                        jendela,
                        "Apakah kamu yakin ingin menghapus kontak ini?",
                        "Konfirmasi Hapus",
                        JOptionPane.YES_NO_OPTION
                );

                if (konfirmasi == JOptionPane.YES_OPTION) {
                    modelTabel.removeRow(barisModel);

                    simpanKontak(modelTabel, lokasiFile, jendela);
                }

            } else {
                JOptionPane.showMessageDialog(
                        jendela,
                        "Pilih kontak yang ingin dihapus terlebih dahulu."
                );
            }
        });

        inputCari.getDocument().addDocumentListener(new DocumentListener() {

            @Override
            public void insertUpdate(DocumentEvent e) {
                aturPencarian(inputCari.getText(), pengurutTabel);
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                aturPencarian(inputCari.getText(), pengurutTabel);
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                aturPencarian(inputCari.getText(), pengurutTabel);
            }
        });

        jendela.setVisible(true);

    }
    private static void muatKontak(DefaultTableModel modelTabel,
                                   Path lokasiFile,
                                   JFrame jendela) {

        if (!Files.exists(lokasiFile)) {
            return;
        }

        try {
            for (String baris : Files.readAllLines(lokasiFile)) {

                String[] data = baris.split("\t", -1);

                if (data.length == 3) {
                    modelTabel.addRow(new Object[]{
                            data[0], data[1], data[2]
                    });
                }
            }

        } catch (IOException e) {
            JOptionPane.showMessageDialog(
                    jendela,
                    "Gagal memuat kontak: " + e.getMessage()
            );
        }
    }

    private static void simpanKontak(DefaultTableModel modelTabel,
                                     Path lokasiFile,
                                     JFrame jendela) {

        ArrayList<String> dataKontak = new ArrayList<>();

        for (int i = 0; i < modelTabel.getRowCount(); i++) {

            String nama = String.valueOf(
                    modelTabel.getValueAt(i, 0)
            );

            String telepon = String.valueOf(
                    modelTabel.getValueAt(i, 1)
            );

            String email = String.valueOf(
                    modelTabel.getValueAt(i, 2)
            );

            dataKontak.add(nama + "\t" + telepon + "\t" + email);
        }

        try {
            Files.write(lokasiFile, dataKontak);

        } catch (IOException e) {
            JOptionPane.showMessageDialog(
                    jendela,
                    "Gagal menyimpan kontak: " + e.getMessage()
            );
        }
    }

    private static void aturPencarian(
            String teksCari,
            TableRowSorter<DefaultTableModel> pengurutTabel) {

        if (teksCari.trim().isEmpty()) {

            pengurutTabel.setRowFilter(null);

        } else {

            pengurutTabel.setRowFilter(
                    RowFilter.regexFilter(
                            "(?i)" + Pattern.quote(teksCari.trim())
                    )
            );
        }
    }

    private static boolean validasiTelepon(String telepon) {
        return Pattern.matches("[0-9]{8,15}", telepon);
    }

    private static boolean validasiEmail(String email) {
        return Pattern.matches(
                "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$",
                email
        );
    }
}
