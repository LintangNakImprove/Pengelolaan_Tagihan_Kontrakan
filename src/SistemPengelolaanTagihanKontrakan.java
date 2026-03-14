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
                {2000000,2000000,2000000,2000000,2000000,2000000,2000000,2000000,2000000,2000000}, // Sewa
                {150000,170000,160000,180000,175000,165000,155000,160000,170000,180000}, // Listrik
                {80000,85000,82000,90000,88000,87000,86000,83000,84000,89000}, // Air
                {50000,50000,50000,50000,50000,50000,50000,50000,50000,50000} // Kebersihan
        };

        System.out.println("=== INPUT DATA 10 DONATUR YAYASAN ===\n");
        for (int i = 0; i < 10; i++){
            System.out.print( (i+1) + ". " + "Masukan Nama Pengguna : ");
             namaPenyewa[i] = scanner.nextLine();

            System.out.print("Masukan Nomor Kamar : ");
            nomorKamar[i] = scanner.nextLine();

            System.out.print("Masukan Tagihan Bulanan : ");
            tagihanBulanan[i] = scanner.nextLong();
            scanner.nextLine();
            statusBayar[i] = tentukanStatus(tagihanBulanan[i]);
        }
        analisisKomponen(tagihanKomponen);
        long totalTagihan = hitungTotalTagihan(tagihanBulanan);
        System.out.println("Total Seluruh Tagihan : " + totalTagihan);
        System.out.println("Tagihan Terbesar : " + cariTagihanTerbesar(tagihanBulanan));
        

    }

    public static String tentukanStatus(long status){
        if (status >= 2000000){
           return  "Kamar Premium";
        }  else if (status < 1000000) {
            return "Kamar Ekonomi";
        }else   {
            return "Kamar Standar";
        }
    }

    public static void analisisKomponen(long [][] komponen) {
        String [] namaKomponen = {"Sewa" , "Listrik", "Air", "Kebersihan" };
//        sewaTerbesar = Nilai Komponen Biaya Terbesar
        long sewaTerbesar = 0;

        String komponenTerbesar = "";

        for (int i = 0; i < komponen.length; i++){
//            total = Total Harga Per Komponen
            long total = 0;

            for (int j = 0; j < komponen[i].length; j++){
                total += komponen[i][j];
            }
            System.out.println("Total : " + namaKomponen[i] + " :"  + total);
            if (total > sewaTerbesar){
                sewaTerbesar = total;
                komponenTerbesar = namaKomponen[i];
            }
        }
        System.out.println("Komponen Dengan Total Terbesar : " + komponenTerbesar + " :" + sewaTerbesar );
    }

    public static long hitungTotalTagihan(long[] tagihan) {
        long total = 0;
        for (int i = 0; i < tagihan.length; i++){
            total += tagihan[i];
        }
        return total;
    }

    public static long cariTagihanTerbesar(long [] tagihan) {
        long terbesar = tagihan[0];
        for (long t : tagihan){
            if (t > terbesar){
                terbesar = t;
            }
        }
        return terbesar;
    }
}
