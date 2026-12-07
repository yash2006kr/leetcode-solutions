import java.util.*;

class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Deque<Integer>> adj = new HashMap<>();
        Map<Integer, Integer> outDegree = new HashMap<>();
        Map<Integer, Integer> inDegree = new HashMap<>();

        for (int[] pair : pairs) {
            int u = pair[0];
            int v = pair[1];
            adj.computeIfAbsent(u, k -> new ArrayDeque<>()).add(v);
            outDegree.put(u, outDegree.getOrDefault(u, 0) + 1);
            inDegree.put(v, inDegree.getOrDefault(v, 0) + 1);
        }

        // Find the start node: outDegree - inDegree == 1 if an open Eulerian path exists
        int startNode = pairs[0][0];
        for (int node : outDegree.keySet()) {
            int out = outDegree.getOrDefault(node, 0);
            int in = inDegree.getOrDefault(node, 0);
            if (out - in == 1) {
                startNode = node;
                break;
            }
        }

        List<int[]> path = new ArrayList<>();
        dfs(startNode, adj, path);
        Collections.reverse(path);

        return path.toArray(new int[pairs.length][2]);
    }

    private void dfs(int u, Map<Integer, Deque<Integer>> adj, List<int[]> path) {
        Deque<Integer> neighbors = adj.get(u);
        while (neighbors != null && !neighbors.isEmpty()) {
            int v = neighbors.pollFirst();
            dfs(v, adj, path);
            path.add(new int[]{u, v});
        }
    }
}