// Last updated: 12/22/2026, 2:37:36 PM
class Solution {
    public boolean isValid(String s) {
        Deque <Character> st = new ArrayDeque<>();
        for(char c : s.toCharArray()) {
            if(c == '(' || c == '[' || c == '{') {
                st.push(c);
            }
            else {
                if(st.isEmpty()) {
                    return false;
                }
                char t = st.pop();
                if(c == ')' && t != '(') {
                    return false;
                }
                if(c == ']' && t != '[') {
                    return false;
                }
                if(c == '}' && t != '{') {
                    return false;
                }
            }
        }
        return st.isEmpty();
    }
}