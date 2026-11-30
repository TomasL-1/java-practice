package Unit_02.Chapter_04.Q_02_04_03;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scannerObj = new Scanner(System.in);
        int dartsThrown = 0;
        int x;
        int y;
        int distance = 0;
        while (true){
            x = scannerObj.nextInt();
            y = scannerObj.nextInt();
            dartsThrown++;
            distance = Math.abs(x) + Math.abs(y);
            if (distance <= 10){
                System.out.println("Darts thrown: " + dartsThrown);
                System.out.println("Bullseye distance: " + distance);
                break;
            }else{
                continue;
            }
        }
        scannerObj.close();

    }
       
}
