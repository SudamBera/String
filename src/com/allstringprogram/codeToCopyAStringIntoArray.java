package com.allstringprogram;

public class codeToCopyAStringIntoArray {

	public static void main(String[] args) {

		// 1st method

		String str = "Hello, World!";
		char[] charArray = str.toCharArray();
 		System.out.println(charArray);
		System.out.println();
		
		// 2nd Method
		
 		String str1 = "Hello, Hi!";
		char[] charArray1 = new char[str1.length()];
		str1.getChars(0, str1.length(), charArray1, 0);
		System.out.println(charArray1);
	}

}
