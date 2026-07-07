package com.dsa.Search;

public class LinearSearch {

	public static void main(String[] args) {
		int nums[] = { 2, 4, 6, 8, 9, 11 };
		int target = 9;
		int result = linearSearch(nums, target);

		if (result != -1)
			System.out.println("Element found at Index : " + result);
		else
			System.out.println("Element not found ");
	}

	public static int linearSearch(int[] nums, int target) {
		for (int i = 0; i < nums.length; i++) {
			if (nums[i] == target)
				return i;
		}
		return -1;

	}

}
