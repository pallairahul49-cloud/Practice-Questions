package com.demo.practiceQuestions;

import java.util.HashMap;

//[7:48 PM] Joseph, Harry
//Hello world! hello everyone. This is a test. Just a test


public class Question1 {

    public static void main(String[] args) {
        String str = "Hello world! hello everyone. This is a test. Just a test";

        // Convert the string to lowercase and split it into words
        String[] words = str.toLowerCase().split("\\W+");

        HashMap<String, Integer> hm = new HashMap<>();

        // Populate the HashMap with word counts
        for (String word : words) {
            hm.put(word, hm.getOrDefault(word, 0) + 1);
        }
        
        // Find and print the first repeating word
        for (String word : words) {
            if (hm.get(word) > 1) {
                System.out.println(word);
                break; // Stop after finding the first repeating word
            }
        }
    }
}
