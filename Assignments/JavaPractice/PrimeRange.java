package JavaPractice;

import java.util.Scanner;

public class PrimeRange {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Starting Number:");
        int start = sc.nextInt();

        System.out.println("Enter Ending Number:");
        int end = sc.nextInt();

        System.out.println("Prime Numbers:");

        for (int i = start; i <= end; i++) {

            int count = 0;

            for (int j = 1; j <= i; j++) {

                if (i % j == 0) {

                    count++;

                }
            }

            if (count == 2) {

                System.out.print(i + " ");

            }
        }

        sc.close();
    }
}