package com.demo.practiceQuestions;

import java.util.Arrays;

public class LongestCommonPrefix {
	
	public static void main(String[] args) {
        String[] strings = {"flower", "fleet", "float"};
        System.out.println(findLongestCommonPrefix(strings));
    }

    public static String findLongestCommonPrefix(String[] strs) {
//        if (strs == null || strs.length == 0) return "";
//        String prefix = strs[0];
//        for (int i = 1; i < strs.length; i++) {
//            while (strs[i].indexOf(prefix) != 0) {
//                prefix = prefix.substring(0, prefix.length() - 1);
//                if (prefix.isEmpty()) return "";
//            }
//        }
//        return prefix;
    	
    	
    	StringBuilder result=new StringBuilder();
    	
    	Arrays.sort(strs);
    	
    	char[] fe = strs[0].toCharArray();
    	char[] le = strs[strs.length-1].toCharArray();
    	
    	for(int i = 0;i<fe.length;i++) {
    		if(fe[i]!=le[i]) 
    			break;
    		result.append(fe[i]);

    	}
    	
    	return result.toString();
    }

}
