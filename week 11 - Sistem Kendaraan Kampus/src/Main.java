

public class Main {
    public static void main(String[] args) {

        // Membuat objek
        Kendaraan k1 = new BusKampus("Bus Kampus A", 40, 30);
        Kendaraan k2 = new MobilOperasional("Mobil Kampus", 60, "Antar Staf");
        Kendaraan k3 = new SepedaListrik("Sepeda Listrik A", 25, 80);

        // Anonymous Class
        Kendaraan k4 = new Kendaraan("Skuter Kampus", 30) {
            @Override
            void bergerak() {
                System.out.println(nama + " bergerak lincah (Anonymous Class)");
            }

            @Override
            void info() {
                System.out.println("Kendaraan sementara: " + nama);
            }
        };

        // Polymorphism (array)
        Kendaraan[] daftar = {k1, k2, k3, k4};

        // Loop
        for (Kendaraan k : daftar) {
            k.info();
            k.bergerak();
            System.out.println();
        }
    }
}