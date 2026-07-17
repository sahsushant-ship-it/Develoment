package com.firstday;

public class LargestNumber {
	public static void main(String[] args) {
		int [] arr = {25,10,45,15,35};
		int largest = arr[0];
		for(int i =0; i<arr.length;i++) {
			if(arr[i] > largest) {
				largest = arr[i];
			}
			System.out.println("Largest number = " +largest);
		}
	}

}
