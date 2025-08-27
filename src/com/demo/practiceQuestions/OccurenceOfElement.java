package com.demo.practiceQuestions;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class OccurenceOfElement {
	
	@SuppressWarnings("resource")
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
	    System.out.print("Enter the number of elements: ");
        int n = sc.nextInt();

        int[] a = new int[n];
        System.out.println("Enter " + n + " integer values:");
        
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        
        System.out.println("Array elements are:");
        for (int i = 0; i < n; i++) {
            System.out.println(a[i]+" ");
        }
		
		HashMap<Integer,Integer> hm = new HashMap<>();
		for(int i=0;i<a.length;i++) {
			if(hm.containsKey(a[i])) {
				hm.put(a[i],hm.get(a[i])+1);
				
			}
			else {
				hm.put(a[i], 1);
			}
		}	
		
		
		for(HashMap.Entry<Integer,Integer> m : hm.entrySet()) {
			System.out.println("Key: " + m.getKey() + " Value: " + m.getValue());
		}
        
//        HashSet<Integer> hs = new HashSet<>();
//        for(int i=0;i<a.length;i++) {
//        	if(hs.contains(a[i])){
//        		continue;
//        	}
//        	else
//        	{
//        		hs.add(a[i]);
//        	}
//      
//        }
//        
//        System.out.println("Unique values are : ");
//        
//        for(Integer s:hs) {
//        	System.out.print(s);
//        }
	}

}
