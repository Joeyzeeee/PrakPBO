package Praktikum03;

public class Motor {
    private String platNomor;
    private boolean statusMesin;
    private int kecepatan;
    
    
    public void displayInfo(){
        System.out.println("Plat Nomor: " + this.platNomor);
        System.out.println("Status Mesin: " + (this.statusMesin ? "On" : "OFF"));
        System.out.println("Kecepatan: " + this.kecepatan);
        System.out.println("==============================");
    }

    public String getPlatNomor() {
        return platNomor;
    }

    public void setPlatNomor(String platNomor) {
        this.platNomor = platNomor;
    }

    public boolean getStatusMesin() {
        return statusMesin;
    }

    public void setStatusMesin(boolean statusMesin) {
        this.statusMesin = statusMesin;
    }

    public int getKecepatan() {
        return kecepatan;
    }

    public void setKecepatan(int kecepatan) {
        if (!statusMesin && kecepatan > 0) {
            System.out.println("Tidak bisa menambah kecepatan jika kecepatan 0");
            
        } else if (statusMesin && kecepatan > 100) {
            System.out.println("kecepatan mencapai batas maksimal 100");
            this.kecepatan = 100;
            
        } else if (statusMesin && kecepatan < 0) {
            System.out.println("kecepatan dibawah 0 adalah tidak mungkin");
            this.kecepatan = 0;
            
        } else {

        this.kecepatan = kecepatan;
        }
    }

    
}
