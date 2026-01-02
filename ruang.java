/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.main;

/**
 *
 * @author ThinkPad
 */
public abstract class ruang  {
  
    protected String namaRuang;
    protected int durasiSewa; // dalam jam
    protected double tarifPerJam;
    protected int jumlahKursi;

    public ruang(String namaRuang, int durasiSewa, int jumlahKursi) {
        this.namaRuang = namaRuang;
        this.durasiSewa = durasiSewa;
        this.jumlahKursi = jumlahKursi;
    }

    // method abstract (polimorfisme)
    public abstract double hitungBiaya();

    public void tampilkanInfo() {
        System.out.println("Nama Ruang   : " + namaRuang);
        System.out.println("Durasi Sewa  : " + durasiSewa + " jam");
        System.out.println("Jumlah Kursi : " + jumlahKursi);
    }
}


