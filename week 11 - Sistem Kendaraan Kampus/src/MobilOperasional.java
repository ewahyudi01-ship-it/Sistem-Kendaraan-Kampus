public class MobilOperasional extends Kendaraan{

    String fungsi;

    MobilOperasional(String nama, int kecepatan, String fungsi) {
        super(nama, kecepatan);
        this.fungsi = fungsi;
    }

    @Override
    void bergerak() {
        System.out.println(nama + " bergerak cepat dengan kecepatan " + kecepatan + " km/jam (Mobil Operasional)");
    }

    @Override
    void info() {
        System.out.println("Mobil: " + nama + ", Fungsi: " + fungsi);
    }
}
