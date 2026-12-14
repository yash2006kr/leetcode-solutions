class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int total = 0;

        // 1. Normal pyramids: apex at top (r, c), expanding downward (r + 1)
        int[][] down = new int[m][n];
        for (int r = m - 1; r >= 0; r--) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 1) {
                    if (r + 1 < m && c - 1 >= 0 && c + 1 < n) {
                        int minSub = Math.min(
                            down[r + 1][c],
                            Math.min(down[r + 1][c - 1], down[r + 1][c + 1])
                        );
                        down[r][c] = 1 + minSub;
                    } else {
                        down[r][c] = 1;
                    }
                    total += down[r][c] - 1;
                }
            }
        }

        // 2. Inverse pyramids: apex at bottom (r, c), expanding upward (r - 1)
        int[][] up = new int[m][n];
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 1) {
                    if (r - 1 >= 0 && c - 1 >= 0 && c + 1 < n) {
                        int minSub = Math.min(
                            up[r - 1][c],
                            Math.min(up[r - 1][c - 1], up[r - 1][c + 1])
                        );
                        up[r][c] = 1 + minSub;
                    } else {
                        up[r][c] = 1;
                    }
                    total += up[r][c] - 1;
                }
            }
        }

        return total;
    }
}