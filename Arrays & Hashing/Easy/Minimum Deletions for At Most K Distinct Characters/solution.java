import java.util.Arrays;

class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        for (char c : s.toCharArray()) {
            freq[c - 'a']++;
        }

        Arrays.sort(freq); // ascending, absent letters (0) come first

        int deletions = 0;
        for (int i = 0; i + k < 26; i++) {
            deletions += freq[i]; // everything except the k largest frequencies
        }

        return deletions;
    }
}