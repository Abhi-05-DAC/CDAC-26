package JavaPractice;

import java.util.Scanner;

public class Palindrome {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the String : ");
		String str = sc.nextLine();
		
		String rev = "";
		
		for(int i = str.length() -1; i>=0 ; i--) {
			rev = rev + str.charAt(i);
		}
		
		if(str.compareTo(rev) == 0) {
			  System.out.println("String is Palindrome");
		}
		else {
			System.out.println("String is Not Palindrome");
		}
		
		sc.close();
	}

}
