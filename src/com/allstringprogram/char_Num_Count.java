package com.allstringprogram;

public class char_Num_Count {
public static void main(String[] args) {
	 String s ="aaaaabbbbccc   ddd    eee";
	 
	 char [] charArray =s.toCharArray();
	 
	
	 
	  for (int i = 0; i < charArray.length; i++) {
		  
		  int count =1;
		  
		   for (int j = i+1; j < charArray.length; j++) {
			
			   
			  if(charArray[i]==charArray[j]) {
				   
				  count++;
				  charArray[j]=0;		
			  }  
			
		}
		if(charArray[i]!=0) {
			
			System.out.println(charArray[i]+"----"+count);
		}
	}
}
}
