package com.nt;
/*
 * 
 * */
public class NextAlphabeticalElement {
	
	public static void main(String[] args) {
		
		char[] ch = {'a', 'c', 'f', 'h'};
		
		char key = 'h';
		
		System.out.println(findNext(ch, key));
	}
	
	public static int findNext(char[] ch, char c) {
		char c1 ='#';
		int start = 0;
		int end = ch.length -1;
		int res =0;
		
		while(start <= end) {
			int mid = start + (end - start) /2;
			
			if(ch[mid] <= c) {
				start = mid +1;
			}
			else {
				res = mid;
				end = mid -1;
			}
		}
		return res;
	}

}

