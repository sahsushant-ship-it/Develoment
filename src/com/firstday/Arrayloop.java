package com.firstday;

public class Arrayloop {
	public static void main(String[] args) {
//		int num = 10;
		int[] arr = {11,22,33,44,55,66,77};
//		for(int i = 0; i<=num;i++) {
		for (int i = 0; i<arr.length;i++) {
			for(int j = 0; j<=i;j++) {
			System.out.print(arr[j] + " ");
		}
			System.out.println();
	}
	}
}
