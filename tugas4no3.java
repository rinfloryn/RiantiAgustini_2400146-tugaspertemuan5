package com.mycompany.tugas4_method;
import java.util.Scanner;
public class tugas4no3 {
    // Method Input
    public static int[] inputData() {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan bilangan pertama (a): ");
        int a = input.nextInt();

        System.out.print("Masukkan bilangan kedua (b): ");
        int b = input.nextInt();

        return new int[]{a, b};
    }

    // Method Proses
    public static int hitungPBB(int a, int b) {

        while (b != 0) {
            int sisa = a % b;
            a = b;
            b = sisa;
        }

        return a;
    }

    // Method Output
    public static void tampilkanOutput(int pbb) {
        System.out.println("Pembagi Bersama Terbesar (PBB) = " + pbb);
    }

    public static void main(String[] args) {

        // INPUT
        int[] data = inputData();
        int a = data[0];
        int b = data[1];

        // PROSES
        int hasil = hitungPBB(a, b);

        // OUTPUT
        tampilkanOutput(hasil);
    }
}