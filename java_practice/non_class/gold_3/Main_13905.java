package gold_3;

import java.io.*;
import java.util.*;

public class Main_13905 {

    /*
     * 자료구조 및 알고리즘 : 유니온 파인드, MST
     *
     * s -> e 경로 중 하중 최소값이 가장 큰 경로를 선택해서 그 경로의 하중 최소값을 출력해야 함
     * 따라서 MST 방식으로 풀되, 하중이 큰 간선부터 선택하면서 연결하는 방향으로 풀이
     * - 모든 간선을 하중 내림차순으로 정렬하여 순차적으로 연결 시도(사이클 발생시키는 간선 무시)
     * - 각 간선을 연결한 시점에서 두 점 s, e가 연결되면 해당 간선의 하중이 출력해야 할 값임
     */

    static class Edge implements Comparable<Edge>{
        int v1, v2, weight;

        public Edge(int v1, int v2, int weight) {
            this.v1 = v1;
            this.v2 = v2;
            this.weight = weight;
        }

        @Override
        public int compareTo(Edge o) {
            return Integer.compare(o.weight, this.weight);
        }
    }

    static int[] heads;
    static Edge[] edges;

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int v = Integer.parseInt(st.nextToken());
        int e = Integer.parseInt(st.nextToken());

        st = new StringTokenizer(br.readLine());
        int start = Integer.parseInt(st.nextToken());
        int end = Integer.parseInt(st.nextToken());

        heads = new int[v+1];
        Arrays.fill(heads, -1);

        edges = new Edge[e];
        for(int i=0; i<e; i++) {
            st = new StringTokenizer(br.readLine());
            int v1 = Integer.parseInt(st.nextToken());
            int v2 = Integer.parseInt(st.nextToken());
            int weight = Integer.parseInt(st.nextToken());
            edges[i] = new Edge(v1, v2, weight);
        }

        Arrays.sort(edges);

        for(Edge edge : edges) {
            boolean isCycle = union(edge.v1, edge.v2);
            if(isCycle) continue;

            if(find(start) == find(end)) {
                System.out.println(edge.weight);
                return;
            }
        }

        System.out.println(0);
    }

    static int find(int x) {
        int root = x;
        while(heads[root] >= 0) root = heads[root];

        while(heads[x] >= 0) {
            int next = heads[x];
            heads[x] = root;
            x = next;
        }

        return root;
    }

    static boolean union(int a, int b) {
        int ra = find(a), rb = find(b);
        if(ra == rb) return true;

        if(heads[ra] > heads[rb]) {
            int temp = ra; ra = rb; rb = temp;
        }
        heads[ra] += heads[rb];
        heads[rb] = ra;
        return false;
    }

}