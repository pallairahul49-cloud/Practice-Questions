package com.demo.practiceQuestions;

import java.util.*;

public class SumOfElements {
	public static void main(String[] args) {
		List<Integer> num = Arrays.asList(1,2,3,4,5);
		int sum = num.stream().mapToInt(Integer::intValue).sum();
		System.out.println(sum);
	}

}
