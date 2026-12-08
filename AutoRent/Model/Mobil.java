package AutoRent.Model;

public class Mobil extends Kendaraan {
    private int jumlahKursi;

    // Mengirim data umum ke constructor induk dan mengisi atribut khusus mobil
    public Mobil(String merk, double hargaSewa, int jumlahKursi) {
        super(merk, hargaSewa);
        this.jumlahKursi = jumlahKursi;
    }

    // Menampilkan info kendaraan beserta kapasitas kursi mobil
    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println(" | Mobil (" + this.jumlahKursi + " Kursi)");
    }
}