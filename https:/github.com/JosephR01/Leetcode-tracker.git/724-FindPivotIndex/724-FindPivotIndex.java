// Last updated: 12/22/2026, 2:31:09 PM
class Solution {
    public int pivotIndex(int[] nums) {
        int sum = 0;
        for (int k = 0; k < nums.length; k++) sum += nums[k];
        int sum2 = 0;
        sum -= nums[0];
        if (sum == sum2) return 0;
        for (int i = 0; i < nums.length - 1; i++) {
            sum2 += nums[i];
            sum -= nums[i + 1];
            if (sum == sum2) return i + 1;
        }
        return -1;
    }
}