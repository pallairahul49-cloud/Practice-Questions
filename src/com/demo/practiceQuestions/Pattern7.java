package com.demo.practiceQuestions;

//1
//23
//456
//7890

public class Pattern7 {

	 public static void main(String[] args) {
		 int s=1;
	    
	        for(int i=1;i<=4;i++) {
	        	for(int j=0;j<i;j++) {
	        		System.out.print(s++);
	        	}
	        	
	        	System.out.println();
	        }
	    }
}
