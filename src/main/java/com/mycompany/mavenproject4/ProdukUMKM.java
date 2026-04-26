package com.mycompany.mavenproject4;
public class ProdukUMKM {
    public String namaProduk;
    public double harga;
    public int stok;

    public ProdukUMKM(String namaProduk, double harga) {
        this.namaProduk = namaProduk;
        this.harga = harga;
        this.stok = 0;
    }
    
    public ProdukUMKM(String namaProduk, double harga, int stok) {
        this.namaProduk = namaProduk;
        this.harga = harga;
        this.stok = stok;
    }
    
    public void tampilkanInfo(){
        System.out.println("Nama Produk     : " + namaProduk);
        System.out.println("Harga           : " + harga);
        System.out.println("Sisa Stok       : " + stok + "Pcs");
    }
    
    public double hitungTotalAset(){
        double total = harga * stok;
        return total;
    }
    
    
}
