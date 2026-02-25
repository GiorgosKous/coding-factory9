package gr.aueb.cf.cf9.ch3;

import java.util.Scanner;

/**
 * Υπολογίζει το απόλυτο ενος ακεραίου με την χρήση του τριαδικού τελεστή.
 */
public class AbsTernary {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Δήλωση και αρχικοποίηση μεταβλητών
        int num = 0;
        int abs = 0;

        // Είσοδος Δεδομένων
        System.out.println("Give me a number: ");
        num = scanner.nextInt();

        // Υπολογισμός
        abs = (num >= 0) ? num : (num * -1); // ? num : -num

        // Εκτύπωση
        System.out.printf("Το απόλυτο του %d ειναι το %d\n", num, abs);
    }
}
