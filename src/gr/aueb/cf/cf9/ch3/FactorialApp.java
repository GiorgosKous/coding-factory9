package gr.aueb.cf.cf9.ch3;

import java.util.Scanner;

/**
 * Calculate factorial of a number.
 * n! = 1 * 2 * 3 * ... * n
 * For instance, 5! = 1 * 2 * 3 * 4 * 5 = 120
 */
public class FactorialApp {

    public static void main(String[] args) {

        // Δήλωση και αρχικοποίηση μεταβλητών
        Scanner scanner = new Scanner(System.in);
        int num = 0;
        int factorial_number = 1;
        int i = 1;

        // Είσοδος Δεδομένων
        System.out.println("Please give a number: ");
        num = scanner.nextInt();


        while(i <= num) {
            factorial_number *= i;
            i++;
        }

        // Εκτύπωση αποτελεσμάτων
        System.out.printf("%d! = %d\n" , num, factorial_number);
    }
}
