package com.firstday;

public class SumofNumbers {
	public static void main(String[] args) {
		int [] arr = {10,20,30,40};
		int total = 0;
		for(int i = 0; i < arr.length; i++) {
			total = total + arr[i];
		}
		System.out.println("sum =" +total);
	}

}
