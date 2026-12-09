class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean[][] ok = new boolean[128][128];
        for (char[] m : mappings) {
            ok[m[0]][m[1]] = true; // sub's character m[0] may become m[1]
        }

        int n = s.length();
        int m = sub.length();

        for (int i = 0; i + m <= n; i++) {
            boolean match = true;
            for (int j = 0; j < m; j++) {
                char fromS = s.charAt(i + j);
                char fromSub = sub.charAt(j);
                if (fromS != fromSub && !ok[fromSub][fromS]) {
                    match = false;
                    break;
                }
            }
            if (match) return true;
        }

        return false;
    }
}