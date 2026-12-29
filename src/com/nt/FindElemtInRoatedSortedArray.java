package com.nt;

public class FindElemtInRoatedSortedArray {
	
	public static void main(String[] args) {
		
		int[] arr = {11, 12, 15, 18, 2, 5, 6, 8};
		int element = 15;
		
		System.out.println(findElement(arr, element));
	}
	
	public static int findElement(int[] arr, int ele) {
		int start = 0;
		int end = arr.length -1;
		
		while(start <= end) {
			int mid = start + (end - start) /2;
			
			if(arr[mid] == ele) {
				return mid;
			}
			
			// Left half is sorted
			if(arr[start] <= arr[mid]) {
			   if(ele >= arr[start] && ele <= arr[mid]) {
				  end = mid -1; 
			   } else {
				   start = mid + 1;
			   }
			}
			
			// Right half is sorted
			else {
				if(ele > arr[mid] && ele <= arr[end]) {
					start = mid +1;
				} else {
					end = mid -1;
				}
			}
		}
		return -1;
	}

}
