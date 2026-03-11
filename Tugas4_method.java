package com.mycompany.tugas4_method;
import java.util.Scanner;

    public class Tugas4_method {
    // Method Input
    public static int inputData() {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan jumlah perulangan (N): ");
        int N = input.nextInt();
        return N;
    }

    // Method Proses
    public static void prosesPerulangan(int N) {
        for (int i = 1; i <= N; i++) {
            tampilkanOutput(i);
        }
    }

    // Method Output
    public static void tampilkanOutput(int i) {
        System.out.println(i + ". Saya senang belajar bahasa Java");
    }

    public static void main(String[] args) {

        // INPUT
        int N = inputData();

        // PROSES
        prosesPerulangan(N);

    }
}