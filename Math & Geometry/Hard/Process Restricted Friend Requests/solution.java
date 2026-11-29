class Solution {
    private int[] parent;

    private int find(int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]]; // path compression
            x = parent[x];
        }
        return x;
    }

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        parent = new int[n];
        for (int i = 0; i < n; i++) parent[i] = i;

        boolean[] result = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {
            int pu = find(requests[i][0]);
            int pv = find(requests[i][1]);

            if (pu == pv) {
                result[i] = true;
                continue;
            }

            boolean ok = true;
            for (int[] r : restrictions) {
                int rx = find(r[0]);
                int ry = find(r[1]);
                if ((rx == pu && ry == pv) || (rx == pv && ry == pu)) {
                    ok = false;
                    break;
                }
            }

            if (ok) {
                parent[pu] = pv;
                result[i] = true;
            }
        }

        return result;
    }
}