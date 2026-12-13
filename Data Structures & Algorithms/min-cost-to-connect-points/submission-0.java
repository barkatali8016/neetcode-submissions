class Solution {
    public int minCostConnectPoints(int[][] points) {
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));
        pq.offer(new int[] { 0, 0, points[0][0], points[0][1] });

        int cost = 0;
        boolean[] visited = new boolean[points.length];

        while (!pq.isEmpty()) {
            int[] top = pq.poll();
            if(visited[top[1]])
            continue;
            cost += top[0];
            visited[top[1]] = true;
            for (int i = 0; i < points.length; i++) {
                if (!visited[i]) {
                    int x1 = top[2];
                    int y1 = top[3];
                    int x2 = points[i][0];
                    int y2 = points[i][1];
                    int dist = Math.abs(x1 - x2)+Math.abs(y1 - y2);
                    pq.offer(new int[] { dist, i, x2, y2 });
                }
            }
        }
        return cost;
    }
}
