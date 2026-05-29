package PraktikumPemlan.UAP;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

public class GoDriveRentalSystem {

    private ArrayList<Kendaraan> daftarKendaraan;

    public GoDriveRentalSystem() {
        daftarKendaraan = new ArrayList<>();
    }

    public void tambahKendaraan(Kendaraan kendaraan) {

        daftarKendaraan.add(kendaraan);

        System.out.println("\nKendaraan berhasil ditambahkan!");
    }

    public void tampilkanDaftarKendaraan() {

        Collections.sort(daftarKendaraan, Comparator.comparing(Kendaraan::getKodeKendaraan)
        );

        System.out.println("\n===== DAFTAR ARMADA =====");

        for (Kendaraan k : daftarKendaraan) {
            k.tampilInfo();
        }

        System.out.println();
    }

    public void sewaKendaraan(String kode,int lamaSewa) {

        try {

            for (Kendaraan k : daftarKendaraan) {

                if (k.getKodeKendaraan()
                        .equalsIgnoreCase(kode)) {

                    if (!k.isTersedia()) {

                        throw new KendaraanTidakTersediaException("Kendaraan dengan kode " + kode + " sedang tidak tersedia.");
                    }

                    double total =k.hitungBiayaDasar(lamaSewa);

                    k.setTersedia(false);

                    System.out.println("\n=== TRANSAKSI SEWA GODRIVE ===");

                    System.out.println("\nKendaraan Berhasil Disewa!");

                    System.out.println("\nUnit        : " + k.getNamaKendaraan() + " (" + k.getKodeKendaraan() + ")");

                    System.out.println("Lama Sewa   : " + lamaSewa + " hari");

                    System.out.println("\nTOTAL BIAYA AKHIR : Rp " + String.format("%,.0f", total));

                    return;
                }
            }

            System.out.println("Kode kendaraan tidak ditemukan!");
        }

        catch (KendaraanTidakTersediaException e) {

    System.out.println(
            "\nKendaraanTidakTersediaException: "
            + e.getMessage());
        }
    }

    public void kembalikanKendaraan(String kode) {

        for (Kendaraan k : daftarKendaraan) {

            if (k.getKodeKendaraan()
                    .equalsIgnoreCase(kode)) {

                k.setTersedia(true);

                System.out.println("\n===== PENGEMBALIAN KENDARAAN =====");

                System.out.println( "\nKendaraan berhasil dikembalikan.");

                return;
            }
        }

        System.out.println( "Kode kendaraan tidak ditemukan!");
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        GoDriveRentalSystem sistem = new GoDriveRentalSystem();

        int pilih;

        do {

            System.out.println("\n===== GO DRIVE RENTAL SYSTEM =====");

            System.out.println("1. Tambah Kendaraan");
            System.out.println("2. Tampilkan Daftar Armada");
            System.out.println("3. Sewa Kendaraan");
            System.out.println("4. Kembalikan Kendaraan");
            System.out.println("5. Keluar");

            System.out.print("Pilih Menu : ");

            pilih = input.nextInt();
            input.nextLine();

            switch (pilih) {

                case 1:

                    System.out.print("\nJenis Kendaraan (Mobil/Motor) : ");

                    String jenis = input.nextLine();

                    System.out.print("Kode Kendaraan : ");

                    String kode =input.nextLine();

                    System.out.print("Nama Kendaraan : ");

                    String nama = input.nextLine();

                    System.out.print("Harga Sewa : ");

                    double harga = input.nextDouble();

                    input.nextLine();

                    if (jenis.equalsIgnoreCase("Mobil")) {

                        System.out.print("Jumlah Kursi : ");

                        int kursi = input.nextInt();

                        input.nextLine();

                        sistem.tambahKendaraan(new Mobil(kode, nama, harga, kursi));
                    }

                    else if (jenis.equalsIgnoreCase("Motor")) {

                        System.out.print( "Jenis Transmisi : ");

                        String transmisi =input.nextLine();

                        sistem.tambahKendaraan(new Motor(kode, nama, harga, transmisi));
                    }

                    else {

                        System.out.println("Jenis kendaraan tidak valid!");
                    }

                    break;

                case 2:

                    sistem.tampilkanDaftarKendaraan();
                    break;

                case 3:

                    System.out.print("Kode Kendaraan : ");

                    String kodeSewa =input.nextLine();

                    System.out.print("Lama Sewa : ");

                    int lama =input.nextInt();

                    input.nextLine();

                    sistem.sewaKendaraan(kodeSewa, lama);

                    break;

                case 4:

                    System.out.print("Kode Kendaraan : ");

                    String kodeKembali = input.nextLine();

                    sistem.kembalikanKendaraan(kodeKembali);

                    break;

                case 5:

                    System.out.println("\nProgram selesai.");
                    break;

                default: System.out.println("\nMenu tidak valid!");
            }

        } while (pilih != 5);

        input.close();
    }
}