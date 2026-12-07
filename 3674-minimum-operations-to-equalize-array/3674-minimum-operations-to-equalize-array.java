class Solution {
    public int minOperations(int[] nums) {
        int and = nums[0];
        boolean same = true;

        for (int i = 1; i < nums.length; i++) {
            and &= nums[i];

            if (nums[i] != nums[0]) {
                same = false;
            }
        }

        return same ? 0 : 1;
    }
}