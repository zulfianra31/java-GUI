import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JButton;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.event.ActionListener;
import javax.swing.JTextField;
import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.Color;
import java.text.DecimalFormat;

public class Kalkulator {
    // Penanda apakah hasil perhitungan sudah ditampilkan
    static boolean hasilDitampilkan = false;
    public static void main(String[] args){
        JFrame jendela = new JFrame();
        JPanel meja = new JPanel();

        // Membuat 5 baris dan 4 kolom
        // Memberikan jarak horizontal 5 piksel
        // Memberikan jarak vertikal 5 piksel
        GridLayout layout = new GridLayout(5, 4, 5, 5);

        jendela.setTitle("Kalkulator Java");
        JTextField layar = new JTextField();

        // Mengatur posisi teks agar rata kanan
        layar.setHorizontalAlignment(JTextField.RIGHT);

        // Mengatur jenis dan ukuran tulisan pada layar
        layar.setFont(new Font("Arial", Font.PLAIN, 30));

        // Mengatur ukuran tinggi layar kalkulator
        layar.setPreferredSize(new Dimension(400, 60));

        // Membuat format angka agar hasil desimal lebih rapi
        DecimalFormat formatAngka = new DecimalFormat("0.##########");

        JButton tombol1 = new JButton("1");
        JButton tombol2 = new JButton("2");
        JButton tombol3 = new JButton("3");
        JButton tombol4 = new JButton("4");
        JButton tombol5 = new JButton("5");
        JButton tombol6 = new JButton("6");
        JButton tombol7 = new JButton("7");
        JButton tombol8 = new JButton("8");
        JButton tombol9 = new JButton("9");
        JButton tomboltambah = new JButton("+");
        JButton tombol0 = new JButton("0");
        JButton tombolkurang = new JButton("-");
        JButton tombolkali = new JButton("x");
        JButton tombolbagi = new JButton(":");
        JButton tombolsamadengan = new JButton("=");
        JButton tombolClear = new JButton("C");
        // Membuat tombol titik untuk angka desimal
        JButton tomboldesimal = new JButton(".");
        JButton tombolnegatif = new JButton("+/-");

        // Membuat tombol untuk menghapus satu karakter terakhir
        JButton tombolbackspace = new JButton("←");

        // Membuat objek Font untuk seluruh tombol
        Font fontTombol = new Font("Arial", Font.BOLD, 20);

        // Mengatur ukuran tulisan semua tombol angka
        tombol1.setFont(fontTombol);
        tombol2.setFont(fontTombol);
        tombol3.setFont(fontTombol);
        tombol4.setFont(fontTombol);
        tombol5.setFont(fontTombol);
        tombol6.setFont(fontTombol);
        tombol7.setFont(fontTombol);
        tombol8.setFont(fontTombol);
        tombol9.setFont(fontTombol);
        tombol0.setFont(fontTombol);


        // Mengatur ukuran tulisan tombol operator
        tomboltambah.setFont(fontTombol);
        tombolkurang.setFont(fontTombol);
        tombolkali.setFont(fontTombol);
        tombolbagi.setFont(fontTombol);

        // Mengatur ukuran tulisan tombol hasil dan clear
        tombolsamadengan.setFont(fontTombol);
        tombolClear.setFont(fontTombol);

        // Mengatur ukuran tulisan tombol desimal
        tomboldesimal.setFont(fontTombol);

        tombolbackspace.setFont(fontTombol);
        tombolnegatif.setFont(fontTombol);

        // Mengatur warna tombol angka menjadi biru muda
        tombol1.setBackground(new Color(220, 235, 250));
        tombol2.setBackground(new Color(220, 235, 250));
        tombol3.setBackground(new Color(220, 235, 250));
        tombol4.setBackground(new Color(220, 235, 250));
        tombol5.setBackground(new Color(220, 235, 250));
        tombol6.setBackground(new Color(220, 235, 250));
        tombol7.setBackground(new Color(220, 235, 250));
        tombol8.setBackground(new Color(220, 235, 250));
        tombol9.setBackground(new Color(220, 235, 250));
        tombol0.setBackground(new Color(220, 235, 250));

        // Mengatur warna tombol operator menjadi biru lebih gelap
        tomboltambah.setBackground(new Color(190, 215, 240));
        tombolkurang.setBackground(new Color(190, 215, 240));
        tombolkali.setBackground(new Color(190, 215, 240));
        tombolbagi.setBackground(new Color(190, 215, 240));

        // Mengatur warna tombol hasil dan clear
        tombolsamadengan.setBackground(new Color(120, 170, 220));
        tombolClear.setBackground(new Color(230, 150, 150));

        // Mengatur warna tombol desimal
        tomboldesimal.setBackground(new Color(220, 235, 250));

        jendela.setLayout(new BorderLayout());

        jendela.add(layar,BorderLayout.NORTH);
        jendela.add(meja, BorderLayout.CENTER);
        meja.setLayout(layout);

        // Memberikan ruang kosong di tepi panel tombol
        meja.setBorder(
                javax.swing.BorderFactory.createEmptyBorder(5, 5, 5, 5)
        );

        // Baris pertama: tombol fungsi dan operator
        meja.add(tombolClear);
        meja.add(tombolbagi);
        meja.add(tombolkali);
        meja.add(tombolbackspace);

        // Baris kedua
        meja.add(tombol7);
        meja.add(tombol8);
        meja.add(tombol9);
        meja.add(tombolkurang);

        // Baris ketiga
        meja.add(tombol4);
        meja.add(tombol5);
        meja.add(tombol6);
        meja.add(tomboltambah);

        // Baris keempat
        meja.add(tombol1);
        meja.add(tombol2);
        meja.add(tombol3);
        meja.add(tombolsamadengan);

        // Baris kelima
        meja.add(tombol0);
        meja.add(tomboldesimal);
        meja.add(tombolnegatif);


        tombol1.addActionListener(e -> {

            // Memeriksa apakah hasil sebelumnya sudah ditampilkan
            if (hasilDitampilkan) {
                layar.setText("");
                hasilDitampilkan = false;
            }

            // Menambahkan angka ke layar
            layar.setText(layar.getText() + tombol1.getText());
        });

        tombol2.addActionListener(e -> {

            if (hasilDitampilkan) {
                layar.setText("");
                hasilDitampilkan = false;
            }

            layar.setText(layar.getText() + tombol2.getText());
        });

        tombol3.addActionListener(e -> {

            if (hasilDitampilkan) {
                layar.setText("");
                hasilDitampilkan = false;
            }

            layar.setText(layar.getText() + tombol3.getText());
        });

        tombol4.addActionListener(e -> {

            if (hasilDitampilkan) {
                layar.setText("");
                hasilDitampilkan = false;
            }

            layar.setText(layar.getText() + tombol4.getText());
        });

        tombol5.addActionListener(e -> {

            if (hasilDitampilkan) {
                layar.setText("");
                hasilDitampilkan = false;
            }

            layar.setText(layar.getText() + tombol5.getText());
        });

        tombol6.addActionListener(e -> {

            if (hasilDitampilkan) {
                layar.setText("");
                hasilDitampilkan = false;
            }

            layar.setText(layar.getText() + tombol6.getText());
        });

        tombol7.addActionListener(e -> {

            if (hasilDitampilkan) {
                layar.setText("");
                hasilDitampilkan = false;
            }

            layar.setText(layar.getText() + tombol7.getText());
        });

        tombol8.addActionListener(e -> {

            if (hasilDitampilkan) {
                layar.setText("");
                hasilDitampilkan = false;
            }

            layar.setText(layar.getText() + tombol8.getText());
        });

        tombol9.addActionListener(e -> {

            if (hasilDitampilkan) {
                layar.setText("");
                hasilDitampilkan = false;
            }

            layar.setText(layar.getText() + tombol9.getText());
        });

        tombol0.addActionListener(e -> {

            if (hasilDitampilkan) {
                layar.setText("");
                hasilDitampilkan = false;
            }

            layar.setText(layar.getText() + tombol0.getText());
        });

        tomboltambah.addActionListener(e -> {


            // Mengambil teks pada layar dan membuang spasi di tepinya
            String teks = layar.getText().trim();

            // Memeriksa apakah layar sudah berisi angka
            if (!teks.isEmpty()) {

                // Memeriksa apakah karakter terakhir merupakan operator
                if (!teks.endsWith("+") &&
                        !teks.endsWith("-") &&
                        !teks.endsWith("x") &&
                        !teks.endsWith(":")) {

                    // Jika aman, tambahkan operator +
                    hasilDitampilkan = false;
                    layar.setText(teks + " + ");
                }
            }
        });

        tombolkurang.addActionListener(e -> {


            // Mengambil teks pada layar dan membuang spasi di tepinya
            String teks = layar.getText().trim();

            // Memeriksa apakah layar sudah berisi angka
            if (!teks.isEmpty()) {

                // Memeriksa apakah karakter terakhir merupakan operator
                if (!teks.endsWith("-") &&
                        !teks.endsWith("+") &&
                        !teks.endsWith("x") &&
                        !teks.endsWith(":")) {

                    // Jika aman, tambahkan operator +
                    hasilDitampilkan = false;
                    layar.setText(teks + " - ");
                }
            }
        });

        tombolkali.addActionListener(e -> {

            // Mengambil teks pada layar dan membuang spasi di tepinya
            String teks = layar.getText().trim();

            // Memeriksa apakah layar sudah berisi angka
            if (!teks.isEmpty()) {

                // Memeriksa apakah karakter terakhir merupakan operator
                if (!teks.endsWith("x") &&
                        !teks.endsWith("-") &&
                        !teks.endsWith("+") &&
                        !teks.endsWith(":")) {

                    // Jika aman, tambahkan operator +
                    hasilDitampilkan = false;
                    layar.setText(teks + " x ");
                }
            }
        });

        tombolbagi.addActionListener(e -> {


            // Mengambil teks pada layar dan membuang spasi di tepinya
            String teks = layar.getText().trim();

            // Memeriksa apakah layar sudah berisi angka
            if (!teks.isEmpty()) {

                // Memeriksa apakah karakter terakhir merupakan operator
                if (!teks.endsWith(":") &&
                        !teks.endsWith("-") &&
                        !teks.endsWith("x") &&
                        !teks.endsWith("+")) {

                    // Jika aman, tambahkan operator +
                    hasilDitampilkan = false;
                    layar.setText(teks + " : ");
                }
            }
        });

        tombolClear.addActionListener(e -> {
            layar.setText("");

            hasilDitampilkan = false;
        });

        tombolsamadengan.addActionListener(e -> {

            // Mengambil ekspresi yang sedang ditampilkan
            String ekspresi = layar.getText().trim();

            // Memeriksa apakah layar kosong
            if (ekspresi.isEmpty()) {
                return;
            }

            // Memeriksa apakah ekspresi berakhir dengan operator
            if (ekspresi.endsWith("+") ||
                    ekspresi.endsWith("-") ||
                    ekspresi.endsWith("x") ||
                    ekspresi.endsWith(":")) {

                // Jika belum lengkap, jangan lakukan perhitungan
                return;
            }

            // Memeriksa apakah ekspresi mengandung tanda tambah (+)
            if (ekspresi.contains("+")) {

                // Memisahkan angka berdasarkan tanda tambah
                String[] bagian = ekspresi.split("\\+");

                // Mengubah teks angka pertama menjadi tipe data int
                double angkaPertama = Double.parseDouble(bagian[0].trim());

                // Mengubah teks angka kedua menjadi tipe data int
                double angkaKedua = Double.parseDouble(bagian[1].trim());

                // Melakukan operasi penjumlahan
                double hasil = angkaPertama + angkaKedua;

                // Mengubah hasil perhitungan menjadi teks dengan format yang rapi
                layar.setText(formatAngka.format(hasil));

                hasilDitampilkan = true;

                // Jika tidak ada tanda tambah, periksa tanda kurang (-)
            } else if (ekspresi.contains(" - ")) {

                // Mencari posisi tanda pengurangan
                int posisiKurang = ekspresi.indexOf(" - ");

                // Mengambil angka pertama
                String bagianPertama = ekspresi.substring(0, posisiKurang);

                // Mengambil angka kedua
                String bagianKedua = ekspresi.substring(posisiKurang + 3);

                // Mengubah teks menjadi angka
                double angkaPertama = Double.parseDouble(bagianPertama.trim());
                double angkaKedua = Double.parseDouble(bagianKedua.trim());

                // Melakukan operasi pengurangan
                double hasil = angkaPertama - angkaKedua;

                // Menampilkan hasil
                layar.setText(formatAngka.format(hasil));

                hasilDitampilkan = true;
            }
            else if (ekspresi.contains("x")) {

                // Memisahkan angka berdasarkan tanda x
                String[] bagian = ekspresi.split("x");

                // Mengambil angka pertama dan mengubahnya menjadi int
                double angkaPertama = Double.parseDouble(bagian[0].trim());

                // Mengambil angka kedua dan mengubahnya menjadi int
                double angkaKedua = Double.parseDouble(bagian[1].trim());

                // Mengalikan kedua angka
                double hasil = angkaPertama * angkaKedua;

                // Mengubah hasil perhitungan menjadi teks dengan format yang rapi
                layar.setText(formatAngka.format(hasil));

                hasilDitampilkan = true;

            } else if (ekspresi.contains(":")) {

                // Memisahkan angka berdasarkan tanda :
                String[] bagian = ekspresi.split(":");

                // Mengambil angka pertama dan mengubahnya menjadi int
                double angkaPertama = Double.parseDouble(bagian[0].trim());

                // Mengambil angka kedua dan mengubahnya menjadi int
                double angkaKedua = Double.parseDouble(bagian[1].trim());

                // Memeriksa apakah angka kedua adalah nol
                if (angkaKedua == 0) {

                    // Menampilkan pesan jika pembagian dengan nol dilakukan
                    layar.setText("Tidak bisa dibagi 0");

                } else {

                    // Melakukan operasi pembagian
                    double hasil = angkaPertama / angkaKedua;

                    // Mengubah hasil perhitungan menjadi teks dengan format yang rapi
                    layar.setText(formatAngka.format(hasil));

                    hasilDitampilkan = true;
                }


            }
        });


        tomboldesimal.addActionListener(e -> {

            // Mengambil teks yang sedang ditampilkan di layar
            String teks = layar.getText();

            if (hasilDitampilkan) {
                layar.setText("0.");
                hasilDitampilkan = false;
                return;
            }

            // Mencari posisi operator terakhir dalam ekspresi
            int posisiOperator = Math.max(
                    Math.max(teks.lastIndexOf("+"), teks.lastIndexOf("-")),
                    Math.max(teks.lastIndexOf("x"), teks.lastIndexOf(":"))
            );

            // Mengambil angka yang sedang dimasukkan
            // yaitu bagian setelah operator terakhir
            String angkaTerakhir = teks.substring(posisiOperator + 1);

            // Memeriksa apakah angka tersebut sudah memiliki titik
            if (!angkaTerakhir.contains(".")) {

                // Jika belum ada angka, tambahkan 0.
                if (angkaTerakhir.trim().isEmpty()) {
                    layar.setText(teks + "0.");

                    // Jika sudah ada angka, cukup tambahkan titik
                } else {
                    layar.setText(teks + ".");
                }
            }
        });


        tombolbackspace.addActionListener(e -> {

            // Mengambil teks yang sedang ditampilkan di layar
            String teks = layar.getText();



            // Memeriksa apakah layar tidak kosong
            if (!teks.isEmpty()) {

                hasilDitampilkan = false;

                // Menghapus satu karakter paling belakang
                layar.setText(teks.substring(0, teks.length() - 1));

            }
        });

        tombolnegatif.addActionListener(e -> {
            String teks = layar.getText().trim();

            if (!teks.isEmpty()) {

                // Mencari posisi operator dengan spasi
                int posisiTambah = teks.lastIndexOf(" + ");
                int posisiKurang = teks.lastIndexOf(" - ");
                int posisiKali = teks.lastIndexOf(" x ");
                int posisiBagi = teks.lastIndexOf(" : ");

                // Menentukan operator terakhir
                int posisiOperator = Math.max(
                        Math.max(posisiTambah, posisiKurang),
                        Math.max(posisiKali, posisiBagi)
                );

                // Menentukan awal angka terakhir
                int awalAngka = posisiOperator == -1
                        ? 0 : posisiOperator + 3;

                // Mengambil angka terakhir
                String angkaTerakhir = teks.substring(awalAngka).trim();

                // Mengubah tanda angka
                if (angkaTerakhir.startsWith("-")) {
                    angkaTerakhir = angkaTerakhir.substring(1);
                } else {
                    angkaTerakhir = "-" + angkaTerakhir;
                }

                // Menampilkan kembali ekspresi
                layar.setText(teks.substring(0, awalAngka) + angkaTerakhir);
            }
        });

        jendela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        jendela.setSize(400,500);

        jendela.setLocationRelativeTo(null);

        jendela.setVisible(true);

    }
}
