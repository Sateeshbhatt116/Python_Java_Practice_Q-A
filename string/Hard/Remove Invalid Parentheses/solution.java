import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

class Solution {
    private String s;
    private Set<String> result;

    public List<String> removeInvalidParentheses(String s) {
        this.s = s;
        this.result = new HashSet<>();

        int leftRem = 0, rightRem = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '(') {
                leftRem++;
            } else if (c == ')') {
                if (leftRem > 0) leftRem--;
                else rightRem++;
            }
        }

        dfs(0, 0, leftRem, rightRem, new StringBuilder());
        return new ArrayList<>(result);
    }

    private void dfs(int index, int open, int leftRem, int rightRem, StringBuilder sb) {
        if (index == s.length()) {
            if (leftRem == 0 && rightRem == 0 && open == 0) {
                result.add(sb.toString());
            }
            return;
        }

        char c = s.charAt(index);

        // option 1: remove this parenthesis
        if (c == '(' && leftRem > 0) {
            dfs(index + 1, open, leftRem - 1, rightRem, sb);
        } else if (c == ')' && rightRem > 0) {
            dfs(index + 1, open, leftRem, rightRem - 1, sb);
        }

        // option 2: keep this character
        sb.append(c);
        if (c == '(') {
            dfs(index + 1, open + 1, leftRem, rightRem, sb);
        } else if (c == ')') {
            if (open > 0) {
                dfs(index + 1, open - 1, leftRem, rightRem, sb);
            }
        } else {
            dfs(index + 1, open, leftRem, rightRem, sb);
        }
        sb.deleteCharAt(sb.length() - 1);
    }
}