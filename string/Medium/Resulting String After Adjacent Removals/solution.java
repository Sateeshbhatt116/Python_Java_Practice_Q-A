class Solution {
    public String resultingString(String s) {
        StringBuilder stack = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            int top = stack.length() - 1;

            if (top >= 0 && areConsecutive(stack.charAt(top), c)) {
                stack.deleteCharAt(top); // remove the pair
            } else {
                stack.append(c);
            }
        }

        return stack.toString();
    }

    private boolean areConsecutive(char a, char b) {
        int d = Math.abs(a - b);
        return d == 1 || d == 25; // 25 covers the circular pair 'a' and 'z'
    }
}