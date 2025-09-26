package Praktikum04;

import java.util.ArrayList;

public class Pompa {
    private String idPompa;
    private String jenisBahanBakar;
    private double hargaPerLiter;
    private ArrayList<Transaksi> transaksiList;

    public Pompa(String idPompa, String jenisBahanBakar, double hargaPerLiter) {
        this.idPompa = idPompa;
        this.jenisBahanBakar = jenisBahanBakar;
        this.hargaPerLiter = hargaPerLiter;
        this.transaksiList = new ArrayList<>();
    }

    public void tambahTransaksi(Transaksi t) {
        transaksiList.add(t);
    }

    public double hitungTotalLiter() {
        double total = 0;
        for (Transaksi t : transaksiList) {
            total += t.getLiter();
        }
        return total;
    }

    public double hitungTotalPendapatan() {
        double total = 0;
        for (Transaksi t : transaksiList) {
            total += t.hitungTotalHarga(hargaPerLiter);
        }
        return total;
    }

    public void tampilkanInfo() {
        System.out.println("Pompa ID      : " + idPompa);
        System.out.println("Jenis BBM     : " + jenisBahanBakar);
        System.out.println("Harga per Liter: " + hargaPerLiter);
        System.out.println("Total Liter   : " + hitungTotalLiter());
        System.out.println("Total Pendapatan: " + hitungTotalPendapatan());
        System.out.println();
        System.out.println("-=- Riwayat Transaksi Pompa " + idPompa + " -=-");
        for (Transaksi t : transaksiList) {
            t.tampilkanStruk(hargaPerLiter);
        }
        System.out.println();
    }
}