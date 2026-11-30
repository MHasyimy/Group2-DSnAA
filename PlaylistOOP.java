/*
 * Tugas Kelompok Pemrograman Berorientasi Objek (OOP)
 * Nama Kelompok : [Nama Kelompok]
 * Anggota:
 * 1. DYLAN KEANE BIYANTORO - 2902871290
 * 2. WIJDAN ADITYA JATMIKO - 2902860135
 * 3. ALIKA GAZELLA PUTRI ISTIMAZ - 2902857840
 * 4. MUHAMMAD HASYIMY - 2902860646
 * 5. AULIA ASTRI PRATIWI - 2902850336
 */

import java.util.Scanner;

// Bagian Anggota 1: Class Lagu 
class Lagu {
    // Atribut private agar data lagu tidak bisa diubah dari luar class
    private String judul;
    private String artis;
    private double durasi;

    // Constructor digunakan untuk menginisialisasi objek Lagu baru saat dibuat
    public Lagu(String judul, String artis, double durasi) {
        this.judul = judul;
        this.artis = artis;
        this.durasi = durasi;
    }

    // Getter dan Setter yang berfungsi sebagai jembatan akses untuk membaca dan mengubah nilai atribut private
    public String getJudul() {
        return judul;
    }

    public void setJudul(String judul) {
        this.judul = judul;
    }

    public String getArtis() {
        return artis;
    }

    public void setArtis(String artis) {
        this.artis = artis;
    }

    public double getDurasi() {
        return durasi;
    }

    public void setDurasi(double durasi) {
        // Validasi agar durasi lagu tidak negatif atau nol
        if (durasi > 0) {
            this.durasi = durasi;
        }
    }

    // Method untuk menampilkan informasi lengkap dari satu objek lagu
    public void tampilkanInfo() {
        System.out.println("Judul : " + judul);
        System.out.println("Artis : " + artis);
        System.out.println("Durasi : " + durasi + " menit");
        System.out.println("------------------------------------");
    }
}

// Bagian Anggota 2: Parent Class User & Child Class Admin
class User {
    // Atribut private sebagai penerapan enkapsulasi
    private String nama;

    // Constructor untuk menginisialisasi data pengguna saat objek dibuat
    public User(String nama) {
        this.nama = nama;
    }

    // Getter dan Setter sebagai jembatan akses atribut private
    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    // Method tampilkanAkses() dibuat di parent, lalu akan di-OVERRIDE
    // oleh setiap child class. Inilah dasar dari polymorphism.
    public void tampilkanAkses() {
        System.out.println(nama + " adalah pengguna umum tanpa hak akses khusus.");
    }
}

// ============================================================
// Class Admin: CHILD CLASS yang mewarisi (extends) class User.
// Tugas Admin: menambahkan lagu baru ke dalam playlist (array).
// ============================================================
class Admin extends User {

    // Constructor memanggil super() untuk mewariskan proses
    // inisialisasi nama ke constructor milik class User (parent)
    public Admin(String nama) {
        super(nama);
    }

    // POLYMORPHISM: method tampilkanAkses() ditulis ulang (override)
    // dengan isi yang berbeda dari versi parent-nya
    @Override
    public void tampilkanAkses() {
        System.out.println("Admin " + getNama() + " dapat menambahkan lagu ke playlist.");
    }

    // Method untuk menambahkan lagu baru ke array playlist.
    // Lagu baru disimpan di posisi kosong pertama (durasi 0 dianggap slot kosong).
    public void tambahLagu(Lagu[] playlist, Lagu laguBaru) {
        // Looping mencari slot array yang masih kosong (null)
        for (int i = 0; i < playlist.length; i++) {
            if (playlist[i] == null) {
                playlist[i] = laguBaru; // simpan lagu pada slot kosong
                System.out.println("Lagu \"" + laguBaru.getJudul() + "\" berhasil ditambahkan oleh Admin " + getNama() + ".");
                return; // keluar setelah berhasil menambah
            }
        }
        // Jika tidak ada slot kosong, berarti playlist penuh
        System.out.println("Playlist penuh! Lagu \"" + laguBaru.getJudul() + "\" tidak dapat ditambahkan.");
    }
}

// Bagian Anggota 3: Child Class Member
// ============================================================
// Class Member: CHILD CLASS yang juga mewarisi (extends) class User.
// Tugas Member: melihat daftar lagu & mencari lagu berdasarkan judul.
// ============================================================
class Member extends User {

    // Constructor memanggil super() ke parent (User)
    public Member(String nama) {
        super(nama);
    }

    // POLYMORPHISM: override tampilkanAkses() dengan perilaku khas Member
    @Override
    public void tampilkanAkses() {
        System.out.println("Member " + getNama() + " dapat melihat dan mencari lagu dalam playlist.");
    }

    // Method untuk menampilkan seluruh lagu yang ada di dalam playlist
    public void lihatDaftarLagu(Lagu[] playlist) {
        System.out.println("=== Daftar Lagu dalam Playlist ===");
        boolean adaLagu = false; // penanda apakah playlist berisi lagu
        for (int i = 0; i < playlist.length; i++) {
            if (playlist[i] != null) {
                playlist[i].tampilkanInfo(); // pakai method dari class Lagu
                adaLagu = true;
            }
        }
        // Jika setelah looping tidak ada lagu, beri informasi ke pengguna
        if (!adaLagu) {
            System.out.println("Playlist masih kosong.");
        }
    }

    // Method untuk mencari lagu berdasarkan judul yang dimasukkan
    public void cariLagu(Lagu[] playlist, String judulDicari) {
        boolean ketemu = false; // penanda apakah lagu ditemukan
        for (int i = 0; i < playlist.length; i++) {
            // equalsIgnoreCase agar pencarian tidak sensitif huruf besar/kecil
            if (playlist[i] != null && playlist[i].getJudul().equalsIgnoreCase(judulDicari)) {
                System.out.println("Lagu ditemukan:");
                playlist[i].tampilkanInfo();
                ketemu = true;
                break; // berhenti setelah ketemu
            }
        }
        // Jika sampai akhir loop tidak ketemu, beri pesan tidak ditemukan
        if (!ketemu) {
            System.out.println("Lagu dengan judul \"" + judulDicari + "\" tidak ditemukan.");
        }
    }
}

// Bagian Anggota 4: Class Utama & Alur Menu Program
public class PlaylistOOP {
    // Fungsi utama untuk menjalankan alur interaksi Admin dan Member
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Lagu[] daftarLagu = new Lagu[100]; // Kapasitas maksimal 100 lagu
        int jumlahLagu = 0;

        // Contoh inisialisasi objek Admin dan Member (Polymorphism)
        User admin = new Admin("Admin (Admin)");
        User member = new Member("Member (Member)");

        // Tambahkan data awal (dummy data) agar playlist tidak kosong saat pertama dites
        daftarLagu[jumlahLagu++] = new Lagu("Laskar Pelangi", "Nidji", 4.15);
        daftarLagu[jumlahLagu++] = new Lagu("Hati-Hati di Jalan", "Tulus", 4.02);

        // Buat loop menu (while / do-while) untuk memilih peran:
        // 1. Masuk sebagai Admin -> panggil admin.tampilkanAkses(), tampilkan menu Admin
        // 2. Masuk sebagai Member -> panggil member.tampilkanAkses(), tampilkan menu Member
        // 3. Keluar
    }
}