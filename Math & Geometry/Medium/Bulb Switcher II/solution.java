import java.util.HashSet;
import java.util.Set;

class Solution {
    public int flipLights(int n, int presses) {
        int m = Math.min(n, 6); // button patterns repeat every 6 bulbs
        Set<Integer> states = new HashSet<>();

        for (int mask = 0; mask < 16; mask++) {
            int bits = Integer.bitCount(mask);
            if (bits > presses || (presses - bits) % 2 != 0) continue;

            int state = 0;
            for (int i = 1; i <= m; i++) {
                int on = 1;
                if ((mask & 1) != 0) on ^= 1;                  // button 1: all bulbs
                if ((mask & 2) != 0 && i % 2 == 0) on ^= 1;    // button 2: even labels
                if ((mask & 4) != 0 && i % 2 == 1) on ^= 1;    // button 3: odd labels
                if ((mask & 8) != 0 && i % 3 == 1) on ^= 1;    // button 4: 3k + 1 labels
                state = state * 2 + on;
            }
            states.add(state);
        }

        return states.size();
    }
}