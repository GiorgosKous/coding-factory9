package gr.aueb.cf.cf9.ch1;

public class AddApp {

    public static void main(String[] args) {

        // Δήλωση και αρχικοποίηση μεταλητών
        int num1 = 5;
        int num2 = 10;
        int result;

        // Εντολές
        result = num1 + num2;

        // Εκτύπωση αποτελέσματος
        System.out.println("Το αποτέλεσμα ειναι: " + result);
        System.out.printf("Το άθροισμα των %d, %d είναι: %d\n", num1, num2, result);
    }
}
