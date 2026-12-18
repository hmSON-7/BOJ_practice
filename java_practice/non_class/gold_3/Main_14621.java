package gold_3;

import java.io.*;
import java.util.*;

public class Main_14621 {

    /*
     * 자료구조 및 알고리즘 : 유니온 파인드, MST
     *
     * 기본 MST에 노드 구분이 추가된 형태
     * 남초 대학교(M)와 여초 대학교(W) 간의 연결만 가능(같은 분류끼리 연결할 수 없음)
     * - 모든 간선을 거리 오름차순으로 정렬
     * - 정렬된 간선을 순차 조회. 두 대학의 분류가 동일하거나, 사이클을 발생시키면 건너뛰기
     * - 간선이 설치될 때마다 그룹 수 카운트 및 총 거리 합산
     */

    static class Edge implements Comparable<Edge> {
        int v1, v2, dist;

        public Edge(int v1, int v2, int dist) {
            this.v1 = v1;
            this.v2 = v2;
            this.dist = dist;
        }

        @Override
        public int compareTo(Edge o) {
            return this.dist - o.dist;
        }
    }

    static int[] parent;
    static Edge[] edges;

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int v = Integer.parseInt(st.nextToken());
        int e = Integer.parseInt(st.nextToken());

        parent = new int[v+1];
        Arrays.fill(parent, -1);

        boolean[] majority = new boolean[v+1];
        st = new StringTokenizer(br.readLine());
        for(int i=1; i<=v; i++) {
            majority[i] = st.nextToken().charAt(0) == 'M';
        }

        edges = new Edge[e];
        for(int i=0; i<e; i++) {
            st = new StringTokenizer(br.readLine());
            int v1 = Integer.parseInt(st.nextToken());
            int v2 = Integer.parseInt(st.nextToken());
            int dist = Integer.parseInt(st.nextToken());
            edges[i] = new Edge(v1, v2, dist);
        }

        Arrays.sort(edges);

        int totalDist = 0;
        for(Edge edge : edges) {
            if(majority[edge.v1] == majority[edge.v2]) continue;
            boolean isLinked = union(edge.v1, edge.v2);
            if(!isLinked) continue;

            v--;
            totalDist += edge.dist;

            if(v == 1) {
                System.out.println(totalDist);
                return;
            }
        }

        System.out.println(-1);
    }

    static int find(int x) {
        int root = x;
        while(parent[root] >= 0) root = parent[root];

        while(parent[x] >= 0) {
            int next = parent[x];
            parent[x] = root;
            x = next;
        }

        return root;
    }

    static boolean union(int a, int b) {
        int ra = find(a), rb = find(b);
        if(ra == rb) return false;

        if(parent[ra] > parent[rb]) {
            int temp = ra; ra = rb; rb = temp;
        }
        parent[ra] += parent[rb];
        parent[rb] = ra;
        return true;
    }

}