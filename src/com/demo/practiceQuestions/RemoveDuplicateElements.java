package com.demo.practiceQuestions;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class RemoveDuplicateElements {
	public static void main(String[] args) {
		List<String> words = Arrays.asList("apple","kiwi","kiwi");
		List<String> unqwords = words.stream().distinct().collect(Collectors.toList());
		System.out.println(unqwords);
	}

}
