package com.demo.practiceQuestions;

import java.util.Arrays;

public class StarPerformer {

    public static void main(String[] args) {
        // Example input
        int[] array = {1,2,3,4,5,6,7};
        
        // Print original array
        System.out.println("Original Array: " + Arrays.toString(array));
        
        // Rearrange the array
        rearrangeArray(array);
        
        // Print rearranged array
        System.out.println("Rearranged Array: " + Arrays.toString(array));
    }
    
    public static void rearrangeArray(int[] array) {
        // Sort the array to facilitate rearrangement
        Arrays.sort(array);
        
        int n = array.length;
        int[] result = new int[n];
        
        // Index for placing elements at even indices
        int evenIndex = 0;
        // Index for placing elements at odd indices
        int oddIndex = (n % 2 == 0) ? (n / 2) : (n / 2 + 1);
        
        // Rearranging the elements
        for (int i = 0; i < n; i++) {
            if (i % 2 == 0) {
                // Place element at an even index
                result[evenIndex] = array[i];
                evenIndex += 1;
            } else {
                // Place element at an odd index
                result[oddIndex] = array[i];
                oddIndex += 1;
            }
        }
        
        // Copy result back to the original array
        System.arraycopy(result, 0, array, 0, n);
    }
}
