package hust.soict.cs.lab02;

import java.util.Scanner;

public class TriangleStars {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        int n = keyboard.nextInt();
        for (int i = 1; i<=n; i++){
            for (int j = 1; j<=i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        keyboard.close();
    }

}
