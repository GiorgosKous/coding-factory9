package gr.aueb.cf.cf9.ch3;

import java.util.Scanner;

/**
 * Count the number of iterations.
 * When the user inserts -1,
 * the wile - do loop will stop.
 */
public class IterationsAppCount {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int num = 0;
        int iteration = 0;

        System.out.println("Please enter a number: ");
        num = scanner.nextInt();

        while (num != -1) {
            iteration++;
            System.out.println("Please enter a number: ");
            num = scanner.nextInt();
        }

        System.out.println("The count of iteration is : " + iteration);

    }
}
