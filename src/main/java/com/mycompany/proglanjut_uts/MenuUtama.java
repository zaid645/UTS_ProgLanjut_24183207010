package com.mycompany.proglanjut_uts;
import java.util.ArrayList;

public class MenuUtama {
    String NoMeja, Nama;
    
    
    public ArrayList<int[]> DaftarPesanan = new ArrayList<>();
    
    String [] opsi = {"food", "drink"};
    Object [][] food = {
        {"Ayam Goreng", 5000},
        {"Mie Bakso", 3000},
        {"Soto", 8000}
    };
    Object [][] drink = {
        {"Es teh", 3000},
        {"Jeruk Peras", 5000},
        {"Degan", 4000}
    };
    
    public void setNoMeja(String no) {this.NoMeja = no;}
    public void setNama(String n)    {this.Nama   = n;}
    public String getNoMeja()        {return NoMeja;}
    public String getNama()          {return Nama;}
    public String[] getOpsi()        {return opsi;}
    public ArrayList <int[]> getPesanan() {return DaftarPesanan;}
    
    
    // 1. Tambah pesanan berisi [kategori, id, jumlah]
    public void tambahPesanan(String kategori, int id, int jumlah) {
        Object[][] sumberData = kategori.equalsIgnoreCase("food") ? food : drink;
        int hargaSatuan = (int) sumberData[id][1];

        // Tentukan kode kategori (0: Food, 1: Drink)
        int kodeKategori = kategori.equalsIgnoreCase("food") ? 0 : 1;

        boolean sudahAda = false;

        for (int[] pesanan : DaftarPesanan) {
            // CEK DUA HAL: ID SAMA DAN KATEGORI SAMA
            if (pesanan[0] == id && pesanan[3] == kodeKategori) { 
                pesanan[1] += jumlah; // Tambah jumlah
                sudahAda = true;
                break;
            }
        }

        if (!sudahAda) {
            // Simpan sebagai: [id, jumlah, harga, kategori]
            DaftarPesanan.add(new int[]{id, jumlah, hargaSatuan, kodeKategori});
        }
    }
    

    // 2. Kurangi pesanan dari daftar berdasarkan nomor urut (indeks)
    public void hapusPesanan(int index) {
        if (index >= 0 && index < DaftarPesanan.size()) {
            // Ambil data sebelum dihapus untuk log (opsional)
            int[] p = DaftarPesanan.get(index);

            System.out.println("Menghapus item pada index: " + index);
            System.out.println("Detail yang dihapus - ID: " + p[0] + ", Jumlah: " + p[1]);

            // Eksekusi penghapusan
            DaftarPesanan.remove(index);
        } else {
            System.out.println("Gagal hapus: Index " + index + " tidak valid!");
        }
    }
    
    // 3. Mendapatkan daftar menu berdasarkan kategori (food/drink) lewat satu fungsi
    public Object[][] getMenu(String kategori) {
        if (kategori.equalsIgnoreCase("food")) {
            return food;
        } else if (kategori.equalsIgnoreCase("drink")) {
            return drink;
        } else {
            System.out.println("Kategori tidak valid!");
            return new Object[0][0]; // Mengembalikan array kosong jika salah input
        }
    }
}
