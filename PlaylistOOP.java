/*
 * Tugas Kelompok Pemrograman Berorientasi Objek (OOP)
 * Nama Kelompok : Group 2 - Computer Science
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
    public void tambahLagu(Lagu[] playlist, Lagu laguBaru) {
        if (laguBaru == null) {
            System.out.println("Data lagu tidak valid (null).");
            return;
        }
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
        if (judulDicari == null || judulDicari.trim().isEmpty()) {
            System.out.println("Judul pencarian tidak boleh kosong.");
            return;
        }
        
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

    // Membaca bilangan bulat; mengulang sampai input valid
    private static int bacaInt(Scanner input, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (input.hasNextInt()) {
                int nilai = input.nextInt();
                input.nextLine(); // bersihkan sisa newline
                return nilai;
            } else {
                System.out.println("Input harus berupa angka bulat. Silakan coba lagi.");
                input.nextLine(); // buang token tidak valid
            }
        }
    }

    // Membaca bilangan desimal; mengulang sampai input valid
    private static double bacaDouble(Scanner input, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (input.hasNextDouble()) {
                double nilai = input.nextDouble();
                input.nextLine(); // bersihkan sisa newline
                return nilai;
            } else {
                System.out.println("Input harus berupa angka (gunakan titik untuk desimal, contoh: 3.45).");
                input.nextLine(); // buang token tidak valid
            }
        }
    }

    // Membaca teks yang tidak boleh kosong; divalidasi langsung saat input
    private static String bacaTeks(Scanner input, String prompt, String namaField) {
        while (true) {
            System.out.print(prompt);
            String teks = input.nextLine().trim();
            if (!teks.isEmpty()) {
                return teks;
            }
            System.out.println(namaField + " tidak boleh kosong.");
        }
    }

    // Mengecek apakah lagu dengan judul + artis yang sama sudah ada di playlist
    private static boolean sudahAda(Lagu[] playlist, String judul, String artis) {
        for (int i = 0; i < playlist.length; i++) {
            if (playlist[i] != null
                    && playlist[i].getJudul().equalsIgnoreCase(judul)
                    && playlist[i].getArtis().equalsIgnoreCase(artis)) {
                return true;
            }
        }
        return false;
    }

    // Fungsi utama untuk menjalankan alur interaksi Admin dan Member
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // Paksa titik sebagai pemisah desimal agar input "3.45" diterima di semua locale
        input.useLocale(java.util.Locale.US);

        Lagu[] daftarLagu = new Lagu[100]; // Kapasitas maksimal 100 lagu

        // Dideklarasikan dengan tipe aslinya, sehingga tidak perlu casting
        Admin admin = new Admin("Admin Utama");
        Member member = new Member("Member Reguler");

        // Demonstrasi polymorphism: array bertipe User berisi objek Admin dan Member,
        // method yang dipanggil mengikuti tipe objek sebenarnya
        User[] semuaUser = { admin, member };
        System.out.println("=== Daftar Hak Akses Pengguna ===");
        for (User u : semuaUser) {
            u.tampilkanAkses();
        }

        // Data awal (dummy data) agar playlist tidak kosong saat pertama dites
        daftarLagu[0] = new Lagu("Laskar Pelangi", "Nidji", 4.15);
        daftarLagu[1] = new Lagu("Hati-Hati di Jalan", "Tulus", 4.02);

        try {
            boolean berjalan = true;
            while (berjalan) {
                System.out.println("\n=== MENU UTAMA PLAYLIST OOP ===");
                System.out.println("1. Masuk sebagai Admin");
                System.out.println("2. Masuk sebagai Member");
                System.out.println("3. Keluar");

                int pilihanPeran = bacaInt(input, "Pilih peran (1-3): ");

                switch (pilihanPeran) {
                    case 1:
                        admin.tampilkanAkses();
                        boolean diMenuAdmin = true;
                        while (diMenuAdmin) {
                            System.out.println("\n--- Menu Admin ---");
                            System.out.println("1. Tambah Lagu");
                            System.out.println("2. Lihat Daftar Lagu");
                            System.out.println("3. Kembali ke Menu Utama");

                            int menuAdmin = bacaInt(input, "Pilih menu (1-3): ");
                            switch (menuAdmin) {
                                case 1:
                                    // Validasi langsung setelah tiap input
                                    String judul = bacaTeks(input, "Masukkan judul lagu : ", "Judul");
                                    String artis = bacaTeks(input, "Masukkan nama artis : ", "Nama artis");

                                    double durasi = bacaDouble(input, "Masukkan durasi (menit): ");
                                    while (durasi <= 0) {
                                        System.out.println("Durasi harus lebih dari 0 menit.");
                                        durasi = bacaDouble(input, "Masukkan durasi (menit): ");
                                    }

                                    if (sudahAda(daftarLagu, judul, artis)) {
                                        System.out.println("Lagu \"" + judul + "\" oleh " + artis + " sudah ada di playlist.");
                                    } else {
                                        admin.tambahLagu(daftarLagu, new Lagu(judul, artis, durasi));
                                    }
                                    break;
                                case 2:
                                    // Class Admin tidak punya method melihat daftar, jadi memakai milik Member
                                    member.lihatDaftarLagu(daftarLagu);
                                    break;
                                case 3:
                                    diMenuAdmin = false;
                                    break;
                                default:
                                    System.out.println("Pilihan tidak valid.");
                                    break;
                            }
                        }
                        break;

                    case 2:
                        member.tampilkanAkses();
                        boolean diMenuMember = true;
                        while (diMenuMember) {
                            System.out.println("\n--- Menu Member ---");
                            System.out.println("1. Lihat Daftar Lagu");
                            System.out.println("2. Cari Lagu Berdasarkan Judul");
                            System.out.println("3. Kembali ke Menu Utama");

                            int menuMember = bacaInt(input, "Pilih menu (1-3): ");
                            switch (menuMember) {
                                case 1:
                                    member.lihatDaftarLagu(daftarLagu);
                                    break;
                                case 2:
                                    System.out.print("Masukkan judul lagu yang dicari: ");
                                    String judulCari = input.nextLine().trim();
                                    member.cariLagu(daftarLagu, judulCari);
                                    break;
                                case 3:
                                    diMenuMember = false;
                                    break;
                                default:
                                    System.out.println("Pilihan tidak valid.");
                                    break;
                            }
                        }
                        break;

                    case 3:
                        berjalan = false;
                        System.out.println("Terima kasih telah menggunakan aplikasi Playlist OOP.");
                        break;

                    default:
                        System.out.println("Pilihan tidak valid. Silakan pilih 1, 2, atau 3.");
                        break;
                }
            }
        } catch (java.util.NoSuchElementException e) {
            // Input ditutup (mis. Ctrl+D): keluar dengan rapih
            System.out.println("\nInput berakhir. Program dihentikan.");
        }

        input.close();
    }
}
