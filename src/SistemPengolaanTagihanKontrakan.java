import java.util.Scanner;
public class SistemPengolaanTagihanKontrakan {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[] namaPenyewa = new String[4];
        int[] nomorKamar = {1,2,3,4};
        long[] tagihanBulanan = {2000000, 1000000, 1999999, 1000000} ;

//        Baris 0: Sewa, Baris 1: Listrik, Baris 2: Air, Baris 3: Kebersihan
        long[][] komponen = {
                {1500000, 2500000, 3500000, 4500000, 500000, 600000, 700000, 800000,900000},
                {300000, 20000, 350000, 400000, 520000, 650000, 710000, 850000,920000},
                {120000, 2500000, 3300000, 4100000, 530000, 610000, 730000, 840000,960000},
                {1100000, 2200000, 3400000, 4400000, 500000, 620000, 700000, 800000,920000}
        };

//        Output Dan Input Dari Nama Penyewa, Nomor Kamar, Total Tagihan Bulanan, Dan Juga Jenis Kamar
        for (int i = 0; i < tagihanBulanan.length; i++){
            System.out.print("Masukan Nama Penyewa: ");
            namaPenyewa[i] = scanner.nextLine();

            System.out.print("Masukan Nomor Kamar : ");
            nomorKamar[i] = Integer.parseInt (scanner.nextLine());

            System.out.println("Nama Penyewa : " + namaPenyewa[i]);
            System.out.println( "Nomor Kamar : " + nomorKamar[i]);
            System.out.println("Total Tagihan Bulanan : " + tagihanBulanan[i]);
            System.out.println("Status :" + tentukanStatus(tagihanBulanan[i]));
        }

//        Output Dari Total Tagihan Dan Juga Tagihan Terbesar
        System.out.println("Total Tagihan Keseluruhan :" + hitungTotalTagihan(tagihanBulanan));
        System.out.println("Cari Tagihan Terbesar : " +cariTagihanTerbesar(tagihanBulanan));

//        Output Dari bubblesortAscending
        bubbleSortAscending(tagihanBulanan , namaPenyewa, nomorKamar);
        for (int i = 0; i < namaPenyewa.length; i++){
            System.out.println((i + 1)+ "." + " Nama Penyewa :" + namaPenyewa[i] );
            System.out.println(  "." + " Nomor Kamar :" + nomorKamar[i] );
            System.out.println(  "." + " Tagihan Bulanan :" + tagihanBulanan[i]);
        }

//        Memanggil Method Dari analisisKomponen
        analisisKomponen(komponen);

        System.out.print("Cari Nama Penyewa");
        String target = scanner.nextLine();

        int index = cariPenyewa(namaPenyewa, target);

        if (index != namaPenyewa.length){
            System.out.println("Nama : " + target + " Di Temukan");
        } else {
            System.out.println(target + " Tidak Di Temukan");
        }
    }

//    Method analisisKomponen
    public static void analisisKomponen (long[][] komponen ){
        String[] namaKomponen = {"Sewa", "Listrik", "Air", "Kebersihan"};

//        loop komponen
        for (int i = 0; i < namaKomponen.length; i++) {
            long totalPenyewa = 0;

//            loop per penyewa
            for (int j = 0; j < komponen[i].length; j++){
                totalPenyewa += komponen[i][j];
            }
            System.out.println("Total : " + namaKomponen[i] + " Rp :" + totalPenyewa );
        }
    }

//    Method Menentukan Status Hotel
    public static String tentukanStatus(long statusTagihan){

        if (statusTagihan >= 2000000) {
            return "Premium";
        } else if (statusTagihan <=1999999) {
            return "Standar";
        } else if (statusTagihan < 1000000) {
            return "Ekonomi";
        }
        return tentukanStatus(statusTagihan);
    }

//     Method Hitung Semua Total Tagihan
    public static long hitungTotalTagihan (long[] tagihan){
        long total = 0;
        for (long t : tagihan) {
            total += t;
        }
        return total;
    }

//    Method Mencari Total Tagihan Terbesar
    public static long cariTagihanTerbesar(long[] tagihanTerbesar){
        long terbesar = tagihanTerbesar [0];
        for (long t : tagihanTerbesar) {
            if (t > terbesar) {
                terbesar = t;
            }
        }
        return terbesar;
    }

//    Method BubbleSortAscending
    public static void bubbleSortAscending(long[] tagihan, String[] nama, int kamar[] ) {
        int n = tagihan.length;
        for (int i = 0; i < n; i++){
            for (int j = 0; j < (n - i - 1); j++){
                if (tagihan[j] > tagihan[j + 1]) {

                    long tempTagihan = tagihan[j];
                    tagihan[j] = tagihan[j + 1];
                    tagihan[j + 1] = tempTagihan;

                    String tempNama = nama[j];
                    nama[j] = nama[ j + 1 ];
                    nama[j + 1] = tempNama;

                    int tempKamar = kamar[j];
                    kamar[j] = kamar [ j + 1 ];
                    kamar [j + 1] = tempKamar;
                }
            }
        }

    }
    public static int cariPenyewa(String[] nama, String target) {
        for (int i = 0; i < nama.length; i++) {
            if (nama[i].equals(target) ) {
                return i;
            }
        }
        
//        Jika Nama Penyewa Tidak Di Temukan
        return -1;
    }
}
