// Farhan
package com.mycompany.kasirakhir;

public class MinumanAkhir extends ProdukAkhir {

    public MinumanAkhir(String nama, int harga) {

        super(nama, harga);
    }

    @Override
    public double hitungDiskon() {

        return harga * 0.05;
    }
}