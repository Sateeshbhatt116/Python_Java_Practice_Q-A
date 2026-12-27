class Solution {
    public int uniquePaths(int[][] grid) {
        final int MOD = 1_000_000_007;
        int m = grid.length;
        int n = grid[0].length;

        long[][] f = new long[m][n];
        f[0][0] = 1;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1 || f[i][j] == 0) continue;

                long ways = f[i][j];

                for (int start = 0; start < 2; start++) { // 0 = right, 1 = down
                    int x = i, y = j, dir = start;

                    while (true) {
                        if (dir == 0) y++;
                        else x++;

                        if (x >= m || y >= n) break;           // left the grid: invalid

                        if (grid[x][y] == 0) {                  // landed on an empty cell
                            f[x][y] = (f[x][y] + ways) % MOD;
                            break;
                        }

                        dir ^= 1;                               // mirror: right <-> down
                    }
                }
            }
        }

        return (int) f[m - 1][n - 1];
    }
}