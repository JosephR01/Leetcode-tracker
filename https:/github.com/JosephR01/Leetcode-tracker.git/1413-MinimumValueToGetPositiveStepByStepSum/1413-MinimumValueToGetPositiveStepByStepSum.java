// Last updated: 12/22/2026, 2:28:42 PM
class Solution {
    public int minStartValue(int[] nums) {
        int mn = nums[0], n = nums.length;
        for (int i = 1; i < n; i++) {
            nums[i] += nums[i - 1];
            mn = Math.min(mn, nums[i]);
        }
        if (mn >= 0) return 1;
        return -mn + 1;
    }
}