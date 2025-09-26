package Praktikum03;

public class Anggota {
    private String noKTP;
    private String nama;
    private double limitPinjaman;
    private double jumlahPinjaman;
    
    public Anggota(String noKTP, String nama, double limitPinjaman) {
        this.noKTP = noKTP;
        this.nama = nama;
        this.limitPinjaman = limitPinjaman;
        this.jumlahPinjaman = 0;
    }
    
    public String getNoKTP() {
        return this.noKTP;
    }
    
    public String getNama() {
        return this.nama;
    }
    
    public double getLimitPinjaman() {
        return this.limitPinjaman;
    }
    
    public double getJumlahPinjaman() {
        return this.jumlahPinjaman;
    }
    
    public void pinjam(double jumlah) {
        if (jumlah > this.limitPinjaman) {
            System.out.println("Maaf, jumlah pinjaman melebihi limit.");
        } else {
            this.jumlahPinjaman += jumlah;
        }
    }
    
    public void angsur(double jumlah) {
        double minAngsuran = 0.1 * this.jumlahPinjaman;
        
        if (jumlah <= 0) {
            System.out.println("Maaf, angsuran harus lebih dari 0.");
        } else if (jumlah < minAngsuran) {
            System.out.println("Maaf, angsuran harus 10% dari jumlah pinjaman.");
        } else {
            this.jumlahPinjaman -= jumlah;
            if (this.jumlahPinjaman < 0) {
                this.jumlahPinjaman = 0;
            }
        }
    }
}