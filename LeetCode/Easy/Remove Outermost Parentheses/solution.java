class Solution {
    public String removeOuterParentheses(String s) {
        StringBuilder sb = new StringBuilder();
        int depth = 0;

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '(') {
                if (depth > 0) sb.append(c); // not an outermost '('
                depth++;
            } else {
                depth--;
                if (depth > 0) sb.append(c); // not an outermost ')'
            }
        }

        return sb.toString();
    }
}