public abstract class Kendaraan {
    String nama;
    int kecepatan;

    // Constructor
    Kendaraan(String nama, int kecepatan) {
        this.nama = nama;
        this.kecepatan = kecepatan;
    }

    // Method abstract (wajib dioverride)
    abstract void bergerak();
    abstract void info();
}
