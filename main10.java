
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int[] angka = new int[5];
        int jumlah = 0;

        // 1. Input 5 bilangan, jumlah dan rata-rata
        System.out.println("Masukkan 5 bilangan:");
        for (int i = 0; i < 5; i++) {
            System.out.print("Angka ke-" + (i + 1) + ": ");
            angka[i] = input.nextInt();
            jumlah += angka[i];
        }

        double rata = (double) jumlah / 5;

        System.out.println("\nJumlah = " + jumlah);
        System.out.println("Rata-rata = " + rata);

        // 2. Cetak elemen genap beserta indeksnya
        System.out.println("\nElemen Genap:");
        for (int i = 0; i < 5; i++) {
            if (angka[i] % 2 == 0) {
                System.out.println("Angka " + angka[i] +
                        " indeks " + i);
            }
        }

        // 3. Cari nilai terbesar dan terkecil
        int max = angka[0];
        int min = angka[0];
        int idxMax = 0, idxMin = 0;

        for (int i = 1; i < 5; i++) {
            if (angka[i] > max) {
                max = angka[i];
                idxMax = i;
            }
            if (angka[i] < min) {
                min = angka[i];
                idxMin = i;
            }
        }

        System.out.println("\nNilai terbesar = " + max +
                " indeks " + idxMax);
        System.out.println("Nilai terkecil = " + min +
                " indeks " + idxMin);

        // 4. Pencarian linear
        System.out.print("\nMasukkan angka yang dicari: ");
        int cari = input.nextInt();
        boolean ditemukan = false;

        for (int i = 0; i < 5; i++) {
            if (angka[i] == cari) {
                System.out.println("Angka ditemukan di indeks " + i);
                ditemukan = true;
                break;
            }
        }

        if (!ditemukan) {
            System.out.println("Angka tidak ditemukan!");
        }

        input.close();
    }
}
