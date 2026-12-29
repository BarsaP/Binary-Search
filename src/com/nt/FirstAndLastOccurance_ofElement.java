package com.nt;

public class FirstAndLastOccurance_ofElement {
	public static void main(String[] args) {
		int[] arr = {2, 4, 10, 10, 10, 18, 20};
		int element = 10;
		System.out.println("First occurance of "+ element + " is "+firstOccurance(arr, element));
		System.out.println("Last occurance of "+ element + " is "+lastOccurance(arr, element));
		
	}
	//Binary Search
	public static int firstOccurance(int[] arr, int element) {
		int start = 0;
		int end = arr.length -1;
		int res = -1;
		while(start <= end) {
			int mid = start + (end - start)/2;
			
			if(element == arr[mid]) {
				res = mid;
				end = mid -1;
				//return mid;
			}
			else if(element < arr[mid]) {
				end = mid -1;
			} else {
				start = mid +1;
			}
		}
		return res;
	}
	
	public static int lastOccurance(int[] arr, int element) {
		int start = 0;
		int end = arr.length -1;
		int res = -1;
		while(start <= end) {
			int mid = start + (end - start)/2;
			
			if(element == arr[mid]) {
				res = mid;
				start = mid +1;
			}
			else if(element < arr[mid]) {
				end = mid -1;
			} else {
				start = mid +1;
			}
		}
		return res;
	}

}
