class Solution {
    private static class DSU {
        private final int[] parent;
        private final int[] rank;

        DSU(int n) {
            parent = new int[n];
            rank = new int[n];
            for (int i = 0; i < n; i++) {
                parent[i] = i;
            }
        }

        int find(int x) {
            if (parent[x] != x) {
                parent[x] = find(parent[x]);
            }
            return parent[x];
        }

        void union(int a, int b) {
            int ra = find(a);
            int rb = find(b);
            if (ra == rb) {
                return;
            }
            if (rank[ra] < rank[rb]) {
                parent[ra] = rb;
            } else if (rank[ra] > rank[rb]) {
                parent[rb] = ra;
            } else {
                parent[rb] = ra;
                rank[ra]++;
            }
        }
    }

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        DSU dsu = new DSU(n);
        boolean[] ans = new boolean[requests.length];

        for (int j = 0; j < requests.length; j++) {
            int ru = dsu.find(requests[j][0]);
            int rv = dsu.find(requests[j][1]);
            boolean allowed = true;

            if (ru != rv) {
                for (int[] r : restrictions) {
                    int rx = dsu.find(r[0]);
                    int ry = dsu.find(r[1]);

                    if ((rx == ru && ry == rv) || (rx == rv && ry == ru)) {
                        allowed = false;
                        break;
                    }
                }
                if (allowed) {
                    dsu.union(ru, rv);
                }
            }

            ans[j] = allowed;
        }

        return ans;
    }
}