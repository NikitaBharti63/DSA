package com.dsa.Sorting;

import java.util.Arrays;

public class BubbleSort {

	public static void main(String[] args) {
	    int[] arr = {9,5,6,7,4,6,7,0,12};
	    System.out.println(Arrays.toString(arr));
	    
	    int n= arr.length;
	    for(int i=0; i<n-1; i++) {
	    	for(int j = 1; j<n-i; j++) {
	    		if(arr[j]<arr[j-1]) {
	    		int temp = arr[j];
	    		arr[j] = arr[j-1];
	    		arr[j-1] = temp;
	    	}
	    }
	    }
	System.out.println(Arrays.toString(arr));
}
}
