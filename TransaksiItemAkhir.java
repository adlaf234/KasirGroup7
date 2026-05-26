// Naofal
package com.mycompany.kasirakhir;

public class TransaksiItemAkhir {

    private ProdukAkhir produk;

    private int jumlah;

    public TransaksiItemAkhir(
            ProdukAkhir produk,
            int jumlah) {

        this.produk = produk;
        this.jumlah = jumlah;
    }

    public ProdukAkhir getProduk() {

        return produk;
    }

    public int getJumlah() {

        return jumlah;
    }

    public int getSubtotal() {

        return produk.getHarga() * jumlah;
    }
}