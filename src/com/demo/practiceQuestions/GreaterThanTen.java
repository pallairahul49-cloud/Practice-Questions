package com.demo.practiceQuestions;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class GreaterThanTen {
	
	public static void main(String[] args) {
		
		List<Integer> num = Arrays.asList(1,14,5,16);
		List<Integer> res = num.stream().filter(n->n>=10).collect(Collectors.toList());
		System.out.println(res);
	}

}
