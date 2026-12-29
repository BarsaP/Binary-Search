package com.nt;

public class BS_OnReverseOrderArray {
	public static void main(String[] args) {
		int[] sortedArray = {20, 17, 15, 14, 13, 12, 10, 9, 8, 4};
		int element = 4;
		System.out.println(findElement(sortedArray, element));
	}
	public static int findElement(int[] arr, int element) {
		int start = 0;
		int end = arr.length -1;
		while(start <= end) {
		int mid = start + (end - start)/2;
		
		if(arr[mid] == element) {
			return mid;
		}else if (element < arr[mid]) {
			start = mid + 1;
		} else {
			end = mid  -1;
		}
		
		}
		return -1;	
	}

}
