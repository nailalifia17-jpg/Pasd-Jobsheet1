import java.util.Scanner;
public class array {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] MK = { "Pancasila", "Konsep Teknologi Informasi", "Critical Thinking dan Problem Solving", "Matematika Dasar",
            "Bahasa Inggris", "Dasar Pemrograman", "Praktikum Dasar Pemrograman", "Keselamatan dan Kesehatan Kerja" };
        int[] sks = {2, 2, 2, 3, 2, 3, 2, 2};

        double[] nilaiAngka = new double[MK.length];
        String[] nilaiHuruf = new String[MK.length];
        double[] bobotNilai = new double[MK.length];

        double totalBobot = 0;
        int totalSKS = 0;

        System.out.println("==============================================================");
        System.out.println("Program Menghitung IP Semester");
        System.out.println("==============================================================");

        for (int i = 0; i < MK.length; i++) {
            System.out.print("Masukkan nilai angka untuk MK " + MK[i] + ": ");
            nilaiAngka[i] = sc.nextDouble();

            if (nilaiAngka[i] >= 80) {
                nilaiHuruf[i] = "A";  bobotNilai[i] = 4.0;
            } else if (nilaiAngka[i] >= 73) {
                nilaiHuruf[i] = "B+"; bobotNilai[i] = 3.5;
            } else if (nilaiAngka[i] >= 65) {
                nilaiHuruf[i] = "B";  bobotNilai[i] = 3.0;
            } else if (nilaiAngka[i] >= 60) {
                nilaiHuruf[i] = "C+"; bobotNilai[i] = 2.5;
            } else if (nilaiAngka[i] >= 50) {
                nilaiHuruf[i] = "C";  bobotNilai[i] = 2.0;
            } else if (nilaiAngka[i] >= 39) {
                nilaiHuruf[i] = "D";  bobotNilai[i] = 1.0;
            } else {
                nilaiHuruf[i] = "E";  bobotNilai[i] = 0.0;
            }
        }
        System.out.println();
        System.out.println("==============================================================");
        System.out.println("Hasil Konversi Nilai");
        System.out.println("==============================================================");
        System.out.printf("%-42s %12s %12s %12s\n",
                "MK", "Nilai Angka", "Nilai Huruf", "Bobot");
        System.out.println("--------------------------------------------------------------");

        for (int i = 0; i < MK.length; i++) {
            System.out.printf("%-42s %12.2f %12s %12.2f\n",
                    MK[i],
                    nilaiAngka[i],
                    nilaiHuruf[i],
                    bobotNilai[i]);

            totalBobot += bobotNilai[i] * sks[i];
            totalSKS += sks[i];
        }

        System.out.println("==============================================================");

        double ip = totalBobot / totalSKS;
        System.out.printf("IP Semester : %.2f\n", ip);

        sc.close();
    }
}
