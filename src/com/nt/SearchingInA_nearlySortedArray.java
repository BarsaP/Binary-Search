package com.nt;

/*
 * Given a sorted integer array arr[] consisting of distinct elements, where some elements of the array are moved to either of the adjacent positions, 
 * i.e. arr[i] may be present at arr[i-1] or arr[i+1].*/
public class SearchingInA_nearlySortedArray {
	
	public static void main(String[] args) {
		
		int[] arr = {10, 3, 40, 20, 50, 80, 70};
		//int[] arr = {3, 10, 20, 40, 50, 70, 80};
		
		int target = 70;
		
		System.out.println(searchEle(arr, target));
		
		//o/p = 2
	}
	
	public static int searchEle(int[] arr, int target) {
		
		int start = 0;
		int end = arr.length -1;
		
		while(start <= end) {
			
			int mid = start + (end - start)/2;
			
			if(target == arr[mid]) {
				return mid;
			}
			if(mid + 1 <= end && target == arr[mid +1]) {
				return mid+1;
			}
			if(mid - 1 >= start && target == arr[mid -1]) {
				return mid -1;
			}
			
			if(target >= arr[mid]) {
				start = mid +2;
			} else {
				end = mid -2;
			}
		}
		return -1;
	}

}
