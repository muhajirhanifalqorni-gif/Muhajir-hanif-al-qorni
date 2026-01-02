/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.main;

/**
 *
 * @author ThinkPad
 */
public class ruangrapatkecil extends ruangrapat {
   

    public ruangrapatkecil(String namaRuang, int durasiSewa, int jumlahKursi) {
        super(namaRuang, durasiSewa, jumlahKursi);
        this.tarifPerJam = 100000;

        if (jumlahKursi > 10) {
            System.out.println("Warning: Jumlah kursi melebihi kapasitas Ruang Rapat Kecil (maks 10)");
        }
    }

    @Override
    public double hitungBiaya() {
        return tarifPerJam * durasiSewa;
    }
}


