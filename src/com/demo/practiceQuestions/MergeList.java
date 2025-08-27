package com.demo.practiceQuestions;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class MergeList {
	public static void main(String[] args) {
		List<String> list1 = Arrays.asList("apple","kiwi");
		List<String> list2 = Arrays.asList("plum","pear");
		List<String> list = Stream.concat(list1.stream(), list2.stream()).collect(Collectors.toList());
		System.out.println(list);		
	}

}
