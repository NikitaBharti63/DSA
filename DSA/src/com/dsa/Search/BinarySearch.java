package com.dsa.Search;

public class BinarySearch {
	public static void main(String[] args) {
		int nums[] = { 2, 4, 6, 8, 9, 11 };
		int target = 2  ;
		int result = BinarySearch(nums, target);

		if (result != -1)
			System.out.println("Element found at Index : " + result);
		else
			System.out.println("Element not found ");
	}

	public static int BinarySearch(int[] nums, int target) {
		int left = 0;
		int right = nums.length - 1;
		while (left <= right) {
			int mid = (left + right) / 2;
			if (nums[mid] == target) {
				return mid;
			} 
			else if (nums[mid] < target) {
				left = mid + 1;
			} 
			else
				right = mid - 1;
		}
		return -1;
	}
}
