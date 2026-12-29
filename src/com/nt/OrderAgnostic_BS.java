package com.nt;

public class OrderAgnostic_BS {
	public static void main(String[] args) {
		int[] arr = {20, 18, 15, 12, 9, 5, 2};
		int target = 9;
		System.out.println(findElementBS(arr, target));
	}
	
	public static int findElementBS(int[] arr, int target) {
		int start =0;
		int end = arr.length -1;
		boolean isAscending = arr[start] < arr[end];
		while(start <= end) {
			int mid = start + (end-start)/2;
			if(arr[mid]==target) {
				return mid;
			} 
			if(isAscending) {
				
				if(target < arr[mid]) {
					end = mid -1;
				} else {
					start = mid +1;
				}
			}else {
				if(target < arr[mid]) {
					start = mid +1;
				} else {
					end = mid -1;
				}
			}
		}
		return -1;
	}

}
