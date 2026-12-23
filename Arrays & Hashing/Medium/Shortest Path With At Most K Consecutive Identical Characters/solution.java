
class Solution {
    public int shortestPath(int n, int[][] edges, String labels, int k) {
        int m = edges.length;

        // adjacency list stored in arrays
        int[] head = new int[n];
        int[] next = new int[m];
        int[] to = new int[m];
        int[] wt = new int[m];
        Arrays.fill(head, -1);
        for (int i = 0; i < m; i++) {
            int u = edges[i][0];
            to[i] = edges[i][1];
            wt[i] = edges[i][2];
            next[i] = head[u];
            head[u] = i;
        }

        char[] c = labels.toCharArray();
        int stride = k + 1;                       // run lengths 1..k
        long M = (long) n * stride;               // number of state ids
        long INF = Long.MAX_VALUE / 4;

        long[] dist = new long[(int) M];
        Arrays.fill(dist, INF);

        // heap entry = distance * M + stateId
        PriorityQueue<Long> pq = new PriorityQueue<>();
        int startState = 0 * stride + 1;          // node 0, run 1
        dist[startState] = 0;
        pq.offer((long) startState);

        while (!pq.isEmpty()) {
            long cur = pq.poll();
            long d = cur / M;
            int state = (int) (cur % M);
            if (d > dist[state]) continue;        // stale entry

            int u = state / stride;
            int run = state % stride;
            if (u == n - 1) return (int) d;

            for (int e = head[u]; e != -1; e = next[e]) {
                int v = to[e];
                int newRun = (c[v] == c[u]) ? run + 1 : 1;
                if (newRun > k) continue;

                long nd = d + wt[e];
                int ns = v * stride + newRun;
                if (nd < dist[ns]) {
                    dist[ns] = nd;
                    pq.offer(nd * M + ns);
                }
            }
        }

        return -1;
    }
}