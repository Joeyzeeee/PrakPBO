package Praktikum02;

public class DragonMain {
    public static void main(String[] args) {
        Dragon dragon1 = new Dragon(0, 0, 2);  
        Dragon dragon2 = new Dragon(5, 5, 1);  


        System.out.println("=-=-= Status Awal =-=-=");
        dragon1.printStatus();
        dragon2.printStatus();


        dragon1.move(4);          
        dragon1.changeDirection(1); 
        dragon1.move(2);          


        dragon2.move(3);          
        dragon2.changeDirection(4); 
        dragon2.move(5); 
        System.out.println("");        


        System.out.println("=-=-= Status Akhir =-=-=");
        dragon1.printStatus();
        dragon2.printStatus();
    }
}
