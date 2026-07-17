package com.firstday;

public class BinarySearch {

	public static void main(String[] args) {
		int[] arr = {10,20,30,40,50,60,70,80,90,100};
		int search = 70;
		int left = 0;
		int right = arr.length-1;
		
		while (left <= right) {
			int mid = (left + right)/2;
			if(search == arr[mid]) {
				System.out.println("Element found at index "+mid);
				
				break;
			}
			else if (search > arr[mid]) {
				left = mid +1;
			}
			else if (search < arr[mid] ) {
				right = mid -1;
			}
			else {
				System.out.println("elemeent not found");
			}
			
		}
		
		

	}

}
