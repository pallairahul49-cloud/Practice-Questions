package com.demo.practiceQuestions;

import java.util.Arrays;
import java.util.List;

public class LongestString {
	
	public static void main(String[] args) {
		List<String> words = Arrays.asList("apple","kiwi","mango");
		int longStrLength = words.stream().mapToInt(String::length).max().orElse(0);
		System.out.println(longStrLength);
	}

}
