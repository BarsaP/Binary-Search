package com.nt;
/*
 * Find position of an element in a sorted array of infinite numbers
 * */
public class FindPositionOfAnElm_inSortedArray {
	public static void main(String[] args) {
		
		int[] arr = {3, 5, 7, 9, 10, 90, 100, 130, 140, 160, 170};
		int k =10;
		System.out.println(findPosition(arr, k));
	}
	
	// Using recursive binary search
	public static int findPosition(int[] arr, int k) {
		int start =0;
		int end = 1;
		
		while(k > arr[end]) {
			start = end;
			end = end *2;
		}
		
		int res =bs(arr, start, end, k);
		
		return res;
	}
	
	public static int bs(int[] arr, int start, int end, int key) {
	while(start <= end) {
		int mid = start + (end - start)/2;
		
		if(arr[mid] == key) {
			return mid;
		}
		
		if(arr[mid] > key) {
			end = mid -1;
		} else {
			start = mid +1;
		}
	  }
	return -1;
	}

}
