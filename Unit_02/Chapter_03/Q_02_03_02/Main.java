package Unit_02.Chapter_03.Q_02_03_02;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scannerObj = new Scanner(System.in);
        String S = scannerObj.nextLine().toUpperCase();

        int r = 0;
        int s = 0;
        int t = 0;
        int l = 0;
        int n = 0;
        int e = 0;

        for (int i = 0; i < S.length(); i++) {
            String current = S.substring(i, i + 1);
            if (current.equals("R")) {
                r++;
            } else if (current.equals("S")) {
                s++;
            } else if (current.equals("T")) {
                t++;
            } else if (current.equals("L")) {
                l++;
            } else if (current.equals("N")) {
                n++;
            } else if (current.equals("E")) {
                e++;
            }
        }

        System.out.println("R: " + r);
        System.out.println("S: " + s);
        System.out.println("T: " + t);
        System.out.println("L: " + l);
        System.out.println("N: " + n);
        System.out.println("E: " + e);

        scannerObj.close();

    }
}
