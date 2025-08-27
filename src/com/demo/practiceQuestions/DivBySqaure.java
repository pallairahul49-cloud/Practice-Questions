package com.demo.practiceQuestions;

//

public class DivBySqaure {

    public static void main(String[] args) {
        
        int arr[] = {2, 4, 6, 8, 2, 10, 4, 12, 6};
        
        for(int i = 0; i < arr.length; i++) {
            if(arr[i] % 3 == 0) {
                arr[i] =arr[i]*arr[i]; // replace with the square of the index
            }
        }
        
        // Print the modified array
        for(int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
