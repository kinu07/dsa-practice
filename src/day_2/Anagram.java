package day_2;

public class Anagram {
	
	public static boolean checkAnagram(String a, String b) {
		
		int [] alpha = new int[26];
		
		for(int i =0; i<a.length();i++) {
			alpha[a.charAt(i)-'a']++;
			
		}
		for(int j=0; j<b.length();j++) {
			alpha[b.charAt(j)-'a']--;
			if(alpha[b.charAt(j)-'a']<0) {
				return false;
			}
		}
		return true;
	}
	
	public static void main (String [] args) {
		String input1 = "silent";
		String input2 = "listen";
		
		Anagram a = new Anagram();
		System.out.println(a.checkAnagram(input1, input2));
		
		
	}
}

