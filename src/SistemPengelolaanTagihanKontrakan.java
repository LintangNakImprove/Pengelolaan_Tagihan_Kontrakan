import java.util.Scanner;

public class SistemPengelolaanTagihanKontrakan {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        //        Array
        String[] namaPenyewa = new String[10];
        String[] nomorKamar = new String[10];
        long[] tagihanBulanan = new long[10];
        String[] statusBayar = new String[10];
        long[][] tagihanKomponen = {
                {2000000, 2000000, 2000000, 2000000, 2000000, 2000000, 2000000, 2000000, 2000000, 2000000}, // Sewa
                {150000, 170000, 160000, 180000, 175000, 165000, 155000, 160000, 170000, 180000}, // Listrik
                {80000, 85000, 82000, 90000, 88000, 87000, 86000, 83000, 84000, 89000}, // Air
                {50000, 50000, 50000, 50000, 50000, 50000, 50000, 50000, 50000, 50000} // Kebersihan
        };

        //       Input Output
        System.out.println("=== INPUT DATA 10 DONATUR YAYASAN ===\n");
        for (int i = 0; i < 10; i++) {
            System.out.print((i + 1) + ". " + "Masukan Nama Pengguna : ");
            namaPenyewa[i] = scanner.nextLine();

            System.out.print("Masukan Nomor Kamar : ");
            nomorKamar[i] = formatKamar(scanner.nextLine());

            System.out.print("Masukan Tagihan Bulanan : ");
            tagihanBulanan[i] = scanner.nextLong();
            scanner.nextLine();
            System.out.println(statusBayar[i] = tentukanStatus(tagihanBulanan[i]));

        }
        for (int i = 0; i < namaPenyewa.length; i++) {
            System.out.println((i + 1) + " ." + "Nama Penyewa : " + namaPenyewa[i]);
            System.out.println(" ." + "Nomor Kamar : " + nomorKamar[i]);
            System.out.println(". " + "Tagihan Bulanan :" + tagihanBulanan[i]);
        }


        //        Menghitung Seluruh Total Tagihan Terbesar
        long totalTagihan = hitungTotalTagihan(tagihanBulanan);
        System.out.println("Total Seluruh Tagihan : " + totalTagihan);
        System.out.println("Tagihan Terbesar : " + cariTagihanTerbesar(tagihanBulanan));
        analisisKomponen(tagihanKomponen);

        bubbleSortAscending(tagihanBulanan, namaPenyewa, nomorKamar);
        for (int i = 0; i < namaPenyewa.length; i++){
            System.out.println((i+1) + ". " + " Nama Penyewa :" + namaPenyewa[i]);
            System.out.println(". " + "Nomor Kamar : " + nomorKamar[i]);
            System.out.println(". " + "Tagihan Bulanan : " + tagihanBulanan[i]);
        }

        //  Memanggil Laporan Seluruh Penyewa Kontrakan
        String laporan = buatLaporan(namaPenyewa, nomorKamar, tagihanBulanan, statusBayar);
        System.out.println(laporan);

        int pilih;
        do {
            System.out.println("=== MENU ===");
            System.out.println("1. Lihat Semua Data : ");
            System.out.println("2. Cari Penyewa : ");
            System.out.println("3. Keluar");
            pilih = scanner.nextInt();
            scanner.nextLine();

            switch (pilih){
                case 1:
                    System.out.println("\n=== DATA PENYEWA ===");
//                    Menampilan Seluruh Data
                    for (int i =0; i < namaPenyewa.length; i++){
                        System.out.println((i+1) + ". " + "Nama Penyewa : " + namaPenyewa[i]);
                        System.out.println(". " + "Nomor Kamar : " + nomorKamar[i]);
                        System.out.println(". " + "Tagihan Bulanan : " + tagihanBulanan[i]);
                        System.out.println(". " + "Status Kamar : " + tentukanStatus(tagihanBulanan[i]));
                    }
                    break;
                case 2:
//                    Mencari Nama Penyewa
                    System.out.println("Masukan Nama Yang Ingin Di Cari : ");
                    String target = scanner.nextLine();
                    int hasil = cariPenyewa(namaPenyewa, target);
                    if (hasil != -1){
                        System.out.println("Nama Penyewa Di Temukan");
                        System.out.println("Nama : " + namaPenyewa[hasil]);
                        System.out.println("Kamar : " + nomorKamar[hasil]);
                        System.out.println("Tagihan : " + tagihanBulanan[hasil]);
                        System.out.println("Status : " + statusBayar[hasil]);
                    } else {
                        System.out.println("Nama Tidak Di Temukan");

                    }
                    break;
                case 3:
                    System.out.println("Anda Telah Keluar");
            }
        } while(pilih != 3);
    }
