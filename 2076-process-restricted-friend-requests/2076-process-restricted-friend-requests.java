class Solution {
    int[] parent, size;
    int find(int x) {
        if(parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }
    void union(int x, int y) {
        int px = find(x);
        int py = find(y);

        if(px == py) return;
        if(size[px] < size[py]) {
            int temp = px;
            px = py;
            py = temp;
        }
        parent[py] = px;
        size[px] += size[py];
    }
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        parent = new int[n];
        size = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
        }
        boolean[] ans = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {

            int u = find(requests[i][0]);
            int v = find(requests[i][1]);

            if (u == v) {
                ans[i] = true;
                continue;
            }
            boolean valid = true;

            for (int[] r : restrictions) {

                int x = find(r[0]);
                int y = find(r[1]);

                if ((x == u && y == v) ||
                    (x == v && y == u)) {
                    valid = false;
                    break;
                }
            }
            if (valid) {
                union(u, v);
                ans[i] = true;
            }
        }
        return ans;
    }
}