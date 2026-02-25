package gr.aueb.cf.cf9.ch4;

import java.util.Scanner;



/**
 * Εμφανίζουμε μενού στον χρήστη.
 * Ο χρήστης δίνει το choice.
 * Ανάλογα με το choice να δώσουμε feedback
 * στον χρήστη
 */
public class SwitchApp {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        final int EXIT = 4;
        int choice = 0;

        do {
            System.out.println("1. One-player game");
            System.out.println("2. Two-player game");
            System.out.println("3. Team game");
            System.out.println("4. EXIT");

            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("1.Start One-player game");
                    System.out.println();
                    break;
                case 2:
                    System.out.println("2.Start Two-player game");
                    System.out.println();
                    break;
                case 3:
                    System.out.println("3.Start Team game");
                    System.out.println();
                case 4:
                    System.out.println("Exit game");
                    System.out.println();
                default:
                    System.out.println("Error in choice");
                    System.out.println();
                    break;
            }
        } while (choice != EXIT);

        System.out.println("Goodbye");

    }
}
