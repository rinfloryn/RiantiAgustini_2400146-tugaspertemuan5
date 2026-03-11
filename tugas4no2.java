package com.mycompany.tugas4_method;
import java.util.Scanner;

public class tugas4no2 {
    // Method Input
    public static int[] inputData() {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan batas awal: ");
        int batasAwal = input.nextInt();

        System.out.print("Masukkan batas akhir: ");
        int batasAkhir = input.nextInt();

        return new int[]{batasAwal, batasAkhir};
    }

    // Method Proses
    public static int hitungGenap(int batasAwal, int batasAkhir) {
        int jumlah = 0;

        for (int i = batasAwal; i <= batasAkhir; i++) {
            if (i % 2 == 0) {
                jumlah = jumlah + i;
            }
        }

        return jumlah;
    }

    // Method Output
    public static void tampilkanOutput(int hasil) {
        System.out.println("Jumlah deret bilangan genap = " + hasil);
    }

    public static void main(String[] args) {

        // INPUT
        int[] data = inputData();
        int batasAwal = data[0];
        int batasAkhir = data[1];

        // PROSES
        int hasil = hitungGenap(batasAwal, batasAkhir);

        // OUTPUT
        tampilkanOutput(hasil);
    }
}