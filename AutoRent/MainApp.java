package AutoRent;

import AutoRent.Model.Kendaraan;
import AutoRent.Model.Mobil;
import AutoRent.Model.Motor;
import AutoRent.service.KasirRental;
import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        KasirRental kasir = new KasirRental();

        // Daftar 3 unit kendaraan awal di garasi
        Kendaraan[] armada = new Kendaraan[3];
        armada[0] = new Mobil("Toyota Avanza", 350000, 7);
        armada[1] = new Mobil("Honda Brio", 250000, 5);
        armada[2] = new Motor("Yamaha NMAX", 120000, "Matic");

        boolean jalan = true;

        while (jalan) {
            System.out.println("\n=== MENU " + Kendaraan.namaRental.toUpperCase() + " ===");
            System.out.println("1. Lihat Daftar Kendaraan");
            System.out.println("2. Sewa Reguler");
            System.out.println("3. Sewa Diskon Member");
            System.out.println("4. Kembalikan Kendaraan");
            System.out.println("5. Cek Total Transaksi");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");

            int menu = bacaInt(input, "");

            switch (menu) {
                case 1:
                    System.out.println("\n--- Daftar Armada ---");
                    for (int i = 0; i < armada.length; i++) {
                        System.out.print((i + 1) + ". ");
                        armada[i].tampilkanInfo();
                    }
                    break;

                case 2:
                case 3:
                    int pilih = bacaInt(input, "Pilih nomor unit (1-" + armada.length + "): ") - 1;

                    if (pilih < 0 || pilih >= armada.length) {
                        System.out.println("Nomor unit salah!");
                        continue;
                    }

                    int hari = bacaIntPositif(input, "Lama sewa (hari): ");

                    if (menu == 2) {
                        kasir.prosesSewa(armada[pilih], hari, 0);
                    } else {
                        double diskon = armada[pilih].hitungSewa(hari) * 0.10;
                        System.out.println("Diskon Member (10%): Rp" + Math.round(diskon));
                        kasir.prosesSewa(armada[pilih], hari, diskon);
                    }
                    break;

                case 4:
                    int kembali = bacaInt(input, "Nomor unit yang dikembalikan (1-" + armada.length + "): ") - 1;

                    if (kembali < 0 || kembali >= armada.length) {
                        System.out.println("Nomor unit salah!");
                        continue;
                    }
                    kasir.kembalikanUnit(armada[kembali]);
                    break;

                case 5:
                    Kendaraan.infoStatistik();
                    break;

                case 0:
                    System.out.println("Program selesai.");
                    jalan = false;
                    break;

                default:
                    System.out.println("Menu tidak ada.");
            }
        }

        input.close();
    }

    private static int bacaInt(Scanner input, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (input.hasNextInt()) {
                return input.nextInt();
            }
            if (!input.hasNext()) {
                throw new IllegalStateException("Input berakhir sebelum nilai angka diterima.");
            }
            input.next();
            System.out.println("Input harus berupa angka bulat. Coba lagi.");
        }
    }

    private static int bacaIntPositif(Scanner input, String prompt) {
        while (true) {
            int nilai = bacaInt(input, prompt);
            if (nilai > 0) {
                return nilai;
            }
            System.out.println("Nilai harus lebih dari 0. Coba lagi.");
        }
    }
}