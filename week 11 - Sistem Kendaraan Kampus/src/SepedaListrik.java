public class SepedaListrik extends Kendaraan{

    int baterai;

    SepedaListrik(String nama, int kecepatan, int baterai) {
        super(nama, kecepatan);
        this.baterai = baterai;
    }

    @Override
    void bergerak() {
        System.out.println(nama + " melaju dengan kecepatan " + kecepatan + " km/jam (Sepeda Listrik)");
    }

    @Override
    void info() {
        System.out.println("Sepeda: " + nama + ", Baterai: " + baterai + "%");
    }
}
