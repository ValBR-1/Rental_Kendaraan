package AutoRent.service;

import AutoRent.Model.Kendaraan;

public class KasirRental {

    // Memproses penyewaan unit, menghitung biaya, dan mengubah status kendaraan
    public void prosesSewa(Kendaraan unit, int hari, double diskon) {
        if (hari <= 0) {
            System.out.println("Lama sewa harus lebih dari 0 hari.");
            return;
        }

        if (!unit.isTersedia()) {
            System.out.println("Maaf, " + unit.getMerk() + " sedang disewa.");
            return;
        }

        double biayaNormal = unit.hitungSewa(hari);
        if (!Double.isFinite(diskon) || diskon < 0 || diskon > biayaNormal) {
            System.out.println("Diskon harus antara Rp0 dan Rp" + Math.round(biayaNormal) + ".");
            return;
        }
        double bayar = unit.hitungSewa(hari, diskon);

        // Mengubah status objek kendaraan asli dan menambah penghitung transaksi
        unit.setTersedia(false);
        Kendaraan.totalTransaksi++;

        System.out.println("--- Struk Sewa ---");
        System.out.println("Unit        : " + unit.getMerk());
        System.out.println("Durasi      : " + hari + " hari");
        System.out.println("Total Bayar : Rp" + Math.round(bayar));
    }

    // Mengembalikan status kendaraan agar bisa disewa kembali
    public void kembalikanUnit(Kendaraan unit) {
        if (unit.isTersedia()) {
            System.out.println("Unit " + unit.getMerk() + " sudah tersedia di garasi.");
        } else {
            unit.setTersedia(true);
            System.out.println("Unit " + unit.getMerk() + " berhasil dikembalikan.");
        }
    }
}