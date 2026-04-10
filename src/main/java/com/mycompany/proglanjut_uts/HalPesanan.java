/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */

package com.mycompany.proglanjut_uts;
import javax.swing.DefaultComboBoxModel;
import javax.swing.DefaultListModel;

/**
 *
 * @author linuxlite
 */
public class HalPesanan extends javax.swing.JFrame {
    private MenuUtama menu;
    
    

    /** Creates new form HalPesanan */
    public HalPesanan(MenuUtama menuKiriman) {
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
        
        // --- SINKRONISASI GUI ---
    
        // 1. Isi ComboBox dengan opsi dari MenuUtama
        DefaultComboBoxModel comboModel = new DefaultComboBoxModel(menu.getOpsi());
        ComboBox_Pesanan.setModel(comboModel);
        ComboBox_Pesanan.setSelectedIndex(0); // Default ke opsi pertama (food)

        // 2. Isi JList untuk pertama kali
        updateListMenu(menu.getOpsi()[0]);
        
        // 3. No dan Nama Pelanggan
        TextField_InptNoMeja.setText(menu.getNoMeja());
        TextField_InptNama.setText(menu.getNama());
    }
    
    private void updateListMenu(String kategori) {
        DefaultListModel listModel = new DefaultListModel();
        Object[][] dataMenu = menu.getMenu(kategori);

        for (Object[] item : dataMenu) {
            // item[0] adalah nama makanan/minuman
            listModel.addElement(item[0].toString());
        }
        List_Menu.setModel(listModel);
    }
    
    private void TambahPesanan() {                                         
        try {
            // 0 Nama dan no Pelanggan
            String namaPelanggan = TextField_InptNama.getText().trim();
            String nomorMeja = TextField_InptNoMeja.getText().trim();

            // 1. Ambil kategori dari ComboBox
            String kategori = ComboBox_Pesanan.getSelectedItem().toString();

            // 2. Ambil ID (indeks) dari JList
            int id = List_Menu.getSelectedIndex();

            // Validasi jika belum ada menu yang dipilih di list
            if (id == -1) {
                javax.swing.JOptionPane.showMessageDialog(this, "Silakan pilih menu terlebih dahulu!");
                return;
            }

            // 3. Ambil jumlah dari TextField dan ubah ke Integer
            String teksJumlah = TextField_InptJumlahPesanan.getText();
            if (teksJumlah.isEmpty()) {
                javax.swing.JOptionPane.showMessageDialog(this, "Jumlah pesanan tidak boleh kosong!");
                return;
            } else if (namaPelanggan.isEmpty() || nomorMeja.isEmpty()) {
                javax.swing.JOptionPane.showMessageDialog(this, 
                    "Nama dan Nomor Meja harus diisi!", 
                    "Peringatan", 
                    javax.swing.JOptionPane.WARNING_MESSAGE);
                return; // Hentikan fungsi jika ada yang kosong
            }

            int jumlah = Integer.parseInt(teksJumlah);

            // 4. Panggil fungsi dari class MenuUtama
            // Karena di MenuUtama namanya adalah 'tambahPesanan'
            menu.tambahPesanan(kategori, id, jumlah);

            // Opsional: Beri feedback ke user
            showToast("Pesanan ditambahkan\nHapus di halaman konfirmasi");

            // Reset field jumlah ke 1 setelah memesan
            TextField_InptJumlahPesanan.setText("1");
            TextField_InptNoMeja.setEditable(false);
            TextField_InptNama.setEditable(false);
            TextField_InptNama.setFocusable(false);
            TextField_InptNoMeja.setFocusable(false);

        } catch (NumberFormatException e) {
            // Menangani jika input di textfield bukan angka valid
            javax.swing.JOptionPane.showMessageDialog(this, "Input jumlah harus berupa angka!");
        }
    }
    
