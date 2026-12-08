package AutoRent.Model;

public class Kendaraan {
    // Data bersama milik class untuk identitas rental dan penghitung transaksi
    public static String namaRental = "AutoRent";
    public static int totalTransaksi = 0;

    static {
        System.out.println("=== Selamat Datang di Aplikasi AutoRent ===");
    }

    // Atribut umum kendaraan yang bisa diwariskan ke class turunan
    protected String merk;
    protected double hargaSewa;

    // Status ketersediaan unit
    private boolean tersedia;

    // Constructor default dengan nilai awal standar
    public Kendaraan() {
        this("Unit Standar", 100000);
    }

    // Constructor berparameter untuk mengisi data awal objek
    public Kendaraan(String merk, double hargaSewa) {
        this.merk = merk;
        this.hargaSewa = hargaSewa;
        this.tersedia = true;
    }

    public boolean isTersedia() {
        return this.tersedia;
    }

    public void setTersedia(boolean tersedia) {
        this.tersedia = tersedia;
    }

    public String getMerk() {
        return this.merk;
    }

    // Menghitung biaya sewa normal berdasarkan jumlah hari
    public double hitungSewa(int hari) {
        double total = this.hargaSewa * hari;
        return total;
    }

    // Menghitung biaya sewa dengan tambahan potongan diskon
    public double hitungSewa(int hari, double diskon) {
        double total = (this.hargaSewa * hari) - diskon;
        return total;
    }

    // Menampilkan informasi dasar kendaraan
    public void tampilkanInfo() {
        String status = this.tersedia ? "Tersedia" : "Disewa";
        System.out.print(this.merk + " | Rp" + (int) this.hargaSewa + "/hari | Status: " + status);
    }

    // Menampilkan total transaksi yang sudah terjadi
    public static void infoStatistik() {
        System.out.println("Total transaksi berhasil: " + totalTransaksi);
    }
}