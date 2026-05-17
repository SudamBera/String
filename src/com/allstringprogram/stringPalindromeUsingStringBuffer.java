package com.allstringprogram;

import java.util.Scanner;

public class stringPalindromeUsingStringBuffer {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter a String:" + " ");

		String input = sc.next();
		
		String rev = new String(new StringBuffer(input).reverse());
	
		
		if(input.equals(rev)) {
			
			System.out.println("String is palindrome");
		}else {
			System.out.println("String is not palindrome");
		}

	}

}
