package day_2;

public class MaxSumSubArrayBrute {

    public static int maxSubArray(int[] nums, int k) {
        int maxSum = Integer.MIN_VALUE;

        for (int i = 0; i <= nums.length - k; i++) {
            int currentSum = 0;

            for (int j = i; j < i + k; j++) {
                currentSum += nums[j];
            }

            maxSum = Math.max(maxSum, currentSum);
        }
        return maxSum;
    }

    public static void main(String[] args) {
        int[] nums = {2, 1, 5, 1, 3, 2};
        int k = 3;
        System.out.println(maxSubArray(nums, k)); // Output: 9
    }
//}
//**********************************************************

// sliding window
//public class MaxSumSubArraySlidingWindow {

    public static int maxSubArray1(int[] nums, int k) {
        int windowSum = 0;
        int maxSum = 0;

        // Step 1: Sum of first window
        for (int i = 0; i < k; i++) {
            windowSum += nums[i];
        }
        // first we will calculate the first 3 elements in an array and fix it.
        // ex : arr[2,1,5].
        maxSum = windowSum;

        // Step 2: Slide the window
        for (int i = k; i < nums.length; i++) {
            windowSum = windowSum + nums[i] - nums[i - k];
            maxSum = Math.max(maxSum, windowSum);
        }
     // here we will add the next element to the window and remove the first element in the window
    	// example [2, 1, 5] → +1 -2
    	 //  [1, 5, 1] → +3 -1
    	   //   [5, 1, 3] → +2 -5

        return maxSum;
    }

    public static void main1(String[] args) {
        int[] nums = {2, 1, 5, 1, 3, 2};
        int k = 3;
        System.out.println(maxSubArray(nums, k)); // Output: 9
    }
}
