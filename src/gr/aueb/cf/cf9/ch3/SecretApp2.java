package gr.aueb.cf.cf9.ch3;

import java.sql.SQLOutput;
import java.util.Scanner;

/**
 * Ο χρήστης προσπαθεί να μαντέψει ένα secret number επαναληπτικά.
 */
public class SecretApp2 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        final int SECRET = 42;
        int num = 0;

        while (true) {
            System.out.println("Please guess the secret number : ");
            num = scanner.nextInt();

//            if (num == SECRET) {
//                System.out.println("You guessed the secret number!");
//                break;
//            } else {
//                System.out.println("Wrong try again next time.");
//            }

            if ( num != SECRET) {
                System.out.println("Try again!");
                continue;
            }

            System.out.println("You guessed the secret number!");
            break;

        }
    }
}


