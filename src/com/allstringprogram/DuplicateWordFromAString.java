package com.allstringprogram;

public class DuplicateWordFromAString {

	public static void main(String[] args) {
		int count;

		String s = "har har mahadev har har mahadev";
		 s = s.toLowerCase();
		String word[] = s.split(" ");
		System.out.println("duplicate word in string is:" + " ");
		for (int i = 0; i < word.length; i++) {
			count = 1;
			for (int j = i + 1; j < word.length; j++) {
				if (word[i].equals(word[j])) {
 					count++;
					word[j] = " ";
				}
			}
			
			if(count>1 && word[i]!=" ") {
				
				System.out.println(word[i]);
			}
		}
	}
}
