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

import java.util.ArrayList;
import java.util.NoSuchElementException;
import java.util.Scanner;

// Bagian Anggota 1: Class Lagu
class Lagu {
    // Atribut private agar data lagu tidak bisa diubah dari luar class
    private String judul;
    private String artis;
    private int durasiDetik; // disimpan dalam detik agar tidak ambigu (4:15 = 255 detik)

    // Constructor memanggil setter agar validasi durasi berlaku juga saat objek dibuat
    public Lagu(String judul, String artis, int durasiDetik) {
        this.judul = judul;
        this.artis = artis;
        setDurasiDetik(durasiDetik);
    }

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

    public int getDurasiDetik() {
        return durasiDetik;
    }

    public void setDurasiDetik(int durasiDetik) {
        // Validasi: durasi tidak boleh nol atau negatif
        if (durasiDetik <= 0) {
            throw new IllegalArgumentException("Durasi harus lebih dari 0 detik.");
        }
        this.durasiDetik = durasiDetik;
    }

    // Method untuk menampilkan informasi lengkap satu lagu (durasi format menit:detik)
    public void tampilkanInfo() {
        System.out.println("Judul  : " + judul);
        System.out.println("Artis  : " + artis);
        System.out.printf("Durasi : %d:%02d menit%n", durasiDetik / 60, durasiDetik % 60);
        System.out.println("------------------------------------");
    }
}

// Class Playlist: menyimpan dan mengelola kumpulan lagu (memakai ArrayList,
// jadi tidak ada batas kapasitas dan tidak perlu mencari slot kosong)
class Playlist {
    private final ArrayList<Lagu> daftar = new ArrayList<>();

    // Menambah lagu; mengembalikan false jika judul + artis sudah ada
    public boolean tambah(Lagu lagu) {
        for (Lagu l : daftar) {
            if (l.getJudul().equalsIgnoreCase(lagu.getJudul())
                    && l.getArtis().equalsIgnoreCase(lagu.getArtis())) {
                return false;
            }
        }
        daftar.add(lagu);
        return true;
    }

    public boolean kosong() {
        return daftar.isEmpty();
    }

    // Mencari semua lagu yang judulnya mengandung kata kunci (tidak sensitif huruf besar/kecil)
    public ArrayList<Lagu> cari(String kataKunci) {
        ArrayList<Lagu> hasil = new ArrayList<>();
        String kunci = kataKunci.toLowerCase();
        for (Lagu l : daftar) {
            if (l.getJudul().toLowerCase().contains(kunci)) {
                hasil.add(l);
            }
        }
        return hasil;
    }

    public void tampilkanSemua() {
        System.out.println("=== Daftar Lagu dalam Playlist ===");
        if (daftar.isEmpty()) {
            System.out.println("Playlist masih kosong.");
            return;
        }
        for (Lagu l : daftar) {
            l.tampilkanInfo();
        }
    }
}

// Bagian Anggota 2: Parent Class User & Child Class Admin
class User {
    private String nama;

    public User(String nama) {
        this.nama = nama;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    // Di-OVERRIDE oleh child class (dasar polymorphism)
    public void tampilkanAkses() {
        System.out.println(nama + " adalah pengguna umum tanpa hak akses khusus.");
    }

    // Semua jenis user boleh melihat daftar lagu, jadi ditaruh di parent (diwariskan)
    public void lihatDaftarLagu(Playlist playlist) {
        playlist.tampilkanSemua();
    }
}

// Class Admin: CHILD CLASS dari User. Tugas: menambahkan lagu ke playlist.
class Admin extends User {

    public Admin(String nama) {
        super(nama);
    }

    @Override
    public void tampilkanAkses() {
        System.out.println("Admin " + getNama() + " dapat menambahkan lagu ke playlist.");
    }

    public void tambahLagu(Playlist playlist, Lagu laguBaru) {
        if (laguBaru == null) {
            System.out.println("Data lagu tidak valid (null).");
            return;
        }
        if (playlist.tambah(laguBaru)) {
            System.out.println("Lagu \"" + laguBaru.getJudul() + "\" berhasil ditambahkan oleh Admin " + getNama() + ".");
        } else {
            System.out.println("Lagu \"" + laguBaru.getJudul() + "\" oleh " + laguBaru.getArtis() + " sudah ada di playlist.");
        }
    }
}

// Bagian Anggota 3: Child Class Member
// Class Member: CHILD CLASS dari User. Tugas: melihat dan mencari lagu.
class Member extends User {

    public Member(String nama) {
        super(nama);
    }

    @Override
    public void tampilkanAkses() {
        System.out.println("Member " + getNama() + " dapat melihat dan mencari lagu dalam playlist.");
    }

    // Mencari lagu berdasarkan sebagian/seluruh judul
    public void cariLagu(Playlist playlist, String kataKunci) {
        if (kataKunci == null || kataKunci.trim().isEmpty()) {
            System.out.println("Judul pencarian tidak boleh kosong.");
            return;
        }
        ArrayList<Lagu> hasil = playlist.cari(kataKunci.trim());
        if (hasil.isEmpty()) {
            System.out.println("Lagu dengan judul \"" + kataKunci + "\" tidak ditemukan.");
            return;
        }
        System.out.println("Ditemukan " + hasil.size() + " lagu:");
        for (Lagu l : hasil) {
            l.tampilkanInfo();
        }
    }
}

// Bagian Anggota 4: Class Utama & Alur Menu Program
public class PlaylistOOP {