//     Menentukan Status Harga Berdasarkan Tagihan Bulanan
    public static String tentukanStatus(long status) {
        if (status >= 2000000) {
            return "Kamar Premium";
        } else if (status < 1000000) {
            return "Kamar Ekonomi";
        } else {
            return "Kamar Standar";
        }
    }
//    Mencari Harga Tagihan Komponen Terbesar
    public static void analisisKomponen(long[][] komponen) {
        String[] namaKomponen = {"Sewa", "Listrik", "Air", "Kebersihan"};
//        sewaTerbesar = Nilai Komponen Biaya Terbesar
        long sewaTerbesar = 0;

        String komponenTerbesar = "";

        for (int i = 0; i < komponen.length; i++) {
//            total = Total Harga Per Komponen
            long total = 0;

            for (int j = 0; j < komponen[i].length; j++) {
                total += komponen[i][j];
            }
            System.out.println("Total : " + namaKomponen[i] + " :" + total);
            if (total > sewaTerbesar) {
                sewaTerbesar = total;
                komponenTerbesar = namaKomponen[i];
            }
        }
        System.out.println("Komponen Dengan Total Terbesar : " + komponenTerbesar + " :" + sewaTerbesar);
    }
//    Menghitung Seluruh Total Tagihan
    public static long hitungTotalTagihan(long[] tagihan) {
        long total = 0;
        for (int i = 0; i < tagihan.length; i++) {
            total += tagihan[i];
        }
        return total;
    }
//    Mencari Tagihan Terbesar
    public static long cariTagihanTerbesar(long[] tagihan) {
        long terbesar = tagihan[0];
        for (long t : tagihan) {
            if (t > terbesar) {
                terbesar = t;
            }
        }
        return terbesar;
    }
//  Mengurutkan Data  Mulai Dari Yang Terkecil
    public static void bubbleSortAscending(long[] tagihan, String[] nama, String[] kamar) {
        int n = tagihan.length;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < (n - i - 1); j++) {
                if (tagihan[j] > tagihan[j + 1]) {
                    long tempTagihan = tagihan[j];
                    tagihan[j] = tagihan[j + 1];
                    tagihan[j + 1] = tempTagihan;

                    String tempNama = nama[j];
                    nama[j] = nama[j + 1];
                    nama[j + 1] = tempNama;

                    String tempKamar = kamar[j];
                    kamar[j] = kamar[j + 1];
                    kamar[j + 1] = tempKamar;
                }
            }

        }
    }
//    Fitur Mencari Nama Penyewa
    public static int cariPenyewa(String[] nama, String target){
     for (int i = 0; i < nama.length; i++ ) {
         if (nama[i].equalsIgnoreCase(target)){
             return i;
         }
     }
        return -1;
    }
//    Mengubah Nomor Kamar Menjadi Besr
    public static String formatKamar (String input) {
        return input.trim().toUpperCase();
    }

//    Menampilkan Laporan Seluruh  Dengan String Builder
    public static String buatLaporan(String[] nama, String[] kamar,
                                     long[] tagihan, String[] status) {
        StringBuilder sb = new StringBuilder();

        sb.append("╔══════════════════════════════════════════════╗\n");
        sb.append("║         LAPORAN TAGIHAN KONTRAKAN            ║\n");
        sb.append("╚══════════════════════════════════════════════╝\n");

        for (int i = 0; i < nama.length; i++) {
            sb.append("\nNo         : ").append(i + 1).append("\n");
            sb.append("Nama       : ").append(nama[i]).append("\n");
            sb.append("Kamar      : ").append(kamar[i]).append("\n");
            sb.append("Tagihan    : Rp ").append(tagihan[i]).append("\n");
            sb.append("Status     : ").append(status[i]).append("\n");
            sb.append("──────────────────────────────────────────────\n");
        }
        sb.append("\nTotal Tagihan  : Rp ").append(hitungTotalTagihan(tagihan)).append("\n");
        sb.append("Tagihan Terbesar : Rp ").append(cariTagihanTerbesar(tagihan)).append("\n");

        return sb.toString(); // ✅ Kembalikan sebagai String
    }
}
