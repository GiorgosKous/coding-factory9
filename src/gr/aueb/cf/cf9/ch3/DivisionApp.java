package gr.aueb.cf.cf9.ch3;

import java.util.Scanner;

/**
 * Ο χρήστης εισάγει δύο τιμές , αριθμητή και
 * παρανομαστή και το πρόγραμμα υπολογίζει το
 * πηλίκο, επαναληπτικά
 *
 * Αν ο αριθμητής είναι 0 τότε το πρόγραμμα διακόπτεται.
 * Αν ο παρανομαστής ειναι 0, τοτε η διαδικασία επαναλαμβάνεται.
 */

public class DivisionApp {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int numerator = 0;
        int denominator = 0;
        double result = 0;


        while (true) {
            System.out.println("Enter numenator: ");
            numerator = scanner.nextInt();

            if (numerator == 0) {
                System.out.println("Numenator is 0. Exiting... ");
                break;
            }

            System.out.println("Enter denominator: ");
            denominator = scanner.nextInt();

            if (denominator == 0) {
                System.out.println("Can not dived by zero.");
                continue;
            }

            result = (double) numerator / denominator;
            System.out.printf("%d / %d = %.2f ", numerator, denominator, result);
            break;
        }
    }
}
