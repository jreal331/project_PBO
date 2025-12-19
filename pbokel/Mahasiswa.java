// Class Mahasiswa
// Contoh penerapan Constructor Overloading
public class Mahasiswa {

    // Atribut
    String nama;
    int npm;

    // Konstruktor 1
    // Dipanggil jika tidak ada parameter
    public Mahasiswa() {
        nama = "Tidak diketahui";
        npm = 0;
    }

    // Konstruktor 2
    // Dipanggil jika hanya nama yang diisi
    public Mahasiswa(String n) {
        nama = n;
        npm = 0;
    }

    // Konstruktor 3
    // Dipanggil jika nama dan NPM diisi
    public Mahasiswa(String n, int np) {
        nama = n;
        npm = np;
    }

    // Method untuk menampilkan data
    public void tampil() {
        System.out.println("Nama : " + nama);
        System.out.println("NPM  : " + npm);
        System.out.println("--------------------");
    }
}