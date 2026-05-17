package com.allstringprogram;

public class count_Char_Num_Space {
	
	public static void main(String[] args) {
		
	

	String s = "sudam123 bera567";
	
	int space=0, chara=0, digit=0;
	
	for (int i = 0; i < s.length(); i++) {
		
		 if(Character.isDigit(s.charAt(i))) {
			 
			 digit++;
		 }else if(Character.isWhitespace(s.charAt(i))) {
			 
			 space++;
			 
		 }else {
			 chara++;
		 }
		
	}
	
	System.out.println("digit:"+digit);
	System.out.println("space:"+space);
	System.out.println("chara:"+chara);
	
	}
}
