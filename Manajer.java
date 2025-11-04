/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.polimorfisme;

/**
 *
 * @author Dell 5300
 */
public class Manajer extends Pegawai {
    public int tunjangan;

    @Override
    public void tampilData() {
        super.tampilData(); // panggil method tampilData() milik Pegawai
        System.out.println("TUNJANGAN  = " + tunjangan);
    }
}