import java.util.Scanner;

public class RentalKendaraan {

    static String[] nama = {
        "Toyota Avanza",
        "Honda Brio",
        "Honda Beat",
        "Yamaha R15",
        "Kawasaki Ninja"
    };
    static String[] jenis = {"Mobil","Mobil","Motor","Motor","Motor" };
    static String[] info = {"7 kursi", "5 kursi","Matic","Sport","Sport"};
    static int[]harga = {350000, 300000, 80000,150000,200000};
    static int[]unit = {3,0,5,2,2};
    static String[] kondisi = {"Baik","Baik","Baik","Rusak","Baik"};

    static int transaksiBerhasil=0;
    static int transaksigagal=0;
    static long totalpendapatan=0;

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("nama petugas: ");
        String petugas = in.nextLine();

        for (int pilihan = -1; pilihan !=0;) {
            System.out.println();
            System.out.printf("=== RENTAL KENDARAAN (Petugus: %s) ===%n", petugas);
            System.out.println("1. Daftar kendaraan");
            System.out.println("2. Sewa Kendaraan");
            System.out.println("3. Rekap transaksi");
            System.out.println("0. Keluar");
            System.out.print("pilih: ");
            pilihan = in.nextInt();
            in.nextLine();

            switch (pilihan) {
                case 1:
                    tampilkanDaftar();
                    break;
                case 2:
                    prosesSewa(in);
                    break;
                case 3:
                    tampilkanRekap();
                    break;
                case 0:
                    System.out.println("Selesai.");
                    break;
                default:
                    System.out.println("menu tidak dikenal.");
            }
        }
        in.close();
    }
    static void tampilkanDaftar() {
        System.out.printf("No\tNama\t\tJenis\tInfo\tHarga/hari\tUnit\tKondisi%n");
        for (int i=0; i< nama.length; i++){
            System.out.printf("%d\t%s\t%s\t%s\tRp %d\t%d\t%s%n",
                i + 1, nama[i], jenis[i], info[i], harga[i], unit[i], kondisi[i]);
        }
    }
    static void prosesSewa(Scanner in) {
        System.out.print("Nama pelanggan   : ");
        String pelanggan = in.nextLine();
        System.out.print("Nomor kendaraan  : ");
        int nomor = in.nextInt();
        System.out.print("Lama sewa (hari) : ");
        int hari =in.nextInt();
        in.nextLine();

        if (nomor < 1 || nomor > nama.length){
            transaksigagal++;
            System.out.printf("pelanggan : %s%n", pelanggan);
            System.out.println("Status : GAGAL");
            System.out.println("Alasan : Nomor kendaraan tidak valid");
            return;
        }
        int indeks = nomor - 1;
        String hasilcek = cekSyarat(indeks, hari);
        System.out.printf("pelanggan : %s%n", pelanggan);
        System.out.printf("Kendaraan : %s (%s, %s)%n", nama[indeks],jenis[indeks],info[indeks]);
        
        if (!hasilcek.equals("OK")) {
            transaksigagal++;
            System.out.println("Status    : GAGAL");
            System.out.printf("Alasan    : %s%n", hasilcek);
            return;
        }
        int tambahan = hitungTambahan(indeks);
        int total = (tambahan > 0)
            ? hitungBiaya(harga[indeks], hari, tambahan)
            : hitungBiaya(harga[indeks], hari);

        unit[indeks]--;
        transaksiBerhasil++;
        totalpendapatan += total;
        System.out.println("Status  :Berhasil");
        System.out.printf("Total    : Rp%d%n",total);
        System.out.printf("Sisa unit: %d%n", unit[indeks]);
    }
    static int hitungTambahan(int indeks) {
        final int TAMBAHAN_MOBIL_7_KURSI = 50000;
        final int TAMBAHAN_MOTOR_SPORT = 25000;

        if (jenis[indeks].equalsIgnoreCase("Mobil")) {
            int kursi = Integer.parseInt(info[indeks].split(" ")[0]);
            if (kursi >= 7) {
                return TAMBAHAN_MOBIL_7_KURSI;
            }
        } else if (jenis[indeks].equalsIgnoreCase("Motor")
                && info[indeks].equalsIgnoreCase("Sport")) {
            return TAMBAHAN_MOTOR_SPORT;
        }
        return 0;
    }
    static int hitungBiaya(int hargaPerHari, int hari) {
        return hitungBiaya(hargaPerHari, hari, 0);
    }

    static int hitungBiaya(int hargaPerHari, int hari, int tambahan) {
        final int MIN_HARI_DISKON = 5;
        final double PERSEN_DISKON = 0.10;

        int subtotal = (hargaPerHari + tambahan) * hari;
        if (hari >= MIN_HARI_DISKON) {
            // Math.round mencegah selisih presisi double saat cast ke int
            int diskon = (int) Math.round(subtotal * PERSEN_DISKON);
            return subtotal - diskon;
        }
        return subtotal;
    }
    static String cekSyarat(int indeks, int hari) {
        final int MIN_HARI_SEWA = 1;
        final int MAX_HARI_SEWA = 30;

        if (unit[indeks] <= 0) {
            return "Unit kendaraan tidak tersedia";
        }
        if (!kondisi[indeks].equalsIgnoreCase("Baik")) {
            return "Kondisi kendaraan tidak layak";
        }
        if (hari < MIN_HARI_SEWA || hari > MAX_HARI_SEWA) {
            return "Jumlah hari sewa tidak valid";
        }
        return "OK";
    }

    static void tampilkanRekap() {
        System.out.println("=== REKAP TRANSAKSI ===");
        System.out.printf("Transaksi berhasil : %d%n", transaksiBerhasil);
        System.out.printf("Transaksi gagal    : %d%n", transaksigagal);
        System.out.printf("Total pendapatan   : Rp%d%n", totalpendapatan);
    }
}