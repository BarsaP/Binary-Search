package com.nt;

public class FindFloorOfAnElement_inSortedArray {
	
	public static void main(String[] args) {
		
		int[] arr = {1, 2, 8, 10, 10, 12, 19};
		
		int x =1;
		
		System.out.println(findFloor(arr, x));
		
		// o/p = 1(index)
	}
	
	public static int findFloor(int[] arr, int k) {
		
		int start =0;
		int end = arr.length -1;
		int res = -1;
		
		while(start <= end) {
			
			int mid = start + (end - start)/2;
			
			if(k == arr[mid]) {
				return mid;
			}
			
			if(arr[mid] < k) {
				
				res = mid;
				start = mid +1;
			} 
			else {
				end = mid -1;
			}
		}
		return res;
	}

}
