package AutoRent.Model;

public class Motor extends Kendaraan {
    private String transmisi;

    // Mengirim data umum ke constructor induk dan mengisi atribut khusus motor
    public Motor(String merk, double hargaSewa, String transmisi) {
        super(merk, hargaSewa);
        this.transmisi = transmisi;
    }

    // Menampilkan info kendaraan beserta jenis transmisi motor
    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println(" | Motor (" + this.transmisi + ")");
    }
}