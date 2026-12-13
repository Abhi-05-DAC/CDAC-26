package JavaPractice;

import java.util.Scanner;

public class MissingNumber {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Array Size:");
        int size = sc.nextInt();

        int arr[] = new int[size];

        System.out.println("Enter Array Elements:");

        int sum = 0;

        for (int i = 0; i < size; i++) {

            arr[i] = sc.nextInt();

            sum = sum + arr[i];

        }

        int n = size + 1;

        int total = n * (n + 1) / 2;

        int missing = total - sum;

        System.out.println("Missing Number: " + missing);

        sc.close();
    }
}