package Praktikum02;

public class Dragon {
    int x;          
    int y;          
    int direction;  


    public Dragon(int startX, int startY, int startDirection) {
    this.x = startX;
    this.y = startY;
    if (startDirection >= 1 && startDirection <= 4) {
        this.direction = startDirection;
    } else {
        System.out.println("Arah tidak valid, default ke Kanan.");
        this.direction = 2; 
    }
}



    public void changeDirection(int newDirection) {
        if (newDirection >= 1 && newDirection <= 4) {
            this.direction = newDirection;
        } else {
            System.out.println("Arah tidak valid! Hanya boleh 1=Atas, 2=Kanan, 3=Bawah, 4=Kiri.");
        }
    }

    public void move(int steps) {
        switch (direction) {
            case 1: // atas
                y += steps;
                break;
            case 2: // kanan
                x += steps;
                break;
            case 3: // bawah
                y -= steps;
                break;
            case 4: // kiri
                x -= steps;
                break;
        }
    }


    public void printStatus() {
        String dir = "";
        switch (direction) {
            case 1: dir = "Atas"; break;
            case 2: dir = "Kanan"; break;
            case 3: dir = "Bawah"; break;
            case 4: dir = "Kiri"; break;
        }
        System.out.println("Posisi Dragon: (" + x + ", " + y + "), Arah: " + dir);
    }

    public static void main(String[] args) {
        Dragon d = new Dragon(0, 0, 2); 
        d.printStatus();

        d.move(5); 
        d.printStatus();

        d.changeDirection(1); 
        d.move(3);
        d.printStatus();

        d.changeDirection(4); 
        d.move(2);
        d.printStatus();

        d.changeDirection(7); 
        d.printStatus();
    }
}
