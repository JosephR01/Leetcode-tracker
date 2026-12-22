// Last updated: 12/22/2026, 2:32:34 PM
class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        //[4,3,2,7,8,2,3,1] => [-4, -3, -2, -7, 8, 2, -3, -1]
        for (int num : nums) {
            int randomIndex = Math.abs(num) - 1;

            if (nums[randomIndex] > 0)  {
                nums[randomIndex] *= -1;
            }
        }

        List<Integer> answer = new ArrayList<>();
        int count = 0;
        for (int num : nums) {
            if (num > 0) answer.add(count + 1); //find index
            count++;
        }
        
        return answer;
    }
}