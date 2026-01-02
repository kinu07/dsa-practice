package day_2;

import java.util.HashSet;

public class LongestSubstring {
	
	public static int longestSubStringCountWithoutRepeating(String name) {
		HashSet<String> finalAns = new HashSet<>();
		String [] chars = name.split("");
		for(String a : chars) {
			if(!finalAns.add(a)) {
				return 0;
				
			}
		}
		
		return 1;
	}
	
	public static void main(String [] args) {
		
	}

}
