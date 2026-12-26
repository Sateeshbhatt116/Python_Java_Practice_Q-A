import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] on = new boolean[101]; // index 1..100, all off initially

        for (int b : bulbs) {
            on[b] = !on[b];
        }

        List<Integer> result = new ArrayList<>();
        for (int i = 1; i <= 100; i++) {
            if (on[i]) {
                result.add(i);
            }
        }

        return result;
    }
}