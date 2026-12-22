// Last updated: 12/22/2026, 2:32:30 PM
class Solution {
    public boolean repeatedSubstringPattern(String s) {
        
        int size = s.length();
        
        String sFold = s.substring(1, size) + s.substring(0, size-1);
        
        return sFold.contains(s);
        
    }
}