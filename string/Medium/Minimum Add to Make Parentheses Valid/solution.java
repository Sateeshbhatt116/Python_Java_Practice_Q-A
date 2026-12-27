class Solution {
    public int minAddToMakeValid(String s) {
        int open = 0;    // unmatched '(' so far
        int needed = 0;  // unmatched ')' that need an inserted '('

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '(') {
                open++;
            } else if (open > 0) {
                open--;
            } else {
                needed++;
            }
        }

        return needed + open;
    }
}