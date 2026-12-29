package com.nt;

public class NumberOfTimes_SortedArrayRotated {
	public static void main(String[] args) {
		int[] arr = {11, 12, 15, 18, 2, 5, 6, 8};
		//int[] arr = {5, 6, 8, 11, 12, 15, 18, 2};
		//int[] arr = {2, 5, 6, 8, 11, 12, 15, 18};
		
		int minIndex = findNoOfRotate(arr);
		
		int rotations = (arr.length - minIndex) % arr.length;
		System.out.println("Number of rotation = " + rotations);
	}
	
	public static int findNoOfRotate(int[] arr) {
		int start =0;
		int N = arr.length;
		int end = arr.length -1;
		while(start < end) {
			int mid = start + (end -start)/2;
			
//			int next = (mid +1)%N;
//			int prev = (mid +N -1)%N;
//			if(arr[mid] <= arr[next] && arr[mid] <= arr[prev]) {
//				return mid;
//			}
			
//			if(arr[start] <= arr[mid]) {
//				start = mid +1;
//			} else if(arr[mid] <= arr[end]) {
//				end = mid -1;
//			}
			
			if(arr[mid] > arr[end]) {
				start = mid +1;
			}else {
				end = mid;
			}
		}
		return start;
	}

}
