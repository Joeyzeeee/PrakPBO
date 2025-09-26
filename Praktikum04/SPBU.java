package Praktikum04;

import java.util.ArrayList;

public class SPBU {
    private String idspbu;
    private String nama;
    private String lokasi;
    private ArrayList<Pompa> daftarPompa;

    public SPBU(String idspbu, String nama, String lokasi) {
        this.idspbu = idspbu;
        this.nama = nama;
        this.lokasi = lokasi;
        this.daftarPompa = new ArrayList<>();
    }

    public void tambahPompa(Pompa p) {
        daftarPompa.add(p);
    }

    public void hapusPompa(Pompa p) {
        daftarPompa.remove(p);
    }

    public void tampilkanInfo() {
        System.out.println("=-= SPBU Information =-=");
        System.out.println("ID SPBU   : " + idspbu);
        System.out.println("Nama      : " + nama);
        System.out.println("Lokasi    : " + lokasi);
        System.out.println("Jumlah Pompa: " + daftarPompa.size());
        System.out.println();
        for (Pompa p : daftarPompa) {
            p.tampilkanInfo();
        }
    }
}