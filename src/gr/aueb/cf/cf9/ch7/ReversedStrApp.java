package gr.aueb.cf.cf9.ch7;

public class ReversedStrApp {

    public static void main(String[] args) {
        String str = "Athens";
    }

    public static String reverse(String str) {
        StringBuilder reversed = new StringBuilder();

        for (int i = str.length() - 1; i >= 0; i--) {
            reversed.append(str.charAt(i));
        }

        return reversed.toString();
    }

    public static String reverse2(String str) {
        return new StringBuilder(str).reverse().toString();
    }

    public static String reverse3(String str) {
        String reversed = ""; // Ξεκινάμε με ένα άδειο String

        for (int i = str.length() - 1; i >= 0; i--) {
            // Κολλάμε το κάθε γράμμα στο τέλος του reversed
            reversed = reversed + str.charAt(i);
        }

        return reversed;
    }
}
