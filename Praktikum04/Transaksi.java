package Praktikum04;

public class Transaksi {
    private String idTransaksi;
    private double liter;

    public Transaksi(String idTransaksi, double liter) {
        this.idTransaksi = idTransaksi;
        this.liter = liter;
    }

    public double getLiter() {
        return liter;
    }

    public double hitungTotalHarga(double hargaPerLiter) {
        return liter * hargaPerLiter;
    }

    public void tampilkanStruk(double hargaPerLiter) {
        System.out.println("ID Transaksi : " + idTransaksi);
        System.out.println("Jumlah Liter : " + liter);
        System.out.println("Total Harga  : " + hitungTotalHarga(hargaPerLiter));
        System.out.println("-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-");
    }
}