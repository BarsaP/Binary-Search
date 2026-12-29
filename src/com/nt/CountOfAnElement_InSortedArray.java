package com.nt;

public class CountOfAnElement_InSortedArray {
	public static void main(String[] args) {
		int[] arr = {2, 4, 10, 10, 10, 18, 20, 20};
		int element = 20;
		
		//Linear search
//		int count =0;
//		for(int i=0; i<arr.length; i++) {
//			if(arr[i]==element) {
//				count++;
//			}
//		}
//		System.out.println("Count of "+ element+ " = "+ count);
		int first = firstOccurence(arr, element);
		int last = lastOccurance(arr, element);
		System.out.println("Count of "+ element+ " = "+ ((last-first)+1));
	}
	
	public static int firstOccurence(int[] arr, int element) {
		int res =-1;
		int start =0;
		int end = arr.length -1;
		while(start <= end) {
			int mid = start + (end - start)/2;
			if(element == arr[mid]) {
				res = mid;
				end = mid -1;
			}else if(element > arr[mid]) {
				start = mid +1;
			}else {
				end = mid -1;
			}
		}
		return res;
	}
	public static int lastOccurance(int[] arr, int element) {
		int res =-1;
		int start =0;
		int end = arr.length -1;
		while(start <= end) {
			int mid = start + (end - start)/2;
			if(element == arr[mid]) {
				res = mid;
				start = mid +1;
			}else if(element > arr[mid]) {
				start = mid +1;
			}else {
				end = mid -1;
			}
		}
		return res;
	}
	

}
