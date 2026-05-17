package com.allstringprogram;

import java.util.Scanner;

public class StringpalindromeNumber {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a String");
		String input = sc.next();
		String rev = "";
		for (int i = input.length() - 1; i >= 0; i--) {
 			rev = rev + input.charAt(i);
 		}
		 if(input.equals(rev)) {
		 
			  System.out.println(input+" input is palindrome");
		 }else {
			  
			 System.out.println(input+" input is not palindrome");
		 }
	}
}
