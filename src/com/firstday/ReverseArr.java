package com.firstday;


import java.util.Arrays;

public class ReverseArr {
	public static void main(String[] args) {
		int [] arr = {10,20,30,40,50};
		int left =0;
		int right = arr.length-1;
		while(left<right) {
			int temp = arr[left];
			arr[left]= arr[right];
			arr[right]= temp;
			left++;
			right--;
		}
//		for(int i =0;i<arr.length;i++) {
//			System.out.print(arr[i]+" ");
//		}
		System.out.println(Arrays.toString(arr));
//			System.out.print(arr[i]+" ");
	}

}
