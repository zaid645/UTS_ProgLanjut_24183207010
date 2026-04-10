# Laporan Proyek Pemesanan Makanan - Java Swing

Proyek ini merupakan implementasi aplikasi manajemen pemesanan makanan berbasis Desktop menggunakan Java Swing. Aplikasi ini dikembangkan sebagai bagian dari pemenuhan tugas Midterm (UTS) mata kuliah Pemrograman Lanjut.

## Identitas Pengembang
* **Nama:** Zaid Asyrof
* **NPM:** 24183207010

## Deskripsi Proyek
Aplikasi ini dirancang untuk mempermudah proses pencatatan transaksi pesanan pelanggan. Sistem mampu mengelola input identitas pelanggan, pemilihan menu berdasarkan kategori, serta menyediakan fitur konfirmasi pesanan sebelum transaksi diproses secara final.

## Fitur Teknis
1.  **Validasi Input Identitas:** Memastikan nama pelanggan dan nomor meja terisi sebelum memulai pemesanan.
2.  **Manajemen Koleksi Data:** Menggunakan `ArrayList<int[]>` untuk menyimpan data pesanan secara efisien dengan manajemen kategori (Makanan dan Minuman).
3.  **Logika Penggabungan Otomatis:** Sistem mendeteksi jika item yang sama dipilih berulang kali dan secara otomatis memperbarui jumlah (quantity) pada entri yang sudah ada.
4.  **Halaman Konfirmasi Dinamis:** Ringkasan pesanan ditampilkan menggunakan `JTable` yang memungkinkan penghapusan item secara spesifik.
5.  **Perhitungan Real-time:** Total biaya diperbarui secara otomatis setiap kali terjadi perubahan pada daftar pesanan.

## Dokumentasi Antarmuka
### 1. Halaman Pemesanan
Halaman awal untuk menginput identitas pelanggan dan memilih daftar menu makanan atau minuman.
![Halaman Pemesanan](HalPesan.jpg)

### 2. Halaman Konfirmasi (Nota)
Halaman untuk meninjau kembali daftar pesanan, menghapus item jika diperlukan, dan melihat total biaya akhir.
![Halaman Konfirmasi](HalConfirm.jpg)
