class Solution {
    public void rotate(int[] nums, int k) {
        int n = nums.length;
        k = k % n;
        if (k == 0) return;

        int start = 0; // Tracks the start of the unsorted subarray

        while (k > 0) {
            int remLen = n - start; // Length of the remaining subarray
            k = k % remLen;
            if (k == 0) break;

            // Swap first k elements of subarray with last k elements
            for (int i = 0; i < k; i++) {
                int temp = nums[start + i];
                nums[start + i] = nums[n - k + i];
                nums[n - k + i] = temp;
            }

            // The first k elements are now in their final positions
            start += k;
        }
    }
}