    private void KonfirmasiPesanan() {                                              
        // 1. Ambil teks dari TextField Nama dan No Meja
        String namaPelanggan = TextField_InptNama.getText().trim();
        String nomorMeja = TextField_InptNoMeja.getText().trim();

        // 2. Validasi: Pastikan keduanya tidak kosong
        if (namaPelanggan.isEmpty() || nomorMeja.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this, 
                "Nama dan Nomor Meja harus diisi!", 
                "Peringatan", 
                javax.swing.JOptionPane.WARNING_MESSAGE);
            return; // Hentikan fungsi jika ada yang kosong
        } else if (menu.getPesanan().isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this, 
                "Pesanan masih kosong!", 
                "Peringatan", 
                javax.swing.JOptionPane.WARNING_MESSAGE);
            return; // Hentikan fungsi jika ada yang kosong
        }

        // 3. Simpan data ke objek MenuUtama
        menu.setNama(namaPelanggan);
        menu.setNoMeja(nomorMeja);

        // 4. Pindah ke halaman selanjutnya (misal: HalKonfirmasi)
        // Kirim referensi 'menu' yang sedang dipakai agar data tidak hilang
        HalKonfirmasi halBaru = new HalKonfirmasi(this.menu);
        halBaru.setVisible(true);

        // 5. Tutup jendela saat ini
        this.dispose();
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
    
    
    
    

    /** This method is called from within the constructor to
     * initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is
     * always regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        TextField_InptNama1 = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        TextField_InptNoMeja = new javax.swing.JTextField();
        TextField_InptNama = new javax.swing.JTextField();
        ComboBox_Pesanan = new javax.swing.JComboBox<>();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        List_Menu = new javax.swing.JList<>();
        jLabel8 = new javax.swing.JLabel();
        TextField_InptJumlahPesanan = new javax.swing.JTextField();
        Button_Pesan = new javax.swing.JButton();
        Button_Pesan1 = new javax.swing.JButton();

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(jTable1);

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Roboto", 1, 36)); // NOI18N
        jLabel1.setText("Halaman Pemesanan");

        jLabel2.setText("No Meja");

        jLabel3.setText("Nama");

        jLabel4.setText(":");

        jLabel5.setText(":");

        TextField_InptNoMeja.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                TextField_InptNoMejaKeyTyped(evt);
            }
        });

        ComboBox_Pesanan.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        ComboBox_Pesanan.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                ComboBox_PesananItemStateChanged(evt);
            }
        });

        jLabel6.setText("Menu");

        jLabel7.setText("Pesanan");

        List_Menu.setModel(new javax.swing.AbstractListModel<String>() {
            String[] strings = { "Item 1", "Item 2", "Item 3", "Item 4", "Item 5" };
            public int getSize() { return strings.length; }
            public String getElementAt(int i) { return strings[i]; }
        });
        jScrollPane2.setViewportView(List_Menu);

        jLabel8.setText("Jumlah Pesanan");

        TextField_InptJumlahPesanan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                TextField_InptJumlahPesananKeyTyped(evt);
            }
        });

        Button_Pesan.setText("Pesan");
        Button_Pesan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Button_PesanActionPerformed(evt);
            }
        });

        Button_Pesan1.setText("Konfirmasi Pesanan");
        Button_Pesan1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Button_Pesan1ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(Button_Pesan1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(jLabel3, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel2, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 62, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 13, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(TextField_InptNoMeja))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 13, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(TextField_InptNama))))
                    .addComponent(ComboBox_Pesanan, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jScrollPane2)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel8)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(TextField_InptJumlahPesanan))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1)
                            .addComponent(jLabel6))
                        .addGap(0, 150, Short.MAX_VALUE))
                    .addComponent(Button_Pesan, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(jLabel4)
                    .addComponent(TextField_InptNoMeja, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(jLabel3)
                    .addComponent(TextField_InptNama, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jLabel7)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(ComboBox_Pesanan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel6)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 121, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel8)
                    .addComponent(TextField_InptJumlahPesanan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(Button_Pesan, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(Button_Pesan1, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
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

    private void TextField_InptJumlahPesananKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TextField_InptJumlahPesananKeyTyped
        // TODO add your handling code here:
        char c = evt.getKeyChar();
        String teksSekarang = TextField_InptJumlahPesanan.getText();

        // 1. Hanya izinkan angka
        if (!Character.isDigit(c)) {
            evt.consume();
            return;
        }

        // 2. Cegah angka 0 jika di depan (agar tidak ada input "0" atau "05")
        if (teksSekarang.isEmpty() && c == '0') {
            evt.consume();
        }
    }//GEN-LAST:event_TextField_InptJumlahPesananKeyTyped

    private void ComboBox_PesananItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_ComboBox_PesananItemStateChanged
        // TODO add your handling code here:
        String kategoriTerpilih = ComboBox_Pesanan.getSelectedItem().toString();
        updateListMenu(kategoriTerpilih);
    }//GEN-LAST:event_ComboBox_PesananItemStateChanged

    private void Button_PesanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Button_PesanActionPerformed
        // TODO add your handling code here:
        TambahPesanan();
    }//GEN-LAST:event_Button_PesanActionPerformed

    private void Button_Pesan1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Button_Pesan1ActionPerformed
        // TODO add your handling code here:
        KonfirmasiPesanan();
    }//GEN-LAST:event_Button_Pesan1ActionPerformed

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
            java.util.logging.Logger.getLogger(HalPesanan.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(HalPesanan.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(HalPesanan.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(HalPesanan.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new HalPesanan(null).setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Button_Pesan;
    private javax.swing.JButton Button_Pesan1;
    private javax.swing.JComboBox<String> ComboBox_Pesanan;
    private javax.swing.JList<String> List_Menu;
    private javax.swing.JTextField TextField_InptJumlahPesanan;
    private javax.swing.JTextField TextField_InptNama;
    private javax.swing.JTextField TextField_InptNama1;
    private javax.swing.JTextField TextField_InptNoMeja;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTable1;
    // End of variables declaration//GEN-END:variables

}
