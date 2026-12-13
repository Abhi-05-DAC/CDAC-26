package JavaPractice;

import java.util.Scanner;

public class Armstrong {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a Number:");
        int n = sc.nextInt();

        int temp = n;
        int sum = 0;

        while (temp > 0) {

            int rem = temp % 10;

            sum = sum + (rem * rem * rem);

            temp = temp / 10;

        }

        if (sum == n) {

            System.out.println(n + " is an Armstrong Number");

        } else {

            System.out.println(n + " is Not an Armstrong Number");

        }

        sc.close();
    }
}