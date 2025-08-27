package com.demo.practiceQuestions;

import java.util.function.BiFunction;

public class BiFunction1 {
	
	public static void main(String[] args) {
		BiFunction<Integer,Integer,Integer> add = (a,b)->a+b;
		
		int result = add.apply(5,10);
		System.out.println(result);
	}

}
