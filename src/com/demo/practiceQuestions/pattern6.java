package com.demo.practiceQuestions;

public class pattern6 {

	public static void main(String[] args) {
		pattern(5);

	}
	
	static void pattern(int n) {
		for(int row=1;row<=2*n;row++) {
			int totalCol=row>n?2*n-row:row;
			
			int spaces=n-totalCol;
			
			for(int s=0;s<spaces;s++) {
				System.out.print(" ");
			}
			
			for(int col=0;col<totalCol;col++) {
				System.out.print("* ");
			}
			
			System.out.println();
		}
	}

}
