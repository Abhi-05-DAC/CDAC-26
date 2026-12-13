package JavaPractice;

import java.util.Scanner;

public class DecimalToBinary {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a Decimal Number:");
        int n = sc.nextInt();

        int binary = 0;
        int rem;
        int place = 1;

        while (n > 0) {

            rem = n % 2;

            binary = binary + (rem * place);

            n = n / 2;

            place = place * 10;

        }

        System.out.println("Binary Number: " + binary);

        sc.close();
    }
}