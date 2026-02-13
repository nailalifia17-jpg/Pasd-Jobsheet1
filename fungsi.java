public class fungsi {

    static int hargaAglonema = 75000;
    static int hargaKeladi = 50000;
    static int hargaAlocasia = 60000;
    static int hargaMawar = 10000;

    static int hitungPendapatan(int[] stok) {
        int total = 0;

        total += stok[0] * hargaAglonema;
        total += stok[1] * hargaKeladi;
        total += stok[2] * hargaAlocasia;
        total += stok[3] * hargaMawar;
        return total;
    }
    static String cekStatus(int pendapatan) {
        if (pendapatan > 1500000) {
            return "Sangat Baik";
        }
        return "Perlu Evaluasi";
    }
    public static void main(String[] args) {

        String[] cabang = { "RoyalGarden 1", "RoyalGarden 2", "RoyalGarden 3", "RoyalGarden 4" };
        int stok[][] = {{10, 5, 15, 7},  {6, 11, 9, 12},  {2, 10, 10, 5}, {5, 7, 12, 9}};
    
        System.out.println("Pendapatan Setiap Cabang");
        System.out.println("==============================================");
        System.out.printf("%-15s %-15s %-20s\n", "Cabang", "Pendapatan", "Status");
        System.out.println("==============================================");

        for (int i = 0; i < stok.length; i++) {

            int pendapatan = hitungPendapatan(stok[i]);
            String status = cekStatus(pendapatan);

            System.out.printf("%-15s Rp%,10d   %-20s\n",
                    cabang[i], pendapatan, status);
        }
        System.out.println("==============================================");
    }      
    }

