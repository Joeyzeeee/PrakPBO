package Praktikum04;

public class SPBUDemo {
    public static void main(String[] args) {
        
        SPBU spbu1 = new SPBU("SPBU-01", "SPBU Shell", "Malang");

        
        Pompa pompa1 = new Pompa("P01", "Super", 12000);
        Pompa pompa2 = new Pompa("P02", "V-Power", 14000);

        
        spbu1.tambahPompa(pompa1);
        spbu1.tambahPompa(pompa2);

        
        Transaksi t1 = new Transaksi("T001", 10);
        Transaksi t2 = new Transaksi("T002", 5);
        pompa1.tambahTransaksi(t1);
        pompa1.tambahTransaksi(t2);

        
        Transaksi t3 = new Transaksi("T003", 8);
        pompa2.tambahTransaksi(t3);

        
        spbu1.tampilkanInfo();
    }
}