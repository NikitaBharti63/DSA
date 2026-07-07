package com.dsa.Search;

public class BinaryRecursive {

	public static void main(String[] args) {
		int nums[] = {1,2,3,4,5,6,7,8,9,10,11};
		int target = 3 ;
		int result = BinarySearch(nums, target, 0, nums.length-1);

		if (result != -1)
			System.out.println("Element found at Index : " + result);
		else
			System.out.println("Element not found ");
	}

	public static int BinarySearch(int[] nums, int target, int left, int right) {
		if (left <= right) {
			int mid = (left + right) / 2;
			if (nums[mid] == target) {
				return mid;
			} 
			else if (nums[mid] < target) {
				return BinarySearch(nums, target, mid+1, right);
			} 
			else
				return BinarySearch(nums, target, left, mid-1);
		}
		return -1;
	}

}
