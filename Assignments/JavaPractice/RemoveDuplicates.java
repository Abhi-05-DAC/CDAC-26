package JavaPractice;

import java.util.Scanner;

public class RemoveDuplicates {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Array Size:");
        int n = sc.nextInt();

        int arr[] = new int[n];

        System.out.println("Enter Array Elements:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int temp[] = new int[n];
        int count = 0;

        for (int i = 0; i < n; i++) {

            boolean found = false;

            for (int j = 0; j < count; j++) {

                if (arr[i] == temp[j]) {

                    found = true;
                    break;

                }
            }

            if (found == false) {

                temp[count] = arr[i];
                count++;

            }
        }

        System.out.println("Array After Removing Duplicates:");

        for (int i = 0; i < count; i++) {

            System.out.print(temp[i] + " ");

        }

        sc.close();
    }
}