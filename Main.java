/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.main;
import java.util.Scanner;
/**
 *
 * @author ThinkPad
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("Hello World!");

        try (Scanner input = new Scanner(System.in)) {
            System.out.println("=== SISTEM SEWA RUANG ===");
            System.out.println("1. Ruang Rapat Kecil");
            System.out.println("2. Ruang Rapat Besar");
            System.out.println("3. Ruang Aula");
            System.out.print("Pilih jenis ruang: ");
            int pilih = input.nextInt();
            input.nextLine();

            System.out.print("Nama Ruang: ");
            String nama = input.nextLine();

            System.out.print("Durasi Sewa (jam): ");
            int durasi = input.nextInt();

            System.out.print("Jumlah Kursi: ");
            int kursi = input.nextInt();
        }
    }
}
        
    

