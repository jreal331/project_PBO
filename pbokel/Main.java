// Class Main
// Tempat menjalankan program
public class Main {

    public static void main(String[] args) {

        // Membuat objek Mahasiswa menggunakan constructor overloading
        Mahasiswa m1 = new Mahasiswa("Shavira", 2023);
        Mahasiswa m2 = new Mahasiswa("Azira", 2024);
        Mahasiswa m3 = new Mahasiswa("Novita", 2025);
        Mahasiswa m4 = new Mahasiswa("Septi", 2026);
        Mahasiswa m5 = new Mahasiswa("Hajril", 2027);
        Mahasiswa m6 = new Mahasiswa("Aryo", 2028);

        // Menampilkan data mahasiswa
        m1.tampil();
        m2.tampil();
        m3.tampil();
        m4.tampil();
        m5.tampil();
        m6.tampil();
    }
}