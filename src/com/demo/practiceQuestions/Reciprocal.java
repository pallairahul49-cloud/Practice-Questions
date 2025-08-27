package com.demo.practiceQuestions;

public class Reciprocal{
	public static void main(String[] args) {
		int n = 4567;
		try {
			if(n==0){
				throw new ArithmeticException("Cannot find reciprocal");
			}
			double rec = 1.0 / n;
			System.out.println(rec);
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		
	}

}
