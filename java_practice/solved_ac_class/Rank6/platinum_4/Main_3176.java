package Rank6.platinum_4;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;

public class Main_3176 {

    static class Node {
        int id, dist;

        public Node(int id, int dist) {
            this.id = id;
            this.dist = dist;
        }
    }

    static int n, p = 1, curMin, curMax;
    static List<Node>[] graph;
    static int[][] up, min, max;
    static int[] depth;

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        n = Integer.parseInt(br.readLine());
        while((1 << p) < n) p++;

        graph = new List[n];
        for(int i=0; i<n; i++) graph[i] = new ArrayList<>();

        StringTokenizer st;
        for(int i=0; i<n-1; i++) {
            st = new StringTokenizer(br.readLine());
            int v1 = Integer.parseInt(st.nextToken()) - 1;
            int v2 = Integer.parseInt(st.nextToken()) - 1;
            int d = Integer.parseInt(st.nextToken());
            graph[v1].add(new Node(v2, d));
            graph[v2].add(new Node(v1, d));
        }

        up = new int[p+1][n];
        min = new int[p+1][n];
        max = new int[p+1][n];
        depth = new int[n];

        for(int i=0; i<=p; i++) {
            Arrays.fill(up[i], -1);
        }
        Arrays.fill(depth, Integer.MAX_VALUE);

        bfs();
        buildTable();

        int query = Integer.parseInt(br.readLine());
        StringBuilder sb = new StringBuilder();

        for(int i=0; i<query; i++) {
            st = new StringTokenizer(br.readLine());
            int u = Integer.parseInt(st.nextToken()) - 1;
            int v = Integer.parseInt(st.nextToken()) - 1;
            if(u == v) {
                sb.append("0 0").append("\n");
                continue;
            }

            lca(u, v);
            sb.append(curMin).append(" ").append(curMax).append("\n");
        }

        System.out.print(sb);
    }

    static void bfs() {
        Queue<Integer> q = new ArrayDeque<>();
        q.add(0);
        depth[0] = 0;

        while(!q.isEmpty()) {
            int cur = q.poll();
            int d = depth[cur];

            for(Node next : graph[cur]) {
                if(depth[next.id] <= d) continue;
                depth[next.id] = d + 1;
                up[0][next.id] = cur;
                min[0][next.id] = next.dist;
                max[0][next.id] = next.dist;
                q.add(next.id);
            }
        }
    }

    static void buildTable() {
        for(int i=1; i<=p; i++) {
            for(int j=0; j<n; j++) {
                int mid = up[i-1][j];

                if(mid != -1 && up[i-1][mid] != -1) {
                    up[i][j] = up[i-1][mid];
                    min[i][j] = Math.min(min[i-1][j], min[i-1][mid]);
                    max[i][j] = Math.max(max[i-1][j], max[i-1][mid]);
                }
            }
        }
    }

    static void lca(int u, int v) {
        if(depth[u] < depth[v]) {
            int temp = u; u = v; v = temp;
        }

        curMax = 0;
        curMin = Integer.MAX_VALUE;
        int diff = depth[u] - depth[v];
        for(int i=0; i<=p; i++) {
            if(((diff >> i) & 1) == 1) {
                curMax = Math.max(curMax, max[i][u]);
                curMin = Math.min(curMin, min[i][u]);
                u = up[i][u];
            }
        }

        if(u == v) return;

        for(int i=p; i>=0; i--) {
            if(up[i][u] != up[i][v]) {
                curMax = Math.max(curMax, Math.max(max[i][u], max[i][v]));
                curMin = Math.min(curMin, Math.min(min[i][u], min[i][v]));
                u = up[i][u];
                v = up[i][v];
            }
        }

        curMax = Math.max(curMax, Math.max(max[0][u], max[0][v]));
        curMin = Math.min(curMin, Math.min(min[0][u], min[0][v]));
    }

}