package com.demo.practiceQuestions;

import java.util.HashMap;
import java.util.Map;

public class DuplicateWordCount {
	public static void main(String[] args) {
		String [] arr = {"apple", "banana" ,"apple" ,"orange" ,"banana" ,"apple"};
		
		HashMap<String,Integer> hm = new HashMap<>();
		
		    for(String word:arr){
		        hm.put(word,hm.getOrDefault(word,0)+1);
		    }
		    
		    for(Map.Entry<String,Integer> mp:hm.entrySet()) {
		    	if(mp.getValue()>1) {
		    		System.out.print(mp.getKey()+" ");
		    	}
		    }
	}

}
