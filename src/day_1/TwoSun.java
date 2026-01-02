package day_1;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
public class TwoSun {
	
	public static void main(String args[]) {
		TwoSun a = new TwoSun();
		int[] b = {23,5,56,6,7,7,88,9};
		
		System.out.println(Arrays.toString(a.sum(b, 14)));
	}
	
	public int[] sum(int [] nums, int target ) {
		HashMap<Integer, Integer> set= new HashMap<>();
		for(int i=0; i< nums.length; i++) {
			int complement = target- nums[i];
			if(set.containsKey(complement)) {
				return new int [] {set.get(complement),i};
			}
			set.put(nums[i],i);
		}throw new IllegalArgumentException("no two scan");
	
	}


}
