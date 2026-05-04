public class BusKampus extends Kendaraan{

    int kapasitas;

    BusKampus(String nama, int kecepatan, int kapasitas) {
        super(nama, kecepatan);
        this.kapasitas = kapasitas;
    }

    @Override
    void bergerak() {
        System.out.println(nama + " berjalan dengan kecepatan " + kecepatan + " km/jam (Bus Kampus)");
    }

    @Override
    void info() {
        System.out.println("Bus: " + nama + ", Kapasitas: " + kapasitas);
    }
}
