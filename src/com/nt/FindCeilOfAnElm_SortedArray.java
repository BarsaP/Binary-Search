package com.nt;

public class FindCeilOfAnElm_SortedArray {
	public static void main(String[] args) {
		
		int[] arr = {1, 2, 8, 10, 10, 12, 19};
		int x = 5;
		System.out.println(findCeil(arr, x));
	}
	
	public static int findCeil(int[] arr, int k) {
		int start = 0;
		int end = arr.length -1;
		int res =0;
		for(int i=0; i<= arr.length; i++) {
			int mid = start + (end - start)/2;
			
			if(arr[mid] == k) {
				return mid;
			} else if(arr[mid] < k) {
				start = mid +1;
			}else {
				res = mid;
				end = mid -1;
			}
			
		}
		return res;
	}

}
