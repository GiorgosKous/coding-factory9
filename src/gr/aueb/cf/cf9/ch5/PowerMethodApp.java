package gr.aueb.cf.cf9.ch5;

import java.util.Scanner;

/**
 * Υπολογίζει την δύναμη με μέθοδο
 */
public class PowerMethodApp {

    public static void main(String[] args) {
         Scanner scanner = new Scanner(System.in);
         int num1 = 0;
         int num2 = 0;
         int result = 0;

        System.out.println("Please give me two numbers: ");
        num1 = scanner.nextInt();;
        num2 = scanner.nextInt();

        System.out.println("a^b = " + powerApp(num1, num2));

    }

    public static int powerApp(int a, int b) {
        int result = 1;
        for (int i = 0; i < b; i++) {
            result *= a;
        }
        return result;
    }
}
