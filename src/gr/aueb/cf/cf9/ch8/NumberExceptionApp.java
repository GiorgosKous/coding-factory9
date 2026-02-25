package gr.aueb.cf.cf9.ch8;

import java.util.Scanner;

/**
 * Το {@link NumberFormatException} συμβαίνει όταν
 * απτυχγάνει η {@link Integer#parseInt(String)}.
 */
public class NumberExceptionApp {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String inputStr = "";
        int num = 0;

        System.out.println("Please enter a number: ");
        // inputStr = scanner.nextLine();
        while(!isInteger(inputStr = scanner.nextLine())) {   // όσο δεν είναι ακέραιος μπες στο loop
            System.out.println("Οι χαρακτήρες είναι μη αποδεκτοί");
        }
        num = Integer.parseInt(inputStr);
        System.out.println("The number is: " + num);
    }

    public static boolean isInteger(String s) {
        return s.matches("-?[0-9]+"); // Validation
    }
}
