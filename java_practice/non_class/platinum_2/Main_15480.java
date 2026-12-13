package platinum_2;

import java.io.*;
import java.util.*;

public class Main_15480 {

    /*
     * 자료구조 및 알고리즘 : LCA
     *
     * 평범한 LCA 문제인데 질의마다 루트가 바뀜
     * 그렇다고 매 순간 BFS를 돌리고 전처리 테이블을 갈아엎는 건 비효율적인 행위임
     * 루트, u, v 세 정점을 이용해서 LCA를 빠르게 구할 방법을 유추해야 함
     *
     * 세 정점이 주어졌을 때 드러나는 세 개의 LCA 후보군이 존재함
     * -> LCA(r, u), LCA(r, v), LCA(u, v)
     * 세 정점의 위치에 따라 세 LCA 후보군 중
     * - 한 후보만 깊이가 더 깊은 다른 정점이거나
     * - 세 후보가 모두 동일한 정점임
     * 따라서 세 후보군 중 깊이가 가장 깊은 점이 각 질의의 결과가 됨
     */

    static int n, p = 1;
    static List<Integer>[] graph;
    static int[][] up;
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
            graph[v1].add(v2);
            graph[v2].add(v1);
        }

        up = new int[p+1][n];
        depth = new int[n];

        for(int i=0; i<=p; i++) Arrays.fill(up[i], -1);
        Arrays.fill(depth, n);

        bfs();
        buildTable();

        int query = Integer.parseInt(br.readLine());
        StringBuilder sb = new StringBuilder();

        for(int i=0; i<query; i++) {
            st = new StringTokenizer(br.readLine());
            int r = Integer.parseInt(st.nextToken()) - 1;
            int u = Integer.parseInt(st.nextToken()) - 1;
            int v = Integer.parseInt(st.nextToken()) - 1;

            int cand1 = lca(r, u), cand2 = lca(r, v), cand3 = lca(u, v);
            sb.append((cand1 ^ cand2 ^ cand3) + 1).append("\n");
        }

        System.out.print(sb);
    }

    static void bfs() {
        Queue<Integer> q = new ArrayDeque<>();
        q.offer(0);
        depth[0] = 0;

        while(!q.isEmpty()) {
            int cur = q.poll();
            int d = depth[cur];

            for(int next : graph[cur]) {
                if(depth[next] != n) continue;
                depth[next] = d + 1;
                up[0][next] = cur;
                q.offer(next);
            }
        }
    }

    static void buildTable() {
        for(int i=1; i<=p; i++) {
            for(int j=0; j<n; j++) {
                int mid = up[i-1][j];

                if(mid != -1 && up[i-1][mid] != -1) {
                    up[i][j] = up[i-1][mid];
                }
            }
        }
    }

    static int lca(int u, int v) {
        if(depth[u] < depth[v]) {
            int temp = u; u = v; v = temp;
        }

        int diff = depth[u] - depth[v];
        for(int i=0; i<=p; i++) {
            if(((diff >> i) & 1) == 1) u = up[i][u];
        }

        if(u == v) return u;

        for(int i=p; i>=0; i--) {
            if(up[i][u] != up[i][v]) {
                u = up[i][u];
                v = up[i][v];
            }
        }

        return up[0][u];
    }

}