package com.firstday;

public class BubbleSortt {

	public static void main(String[] args) {
		int[] arr= {50,20,40,60,30};
		for(int i=0;i<arr.length;i++) {
			boolean swapped = false;
			for(int j =0;j<arr.length-1-i;j++) {
				if(arr[j]>arr[j+1]) {
					int temp = arr[j];
					arr[j]=arr[j+1];
					arr[j+1]= temp;
					swapped = true;
				}
			}
			if(!swapped) {
				break;
			}
			
			}
		System.out.println("sorted array :");
		for(int i =0; i<arr.length;i++) {
			System.out.println(arr[i] +" ");
		}

	}

}
