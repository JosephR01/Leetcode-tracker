// Last updated: 12/22/2026, 2:27:54 PM
class Solution {
    public int countPrefixes(String[] words, String s) {
        int count = 0;

        for(String word : words){
            if(s.indexOf(word) == 0){
                count++;
            }
        }

        return count ;
    }
}