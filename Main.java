/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.polimorfisme;

/**
 *
 * @author Dell 5300
 */
public class Main {
    public static void main(String[] args) {

        // === Percobaan 1: Konsep dasar Polimorfisme ===
        Pegawai p = new Pegawai();
        p.nama = "Rizal";
        p.gajiPokok = 3000000;

        p = new Programmer();  // objek Programmer disimpan dalam referensi Pegawai
        p.nama = "Dina";
        p.gajiPokok = 4000000;
        ((Programmer)p).bonus = 1000000;  // casting agar bisa set bonus

        p = new Manajer();    // objek Manajer disimpan dalam referensi Pegawai
        p.nama = "Ari";
        p.gajiPokok = 5000000;
        ((Manajer)p).tunjangan = 2000000;

        System.out.println("=== Percobaan 1 ===");
        p.tampilData();

        // === Percobaan 2: Implementasi Polimorfisme ===
        System.out.println("\n=== Percobaan 2: VMI ===");
        Pegawai peg1 = new Manajer();
        peg1.nama = "Sai";
        peg1.gajiPokok = 10000;
        ((Manajer)peg1).tunjangan = 5000;
        peg1.tampilData();  // VMI → method Manajer dijalankan

        Manajer m = new Manajer();
        m.nama = "Sai";
        m.gajiPokok = 10000;
        m.tunjangan = 5000;
        m.tampilData();     // bukan VMI karena tipe sama

        // === Heterogeneous Collection ===
        System.out.println("\n=== Heterogeneous Collection ===");
        Pegawai[] arrPeg = new Pegawai[3];

        Pegawai peg2 = new Pegawai();
        peg2.nama = "Uchiha";
        peg2.gajiPokok = 100000;

        Programmer pr = new Programmer();
        pr.nama = "Naruto";
        pr.gajiPokok = 120000;
        pr.bonus = 15000;

        Manajer mn = new Manajer();
        mn.nama = "Kakashi";
        mn.gajiPokok = 150000;
        mn.tunjangan = 20000;

        arrPeg[0] = peg2;
        arrPeg[1] = pr;
        arrPeg[2] = mn;

        for (Pegawai peg : arrPeg) {
            peg.tampilData();
            System.out.println("-----------------------");
        }

        // === Polymorphic Argument & instanceof ===
        System.out.println("\n=== Polymorphic Argument & instanceof ===");
        hitungGajiTotal(pr);
        hitungGajiTotal(mn);
    }

    public static void hitungGajiTotal(Pegawai p) {
        int totalGaji = p.gajiPokok;

        if (p instanceof Programmer) {
            Programmer prog = (Programmer) p; // casting
            totalGaji += prog.bonus;
            System.out.println("Gaji Total Programmer " + prog.nama + " = " + totalGaji);
        } else if (p instanceof Manajer) {
            Manajer man = (Manajer) p; // casting
            totalGaji += man.tunjangan;
            System.out.println("Gaji Total Manajer " + man.nama + " = " + totalGaji);
        } else {
            System.out.println("Gaji Total Pegawai " + p.nama + " = " + totalGaji);
        }
    }
}