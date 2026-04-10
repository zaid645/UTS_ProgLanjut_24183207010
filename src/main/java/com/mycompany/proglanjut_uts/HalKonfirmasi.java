/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mycompany.proglanjut_uts;

import javax.swing.DefaultComboBoxModel;

/**
 *
 * @author linuxlite
 */
public class HalKonfirmasi extends javax.swing.JFrame {
    private MenuUtama menu;

    
    public HalKonfirmasi(MenuUtama menuKiriman) {
        initComponents();
        
        if (menuKiriman == null) {
            // Jika tidak ada kiriman (baru pertama buka), buat objek baru
            this.menu = new MenuUtama();
            System.out.println("Membuat data MenuUtama baru.");
        } else {
            // Jika ada kiriman (balik dari konfirmasi), gunakan yang sudah ada
            this.menu = menuKiriman;
            System.out.println("Menggunakan data MenuUtama yang sudah ada.");
        }
        
        // Sinkronisasi No dan Nama Pelanggan
        TextField_InptNoMeja1.setText(menu.getNoMeja());
        TextField_InptNama1.setText(menu.getNama());
        TextField_InptNama1.setFocusable(false);
        TextField_InptNoMeja1.setFocusable(false);
        
        loadTabelPesanan();
        updateTotalHarga();
    }
    
    
    private void loadTabelPesanan() {
        javax.swing.table.DefaultTableModel model = (javax.swing.table.DefaultTableModel) TabelPesanan.getModel();
        model.setRowCount(0);

        for (int[] p : menu.DaftarPesanan) {
            int id = p[0];
            int qty = p[1];
            int harga = p[2];
            int kat = p[3]; // Ambil kategori (0 atau 1)

            // Ambil nama dari array yang benar berdasarkan kategori
            String nama = (kat == 0) ? (String) menu.food[id][0] : (String) menu.drink[id][0];

            int subtotal = qty * harga;
            model.addRow(new Object[]{nama, qty, subtotal, "HAPUS"});
        }
        
        
        // Membuat teks di kolom ke-3 (Hapus) menjadi rata tengah
        javax.swing.table.DefaultTableCellRenderer centerRenderer = new javax.swing.table.DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(javax.swing.JLabel.CENTER);
        TabelPesanan.getColumnModel().getColumn(3).setCellRenderer(centerRenderer);
    }
    
    private void KembaliPesan() {                                           
        // Buka kembali HalPesanan dengan membawa data 'menu' yang sekarang
        HalPesanan halAwal = new HalPesanan(this.menu);
        halAwal.setVisible(true);

        // Tutup halaman konfirmasi
        this.dispose();
    }
    
    private void PesananBerhasil() {                                               
        // 1. Cek apakah daftar pesanan kosong
        if (menu.DaftarPesanan.isEmpty()) {
            // Pop-up Pesanan Gagal
            javax.swing.JOptionPane.showMessageDialog(this, 
                "Pesanan Gagal! Anda belum memilih menu apa pun.", 
                "Error", 
                javax.swing.JOptionPane.ERROR_MESSAGE);
        } else {
            // 2. Hitung total bayar (opsional untuk mempercantik nota)
            int totalAkhir = 0;
            for (int[] p : menu.DaftarPesanan) {
                totalAkhir += (p[1] * p[2]);
            }

            // 3. Pop-up Pesanan Berhasil
            String pesanSukses = "Pesanan Berhasil!\n" +
                                 "Atas Nama: " + menu.getNama() + "\n" +
                                 "Meja: " + menu.getNoMeja() + "\n" +
                                 "Total Bayar: Rp" + totalAkhir;

            javax.swing.JOptionPane.showMessageDialog(this, 
                pesanSukses, 
                "Sukses", 
                javax.swing.JOptionPane.INFORMATION_MESSAGE);

            // 4. Setelah berhasil, biasanya aplikasi kembali ke menu awal atau tutup
            // System.exit(0); // atau buka halaman baru 'NotaSelesai'
        }
    }
    
