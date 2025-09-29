
package vu.hexatodecimal;

import java.util.Scanner;

public class HexaToDecimal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input: a single hex digit
        System.out.print("Enter a hexadecimal digit (0–9 or A–F): ");
        String hex = sc.nextLine().toUpperCase();

        // Check validity
        if (hex.length() != 1) {
            System.out.println("Invalid input. Enter only one character.");
            return;
        }

        char ch = hex.charAt(0);
        int decimal;

        if (ch >= '0' && ch <= '9') {
            decimal = ch - '0';  // Convert digit
        } else if (ch >= 'A' && ch <= 'F') {
            decimal = 10 + (ch - 'A');  // Convert A–F
        } else {
            System.out.println("Invalid hexadecimal digit.");
            return;
        }

        // Output
        System.out.println("The decimal value of " + ch + " is: " + decimal);
    }
}