    // Membaca bilangan bulat; mengulang sampai input valid.
    // Memakai nextLine() + parseInt() sehingga sisa newline tidak jadi masalah.
    private static int bacaInt(Scanner input, String prompt) {
        while (true) {
            System.out.print(prompt);
            String teks = input.nextLine().trim();
            try {
                return Integer.parseInt(teks);
            } catch (NumberFormatException e) {
                System.out.println("Input harus berupa angka bulat. Silakan coba lagi.");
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

    // Membaca durasi sebagai menit dan detik, hasilnya dalam detik
    private static int bacaDurasiDetik(Scanner input) {
        while (true) {
            int menit = bacaInt(input, "Durasi - menit : ");
            int detik = bacaInt(input, "Durasi - detik (0-59) : ");
            if (menit < 0 || detik < 0 || detik > 59) {
                System.out.println("Menit tidak boleh negatif dan detik harus 0-59.");
                continue;
            }
            int total = menit * 60 + detik;
            if (total <= 0) {
                System.out.println("Durasi harus lebih dari 0.");
                continue;
            }
            return total;
        }
    }

    private static void menuAdmin(Scanner input, Admin admin, Playlist playlist) {
        admin.tampilkanAkses();
        boolean aktif = true;
        while (aktif) {
            System.out.println("\n--- Menu Admin ---");
            System.out.println("1. Tambah Lagu");
            System.out.println("2. Lihat Daftar Lagu");
            System.out.println("3. Kembali ke Menu Utama");

            switch (bacaInt(input, "Pilih menu (1-3): ")) {
                case 1:
                    String judul = bacaTeks(input, "Masukkan judul lagu : ", "Judul");
                    String artis = bacaTeks(input, "Masukkan nama artis : ", "Nama artis");
                    int durasi = bacaDurasiDetik(input);
                    admin.tambahLagu(playlist, new Lagu(judul, artis, durasi));
                    break;
                case 2:
                    admin.lihatDaftarLagu(playlist); // method warisan dari User
                    break;
                case 3:
                    aktif = false;
                    break;
                default:
                    System.out.println("Pilihan tidak valid.");
            }
        }
    }

    private static void menuMember(Scanner input, Member member, Playlist playlist) {
        member.tampilkanAkses();
        boolean aktif = true;
        while (aktif) {
            System.out.println("\n--- Menu Member ---");
            System.out.println("1. Lihat Daftar Lagu");
            System.out.println("2. Cari Lagu Berdasarkan Judul");
            System.out.println("3. Kembali ke Menu Utama");

            switch (bacaInt(input, "Pilih menu (1-3): ")) {
                case 1:
                    member.lihatDaftarLagu(playlist);
                    break;
                case 2:
                    System.out.print("Masukkan judul lagu yang dicari: ");
                    member.cariLagu(playlist, input.nextLine());
                    break;
                case 3:
                    aktif = false;
                    break;
                default:
                    System.out.println("Pilihan tidak valid.");
            }
        }
    }

    // Fungsi utama untuk menjalankan alur interaksi Admin dan Member
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Playlist playlist = new Playlist();

        // Dideklarasikan dengan tipe aslinya, sehingga tidak perlu casting
        Admin admin = new Admin("Admin Utama");
        Member member = new Member("Member Reguler");

        // Demonstrasi polymorphism: array bertipe User, method yang dipanggil
        // mengikuti tipe objek sebenarnya (Admin atau Member)
        User[] semuaUser = { admin, member };
        System.out.println("=== Daftar Hak Akses Pengguna ===");
        for (User u : semuaUser) {
            u.tampilkanAkses();
        }

        // Data awal (dummy data): 4:15 dan 4:02
        playlist.tambah(new Lagu("Laskar Pelangi", "Nidji", 4 * 60 + 15));
        playlist.tambah(new Lagu("Hati-Hati di Jalan", "Tulus", 4 * 60 + 2));

        try {
            boolean berjalan = true;
            while (berjalan) {
                System.out.println("\n=== MENU UTAMA PLAYLIST OOP ===");
                System.out.println("1. Masuk sebagai Admin");
                System.out.println("2. Masuk sebagai Member");
                System.out.println("3. Keluar");

                switch (bacaInt(input, "Pilih peran (1-3): ")) {
                    case 1:
                        menuAdmin(input, admin, playlist);
                        break;
                    case 2:
                        menuMember(input, member, playlist);
                        break;
                    case 3:
                        berjalan = false;
                        System.out.println("Terima kasih telah menggunakan aplikasi Playlist OOP.");
                        break;
                    default:
                        System.out.println("Pilihan tidak valid. Silakan pilih 1, 2, atau 3.");
                }
            }
        } catch (NoSuchElementException e) {
            // Input ditutup (mis. Ctrl+D): keluar dengan rapi
            System.out.println("\nInput berakhir. Program dihentikan.");
        }

        input.close();
    }
}
