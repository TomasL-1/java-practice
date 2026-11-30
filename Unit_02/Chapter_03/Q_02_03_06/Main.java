package Unit_02.Chapter_03.Q_02_03_06;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scannerObj = new Scanner(System.in);
        String S = scannerObj.nextLine();
        String S1 = scannerObj.nextLine();
        int occurrence = 0;
        if (S1.length() > 0) {
            for (int currentChar = 0; currentChar <= S.length() - S1.length(); currentChar++) {
                if (S.substring(currentChar, currentChar + S1.length()).equals(S1)) {
                    occurrence++;
                    if (occurrence == 1) {
                        System.out.println();
                        System.out.println("First occurrence: " + currentChar);
                    } else if (occurrence == 3) {
                        System.out.println("Third occurrence: " + currentChar);
                    }
                }
            }
        }

        scannerObj.close();
    }
}