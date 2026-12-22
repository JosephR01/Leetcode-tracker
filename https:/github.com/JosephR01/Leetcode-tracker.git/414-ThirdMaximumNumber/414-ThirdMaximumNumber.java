// Last updated: 12/22/2026, 2:32:50 PM
class Solution {
    public int thirdMax(int[] nums) {
        long first = Long.MIN_VALUE; //long because int overflow
        long second = Long.MIN_VALUE;
        long third = Long.MIN_VALUE;

        for (int num : nums) {
            if (num > first) {
                third = second;
                second = first; 
                first = num; // !!!
            } else if (first > num && num > second) {
                third = second;
                second = num; // !!!
            } else if (second > num && num > third) {
                third = num; // !!!
            }
        }

        //cast required
        return third != Long.MIN_VALUE ? (int) third : (int) first;
    }
}