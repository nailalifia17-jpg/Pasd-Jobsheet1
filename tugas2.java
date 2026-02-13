import java.util.Scanner;
public class tugas2 {

    static Scanner sc = new Scanner(System.in);

    static void inputJadwal(String jadwal[][]) {
        for (int i = 0; i < jadwal.length; i++) {
            System.out.println("\nJadwal ke-" + (i + 1));
            System.out.print("Nama MatKul : ");
            jadwal[i][0] = sc.nextLine();
            System.out.print("Ruang   : ");
            jadwal[i][1] = sc.nextLine();
            System.out.print("Hari    : ");
            jadwal[i][2] = sc.nextLine();
            System.out.print("Jam     : ");
            jadwal[i][3] = sc.nextLine();
        }
    }

    static void tampilSemua(String jadwal[][]) {
        System.out.println("\nSEMUA JADWAL:");
        for (int i = 0; i < jadwal.length; i++) {
            System.out.println(
                jadwal[i][0] + " | " +
                jadwal[i][1] + " | " +
                jadwal[i][2] + " | " +
                jadwal[i][3]
            );
        }
    }

    static void cariHari(String[][] jadwal) {
        System.out.print("\nJadwal hari apa? ");
        String hari = sc.nextLine();

        for (int i = 0; i < jadwal.length; i++) {
            if (jadwal[i][2].equalsIgnoreCase(hari)) {
                System.out.println(
                    jadwal[i][0] + " | " +
                    jadwal[i][1] + " | " +
                    jadwal[i][2] + " | " +
                    jadwal[i][3]
                );
            }
        }
    }

    static void cariMatKul(String[][] jadwal) {
        System.out.print("\nMata kuliah apa? ");
        String matkul = sc.nextLine();

        for (int i = 0; i < jadwal.length; i++) {
            if (jadwal[i][0].equalsIgnoreCase(matkul)) {
                System.out.println(
                    jadwal[i][0] + " | " +
                    jadwal[i][1] + " | " +
                    jadwal[i][2] + " | " +
                    jadwal[i][3]
                );
            }
        }
    }
    public static void main(String[] args) {

        System.out.print("Jumlah jadwal: ");
        int n = Integer.parseInt(sc.nextLine());

        String[][] jadwal = new String[n][4];

        inputJadwal(jadwal);
        tampilSemua(jadwal);
        cariHari(jadwal);
        cariMatKul(jadwal);
    }
}

