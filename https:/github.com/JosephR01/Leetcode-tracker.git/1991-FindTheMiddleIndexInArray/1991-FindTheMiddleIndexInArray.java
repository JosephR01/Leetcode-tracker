// Last updated: 12/22/2026, 2:27:56 PM
class Solution {
    public int findMiddleIndex(int[] nums) {
        int totalSum = 0;

        for(int n : nums){
            totalSum += n;
        }

        int leftSum = 0;

        for(int i = 0; i < nums.length; i++){
            leftSum += nums[i];
            if(totalSum - leftSum == leftSum - nums[i])
            return i;
        }
        return -1;
    }
}