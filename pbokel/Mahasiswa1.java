// Class Mahasiswa
// Contoh Method Overloading (tanpa konstruktor)
public class Mahasiswa1 {

    // Atribut
    String nama;
    int npm;

    // Method overloading 1: set data nama saja
    public void setData(String n) {
        nama = n;
        npm = 0;
    }

    // Method overloading 2: set data nama dan npm
    public void setData(String n, int np) {
        nama = n;
        npm = np;
    }

    // Method overloading 3: set data npm saja
    public void setData(int np) {
        nama = "Tidak diketahui";
        npm = np;
    }

    // Method untuk menampilkan data
    public void tampil() {
        System.out.println("Nama : " + nama);
        System.out.println("NPM  : " + npm);
        System.out.println("--------------------");
    }
}
