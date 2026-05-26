package com.mycompany.kasirakhir;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

/*
Proyek Akhir Pemrograman 2 TA 2025 2026
    KELOMPOK 7 (GROUP 7)
NAMA :FARHAN AQIL SYAHPUTRA (25010110251)
NAMA :MUHAMMAD ADLAF HAKIM (25010110276)
NAMA :RIFKY NAOFAL (25010110250)
NAMA :ANINDIYA MAULANA DIMAS SAPUTRA (25010110269)
NAMA :DIVA AGUSTINA (25010110274)
 Kelas : E

Sistem Kasir UBG
*/

public class KasirAkhir extends JFrame {

    JTextField txtNama;

    JTextField txtHarga;

    JButton btnMakanan;

    JButton btnMinuman;

    JButton btnUpdate;

    JButton btnHapus;

    JButton btnCheckout;

    JTable tableProduk;

    DefaultTableModel model;

    public KasirAkhir() {

        this.setTitle("SYSTEM KASIR Group 7");

        this.setSize(900, 500);

        this.setDefaultCloseOperation(EXIT_ON_CLOSE);

        this.setLocationRelativeTo(null);

        this.setLayout(new FlowLayout());

        // HEADER / Bagian Atas

        JLabel title =
                new JLabel("- ");

        add(title);

        JLabel signature =
                new JLabel("SISTEM KASIR Group 7");

        add(signature);

        // INPUT / Masukan

        add(new JLabel("Nama Produk"));

        txtNama = new JTextField(15);

        add(txtNama);

        add(new JLabel("Harga"));

        txtHarga = new JTextField(10);

        add(txtHarga);

        // BUTTON / Tombol

        btnMakanan =
                new JButton("Tambah Makanan");

        add(btnMakanan);

        btnMinuman =
                new JButton("Tambah Minuman");

        add(btnMinuman);

        btnUpdate =
                new JButton("Update Data");

        add(btnUpdate);

        btnHapus =
                new JButton("Hapus Data");

        add(btnHapus);

        btnCheckout =
                new JButton("Checkout");

        add(btnCheckout);

        // TABLE / Tabel

        model = new DefaultTableModel();

        model.addColumn("Nama");

        model.addColumn("Harga");

        model.addColumn("Jenis");

        model.addColumn("Diskon");

        tableProduk =
                new JTable(model);

        JScrollPane scroll =
                new JScrollPane(tableProduk);

        scroll.setPreferredSize(
                new Dimension(800, 300));

        add(scroll);

        // EVENT BUTTON

        btnMakanan.addActionListener(
                e -> tambahMakanan());

        btnMinuman.addActionListener(
                e -> tambahMinuman());

        btnUpdate.addActionListener(
                e -> updateData());

        btnHapus.addActionListener(
                e -> hapusData());

        btnCheckout.addActionListener(
                e -> checkout());

        // EVENT KLIK TABEL

        tableProduk.getSelectionModel()
                .addListSelectionListener(e -> {

            int baris =
                    tableProduk.getSelectedRow();

            if (baris >= 0) {

                txtNama.setText(
                        model.getValueAt(
                                baris,
                                0).toString());

                txtHarga.setText(
                        model.getValueAt(
                                baris,
                                1).toString());
            }
        });
    }

    // TAMBAH MAKANAN

    private void tambahMakanan() {

        try {

            String nama =
                    txtNama.getText();

            int harga =
                    Integer.parseInt(
                            txtHarga.getText());

            MakananAkhir makanan =
                    new MakananAkhir(
                            nama,
                            harga);

            ProdukServiceAkhir
                    .daftarProduk
                    .add(makanan);

            model.addRow(new Object[]{

                makanan.getNama(),

                makanan.getHarga(),

                "Makanan",

                makanan.hitungDiskon()
            });

            JOptionPane.showMessageDialog(
                    null,
                    "Makanan berhasil ditambahkan");

            txtNama.setText("");

            txtHarga.setText("");

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    null,
                    "Harga Makanan Hanya Berupa Input Angka");
        }
    }

    // TAMBAH MINUMAN

    private void tambahMinuman() {

        try {

            String nama =
                    txtNama.getText();

            int harga =
                    Integer.parseInt(
                            txtHarga.getText());

            MinumanAkhir minuman =
                    new MinumanAkhir(
                            nama,
                            harga);

            ProdukServiceAkhir
                    .daftarProduk
                    .add(minuman);

            model.addRow(new Object[]{

                minuman.getNama(),

                minuman.getHarga(),

                "Minuman",

                minuman.hitungDiskon()
            });

            JOptionPane.showMessageDialog(
                    null,
                    "Minuman berhasil ditambahkan");

            txtNama.setText("");

            txtHarga.setText("");

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    null,
                    "Harga Makanan Hanya Berupa Input Angka");
        }
    }

    // UPDATE DATA

    private void updateData() {

        int baris =
                tableProduk.getSelectedRow();

        if (baris >= 0) {

            try {

                String nama =
                        txtNama.getText();

                int harga =
                        Integer.parseInt(
                                txtHarga.getText());

                String jenis =
                        model.getValueAt(
                                baris,
                                2).toString();

                ProdukAkhir produkBaru;

                // CEK JENIS PRODUK

                if (jenis.equals("Makanan")) {

                    produkBaru =
                            new MakananAkhir(
                                    nama,
                                    harga);

                } else {

                    produkBaru =
                            new MinumanAkhir(
                                    nama,
                                    harga);
                }

                // UPDATE ARRAYLIST

                ProdukServiceAkhir
                        .daftarProduk
                        .set(baris, produkBaru);

                // UPDATE TABEL

                model.setValueAt(
                        nama,
                        baris,
                        0);

                model.setValueAt(
                        harga,
                        baris,
                        1);

                model.setValueAt(
                        produkBaru.hitungDiskon(),
                        baris,
                        3);

                JOptionPane.showMessageDialog(
                        null,
                        "Data berhasil diupdate");

                txtNama.setText("");

                txtHarga.setText("");

            } catch (Exception e) {

                JOptionPane.showMessageDialog(
                        null,
                        "Harga Hanya Berupa Input Angka");
            }

        } else {

            JOptionPane.showMessageDialog(
                    null,
                    "Pilih data dulu!");
        }
    }

    // HAPUS DATA

    private void hapusData() {

        int baris =
                tableProduk.getSelectedRow();

        if (baris >= 0) {

            ProdukServiceAkhir
                    .daftarProduk
                    .remove(baris);

            model.removeRow(baris);

            JOptionPane.showMessageDialog(
                    null,
                    "Data berhasil dihapus");

        } else {

            JOptionPane.showMessageDialog(
                    null,
                    "Pilih data dulu!");
        }
    }

    // CHECKOUT

    private void checkout() {

        int total = 0;

        for (int i = 0;
                i < model.getRowCount();
                i++) {

            int harga =
                    Integer.parseInt(
                            model.getValueAt(i, 1)
                            .toString());

            total += harga;
        }

        JOptionPane.showMessageDialog(
                null,
                "Total Belanja : Rp " + total);
    }

    public static void main(String[] args) {

        new KasirAkhir().setVisible(true);
    }
}