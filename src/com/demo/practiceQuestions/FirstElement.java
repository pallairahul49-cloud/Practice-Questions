package com.demo.practiceQuestions;

import java.util.Arrays;
import java.util.List;

public class FirstElement {
	public static void main(String[] args) {
		 List<String> words = Arrays.asList("apple","kiwi");
		 words.stream().findFirst().ifPresent(System.out::println);
	}

}
