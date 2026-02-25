package gr.aueb.cf.cf9.ch3;

import java.util.Scanner;

/**
 * Claculates the power of a number, a^n.
 * a^n = a * a * a * ... * a
 * (n times)
 */
public class PowerApp {
    public static void main(String[] args) {

        // Δήλωση και αρχικοποίηση
        Scanner scanner = new Scanner(System.in);
        int base = 0;
        int power = 0;
        int result = 1;
        int i = 1;

        // Είσοδος Δεδομένων
        System.out.println("Παρακαλώ εισάγετε το base και το power");
        base = scanner.nextInt();
        power = scanner.nextInt();

        // Επεξεργασία Δεδομένων - While - do
        while (i <= power) {
            result *= base; // result = result * base
            i++;
        }

        // Εκτύπωση των αποτελεσμάτων
        System.out.printf("%d ^ %d = %d\n", base, power, result);


    }
}
