package Unit_02.Chapter_04.Q_02_04_02;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scannerObj = new Scanner(System.in);
        int turns = 0;
        int totalPoints = 0;

        while (true){
            turns++;
            int dart1 = Integer.parseInt(scannerObj.nextLine());
            int dart2 = Integer.parseInt(scannerObj.nextLine());
            int dart3 = Integer.parseInt(scannerObj.nextLine());
            int sum = dart1 + dart2 + dart3;
            totalPoints += sum;
            if (sum == 180){
                if (!(turns == 1)){
                    System.out.printf("It took %s turns to hit 180.\nTotal points thrown: %s.", turns, totalPoints);
                }else{
                    System.out.println("It took 1 turn to hit 180.\nTotal points thrown: 180.");
        }
                break;
            }

        } // end loop
        scannerObj.close();
    }
}