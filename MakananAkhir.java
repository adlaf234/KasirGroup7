// Dimas
package com.mycompany.kasirakhir;

public class MakananAkhir extends ProdukAkhir {

    public MakananAkhir(String nama, int harga) {

        super(nama, harga);
    }

    @Override
    public double hitungDiskon() {

        return harga * 0.1;
    }
}