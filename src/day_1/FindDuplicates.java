package day_1;

import java.util.HashSet;
import java.util.Set;

public class FindDuplicates {
	static boolean findDup(int [] arr) {
		Set<Integer> s = new HashSet<>();
		for(int a : arr) {
			s.add(a);
		}if(s.size()==arr.length) {
			return false;	
			
//			 if (!set.add(num)) {  // add() returns false if element already exists
//		            return true;
//		        }
		}
		return true;
	}
	
	
	public static void main(String args[]) {
		int [] arr = {1,2,3,1};
		boolean result = findDup(arr);
		System.out.println(result);
		
	}
	

}
