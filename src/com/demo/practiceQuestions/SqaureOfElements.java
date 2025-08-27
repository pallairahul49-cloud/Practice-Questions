package com.demo.practiceQuestions;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class SqaureOfElements {
	public static void main(String[] args) {
		List<Integer> num = Arrays.asList(1,2,3);
		List<Integer> s2num = num.stream().map(n->n*n).collect(Collectors.toList());
		System.out.println(s2num);
	}


}
