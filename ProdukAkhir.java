// Adlaf
package com.mycompany.kasirakhir;

public abstract class ProdukAkhir {

    protected String nama;

    protected int harga;

    public ProdukAkhir(String nama, int harga) {

        this.nama = nama;
        this.harga = harga;
    }

    public String getNama() {

        return nama;
    }

    public int getHarga() {

        return harga;
    }

    public abstract double hitungDiskon();

    @Override
    public String toString() {

        return nama + " - Rp " + harga;
    }
}