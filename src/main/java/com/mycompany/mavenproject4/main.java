package com.mycompany.mavenproject4;

public class main {
    public static void main(String[] args) {
        System.out.println("--- Pemanggilan Objek 1---");
        ProdukUMKM produk1 = new ProdukUMKM("Kaos Sasirangan", 85000.0);
        produk1.tampilkanInfo();
        
        System.out.println("Total nilai aset : Rp " + produk1.hitungTotalAset());
        
        System.out.println("---Pemanggilan Objek 2---");
        ProdukUMKM produk2 = new ProdukUMKM("Kue Bingka", 25000.0);
        produk2.tampilkanInfo();
        
        System.out.println("Total nilai aset : Rp " + produk2.hitungTotalAset());
    }
}
