package gr.aueb.cf.cf9.ch3;

/**
 * Δίνουμε αρχική τιμή, τελική τιμη και βήμα αύξησης
 * και υπολογίζει το πλήθος των επαναλήψεων
 */

import java.util.Scanner;

public class GenericWhileApp {

    public static void main(String[] args) {
        int i = 1;
        int endVal = 10;

        while (i <= endVal) {
            System.out.println("i = " + i);
            i++;
        }

        System.out.println("Loops : " + (i - 1));
    }
}
