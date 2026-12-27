class Solution {
    public int minInsertions(String s) {
        int insertions = 0;
        int need = 0; // closing ')' still required for the currently open '('

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            if (c == '(') {
                if (need % 2 == 1) {
                    // previous '(' has only one ')', insert one to complete it
                    insertions++;
                    need--;
                }
                need += 2;
            } else {
                need--;
                if (need == -1) {
                    // ')' with nothing to match, insert a '('
                    insertions++;
                    need = 1;
                }
            }
        }

        return insertions + need;
    }
}