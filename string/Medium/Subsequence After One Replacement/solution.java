
class Solution {
    public boolean canMakeSubsequence(String s, String t) {

        int m = s.length();

        int noReplace = 0;
        int oneReplace = 0;

        for (int j = 0; j < t.length(); j++) {

            int oldNo = noReplace;
            int oldOne = oneReplace;

            // Match without replacement
            if (oldNo < m && s.charAt(oldNo) == t.charAt(j)) {
                noReplace = oldNo + 1;
            }

            // Match with at most one replacement
            if (oldOne < m && s.charAt(oldOne) == t.charAt(j)) {
                oneReplace = oldOne + 1;
            }
            else if (oldNo < m) {
                oneReplace = Math.max(oneReplace, oldNo + 1);
            }
        }

        return oneReplace == m;
    }
}