    private void updateTotalHarga() {
        int grandTotal = 0;

        // Hitung total dari semua item di ArrayList
        for (int[] p : menu.DaftarPesanan) {
            int qty = p[1];
            int hargaSatuan = p[2];
            grandTotal += (qty * hargaSatuan);
        }

        // Tampilkan ke JLabel (asumsi nama variabel JLabel Anda: lblTotalHarga)
        // Gunakan format ribuan agar lebih rapi
        Label_TotalPesanan.setText("Total Bayar: Rp" + String.format("%, d", grandTotal));
    }
    
    
    private void showToast(String message) {
        javax.swing.JWindow toast = new javax.swing.JWindow(this);

        // Panel utama sebagai kontainer agar bisa diberi border
        javax.swing.JPanel panel = new javax.swing.JPanel();
        panel.setLayout(new java.awt.GridBagLayout());

        // 1. Ganti warna latar (Putih atau Abu terang)
        panel.setBackground(new java.awt.Color(245, 245, 245)); 

        // 2. Tambah Border (Warna abu-abu gelap, tebal 1 pixel)
        panel.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(150, 150, 150), 1));

        // 3. Membuat label teks dengan warna hitam (color: black)
        javax.swing.JLabel label = new javax.swing.JLabel("<html><div style='text-align: center; color: black; font-family: sans-serif; padding: 10px;'>" 
                                    + message.replace("\n", "<br>") + "</div></html>");

        panel.add(label);
        toast.add(panel);

        // Atur ukuran dan posisi
        toast.pack();
        toast.setLocationRelativeTo(this);

        // Sedikit trik agar muncul agak ke bawah dari tengah (biar tidak menutupi menu)
        int yOffset = 100; 
        toast.setLocation(toast.getX(), toast.getY() + yOffset);

        toast.setVisible(true);

        // Timer 2 detik
        new javax.swing.Timer(2000, e -> toast.dispose()).start();
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        TextField_InptNama = new javax.swing.JTextField();
        TextField_InptNoMeja = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        TextField_InptNama1 = new javax.swing.JTextField();
        TextField_InptNoMeja1 = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        TabelPesanan = new javax.swing.JTable();
        Label_TotalPesanan = new javax.swing.JLabel();
        Button_Kembali = new javax.swing.JButton();
        Button_PesanFinal = new javax.swing.JButton();

        TextField_InptNoMeja.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                TextField_InptNoMejaKeyTyped(evt);
            }
        });

        jLabel4.setText(":");

        jLabel5.setText(":");

        jLabel3.setText("Nama");

        jLabel2.setText("No Meja");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Roboto", 1, 36)); // NOI18N
        jLabel1.setText("Halaman Konfirmasi");

        TextField_InptNama1.setEditable(false);

        TextField_InptNoMeja1.setEditable(false);
        TextField_InptNoMeja1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                TextField_InptNoMeja1KeyTyped(evt);
            }
        });

        jLabel6.setText(":");

        jLabel7.setText(":");

        jLabel8.setText("Nama");

        jLabel9.setText("No Meja");

        TabelPesanan.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Menu", "Jumlah", "Harga", "Aksi"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.Integer.class, java.lang.Integer.class, java.lang.Object.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        TabelPesanan.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                TabelPesananMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(TabelPesanan);

        Label_TotalPesanan.setFont(new java.awt.Font("Roboto", 1, 16)); // NOI18N
        Label_TotalPesanan.setText("Total Pesanan: Rp.");

        Button_Kembali.setText("Kembali");
        Button_Kembali.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Button_KembaliActionPerformed(evt);
            }
        });

        Button_PesanFinal.setText("Pesan");
        Button_PesanFinal.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Button_PesanFinalActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(jLabel8, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel9, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 62, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 13, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(TextField_InptNoMeja1, javax.swing.GroupLayout.DEFAULT_SIZE, 295, Short.MAX_VALUE))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 13, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(TextField_InptNama1))))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1)
                            .addComponent(Label_TotalPesanan))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
            .addComponent(Button_Kembali, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(Button_PesanFinal, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel9)
                    .addComponent(jLabel6)
                    .addComponent(TextField_InptNoMeja1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(jLabel8)
                    .addComponent(TextField_InptNama1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 275, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(Label_TotalPesanan)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(Button_PesanFinal, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(Button_Kembali, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void TextField_InptNoMejaKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TextField_InptNoMejaKeyTyped
        // TODO add your handling code here:
        char c = evt.getKeyChar();

        // Jika karakter bukan angka (0-9) dan bukan tombol backspace
        if (!Character.isDigit(c)) {
            evt.consume(); // Abaikan input tersebut
        }
    }//GEN-LAST:event_TextField_InptNoMejaKeyTyped

    private void TextField_InptNoMeja1KeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TextField_InptNoMeja1KeyTyped
        // TODO add your handling code here:
        char c = evt.getKeyChar();

        // Jika karakter bukan angka (0-9) dan bukan tombol backspace
        if (!Character.isDigit(c)) {
            evt.consume(); // Abaikan input tersebut
        }
    }//GEN-LAST:event_TextField_InptNoMeja1KeyTyped
    private void TabelPesananMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TabelPesananMouseClicked
        // TODO add your handling code here:
        int kolom = TabelPesanan.getSelectedColumn();
        int baris = TabelPesanan.getSelectedRow();

        // Cek apakah yang diklik adalah kolom nomor 3 (kolom "Aksi/Hapus")
        if (kolom == 3 && baris != -1) {
            int confirm = javax.swing.JOptionPane.showConfirmDialog(this, 
                    "Hapus pesanan ini?", "Konfirmasi", 
                    javax.swing.JOptionPane.YES_NO_OPTION);

            if (confirm == javax.swing.JOptionPane.YES_OPTION) {
                // 1. Hapus dari data di MenuUtama
                menu.hapusPesanan(baris);

                // 2. Refresh tampilan tabel
                loadTabelPesanan();
                updateTotalHarga();

                // 3. Tampilkan toast (opsional)
                showToast("Pesanan dihapus");
            }
        }
    }//GEN-LAST:event_TabelPesananMouseClicked

    private void Button_KembaliActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Button_KembaliActionPerformed
        // TODO add your handling code here:
        KembaliPesan();
    }//GEN-LAST:event_Button_KembaliActionPerformed

    private void Button_PesanFinalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Button_PesanFinalActionPerformed
        // TODO add your handling code here:
        PesananBerhasil();
    }//GEN-LAST:event_Button_PesanFinalActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(HalKonfirmasi.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(HalKonfirmasi.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(HalKonfirmasi.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(HalKonfirmasi.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new HalKonfirmasi(null).setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Button_Kembali;
    private javax.swing.JButton Button_PesanFinal;
    private javax.swing.JLabel Label_TotalPesanan;
    private javax.swing.JTable TabelPesanan;
    private javax.swing.JTextField TextField_InptNama;
    private javax.swing.JTextField TextField_InptNama1;
    private javax.swing.JTextField TextField_InptNoMeja;
    private javax.swing.JTextField TextField_InptNoMeja1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JScrollPane jScrollPane1;
    // End of variables declaration//GEN-END:variables
}
