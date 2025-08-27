package com.demo.practiceQuestions;

import java.util.HashSet;

public class KDifference {
	
	 public static int[] findFirstPair(int[] arr, int K) {
	        HashSet<Integer> seen = new HashSet<>();

	        for (int num : arr) {
	            // Check if num + K exists in the set
	            if (seen.contains(num + K)) {
	                return new int[] { num, num + K };
	            }
	            // Check if num - K exists in the set
	            if (seen.contains(num - K)) {
	                return new int[] { num - K, num };
	            }
	            // Add the current number to the set
	            seen.add(num);
	        }

	        // Return an empty array if no such pair is found
	        return new int[0];
	    }

	    public static void main(String[] args) {
	        int[] arr = { 1, 5, 3, 4, 2 };
	        int K = 2;

	        int[] result = findFirstPair(arr, K);
	        if (result.length == 0) {
	            System.out.println("No pair found.");
	        } else {
	            System.out.println("First pair with difference " + K + ": (" + result[0] + ", " + result[1] + ")");
	        }
	    }

}
