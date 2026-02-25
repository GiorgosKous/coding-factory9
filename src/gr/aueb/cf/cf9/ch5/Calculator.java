package gr.aueb.cf.cf9.ch5;

import java.util.Scanner;

public class Calculator {

    public static void main(String[] args) {
        menu();
    }

    public static void menu() {
        // Δημιουργία scanner τοπικά στην menu
        Scanner scanner = new Scanner(System.in);
        int choice = 0;
        int result = 0;

        while (true) {
            System.out.println("\nΔιαλέξτε μία απο τις παρακάτω πράξεις: ");
            System.out.println("1.Πρόσθεση");
            System.out.println("2.Αφαίρεση");
            System.out.println("3.Πολλαπλασιασμός");
            System.out.println("4.Διαίρεση");
            System.out.println("5.Έξοδος");

            choice = scanner.nextInt();

            if (choice == 5) {
                System.out.println("Exit...");
                break;
            }

            // Καλούμε την act και τυπώνουμε το αποτέλεσμα
            result = act(choice);
            System.out.println("Το αποτέλεσμα είναι: " + result);
        }
        // Κλείνουμε τον scanner μόνο στο τέλος της menu, όταν τελειώσει όλο το πρόγραμμα
        scanner.close();
    }

    public static int act(int result) {
        // Δημιουργία ΝΕΟΥ scanner τοπικά στην act
        Scanner scanner = new Scanner(System.in);
        int num1 = 0;
        int num2 = 0;

        System.out.println("Εισάγετε δύο αριθμούς: ");
        num1 = scanner.nextInt();
        num2 = scanner.nextInt();

        // Εδώ ΔΕΝ κλείνουμε τον scanner (scanner.close()),
        // γιατί θα κλείσει το System.in και η menu() θα βγάλει σφάλμα στο επόμενο loop.

        switch (result) {
            case 1: return num1 + num2;
            case 2: return num1 - num2;
            case 3: return num1 * num2;
            case 4: return (num2 != 0) ? num1 / num2 : 0;
            default: return 0;
        }
    }
}