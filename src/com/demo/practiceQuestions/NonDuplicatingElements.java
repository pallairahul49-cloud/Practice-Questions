package com.demo.practiceQuestions;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

public class NonDuplicatingElements {
	@SuppressWarnings({ "resource", "unlikely-arg-type" })
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number of element : ");
		int n = sc.nextInt();
		int []a = new int[n];
		
		for(int i=0;i<n;i++) {
			a[i] = sc.nextInt();
		}
		
		System.out.println("Print array elements : ");
		for(int i:a) {
			System.out.println(i);
		}
		
		HashMap<Integer,Integer> hm = new HashMap<>();
		
		for(int i=0;i<n;i++) {
			hm.put(a[i],hm.getOrDefault(a[i], 0) +1);
		}
		
//		Create HashSet for storing unique elements and duplicate value
		
		HashSet<Integer> uniqueElements = new HashSet<>();
		Set<Integer> duplicateValues = new HashSet<>();
		
		for(Map.Entry<Integer,Integer> mp:hm.entrySet()) {
			if(mp.getValue()==1) {
				uniqueElements.add(mp.getKey());
			}
			else {
				duplicateValues.add(mp.getKey());
			}
		}
		
//		remove duplicates from unique
		uniqueElements.remove(duplicateValues);
		
		System.out.println("Print Unique Elements");
		
		for(Integer e:uniqueElements) {
			System.out.println(e);
			
		}
		
	}

}
