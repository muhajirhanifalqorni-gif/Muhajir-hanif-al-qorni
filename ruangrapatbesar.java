/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.main;

/**
 *
 * @author ThinkPad
 */
public class ruangrapatbesar extends ruangrapat {
    
    private final boolean soundSystem;
    private final boolean proyektor;

    public ruangrapatbesar(String namaRuang, int durasiSewa, int jumlahKursi,
                           boolean soundSystem, boolean proyektor) {
        super(namaRuang, durasiSewa, jumlahKursi);
        this.tarifPerJam = 200000;
        this.soundSystem = soundSystem;
        this.proyektor = proyektor;

        if (jumlahKursi > 25) {
            System.out.println("Warning: Jumlah kursi melebihi kapasitas Ruang Rapat Besar (maks 25)");
        }
    }

    @Override
    public double hitungBiaya() {
        double total = tarifPerJam * durasiSewa;

        if (soundSystem) {
            total += 50000;
        }
        if (proyektor) {
            total += 100000;
        }

        return total;
    }
}

