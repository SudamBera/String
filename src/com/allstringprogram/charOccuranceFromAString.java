package com.allstringprogram;

public class charOccuranceFromAString {

	
	public static void main(String[] args) {
		String s = "sudam bera";

		char [] charactor= s.toCharArray();

		

		for (int i = 0; i < charactor.length; i++) {

			int count = 1;

			for (int j = i + 1; j < charactor.length; j++) {

				if (charactor[i]==(charactor[j])) {
					count++;
					charactor[j] =0;

				}
			}
			if(charactor[i]!=0)
				
				System.out.println(charactor[i]+"---"+count);
			}

	}
}
