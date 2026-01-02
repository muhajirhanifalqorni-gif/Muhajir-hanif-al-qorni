/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.main;

/**
 *
 * @author ThinkPad
 */
public class ruangaula extends ruang {
  
    public ruangaula(String namaRuang, int durasiSewa, int jumlahKursi) {
        super(namaRuang, durasiSewa, jumlahKursi);
        this.tarifPerJam = 500000;
    }

    @Override
    public double hitungBiaya() {
        return tarifPerJam * durasiSewa;
    }
}

