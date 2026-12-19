package gold_2;

import java.io.*;
import java.util.*;

public class Main_2610 {

    /*
     * 자료구조 및 알고리즘 : 유니온 파인드, 플로이드 워셜
     *
     * 그룹을 구성하는 로직은 유니온 파인드로 가능하나, 대표가 누구인지 판단하는 것은 별도의 알고리즘이 필요함
     * 각 인원마다 자신과 관계가 제일 먼 그룹 내 인원과의 거리가 얼마인지 구해야 대표를 정할 수 있음
     * 회의에 참석하는 최대 인원은 100명이므로 플로이드-워셜 알고리즘을 사용할 수 있음
     * 각 그룹별로 의사전달 시간 최대값이 제일 짧은 1명이 대표이며, 중복될 경우 어느 쪽을 출력해도 상관 없음
     */

    static final int INF = 101;
    static int[] parent;

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int v = Integer.parseInt(br.readLine());

        parent = new int[v+1];
        Arrays.fill(parent, -1);

        int[][] dist = new int[v+1][v+1];
        for(int i=1; i<=v; i++) {
            Arrays.fill(dist[i], INF);
            dist[i][i] = 0;
        }

        int e = Integer.parseInt(br.readLine());
        int group = v;
        for(int i=0; i<e; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int v1 = Integer.parseInt(st.nextToken());
            int v2 = Integer.parseInt(st.nextToken());

            boolean flag = union(v1, v2);
            if(flag) group--;

            dist[v1][v2] = 1;
            dist[v2][v1] = 1;
        }

        for(int k=1; k<=v; k++) {
            for(int i=1; i<=v; i++) {
                if(dist[i][k] == INF) continue;
                for(int j=1; j<=v; j++) {
                    if(dist[k][j] == INF) continue;
                    if(dist[i][j] > dist[i][k] + dist[k][j]) {
                        dist[i][j] = dist[i][k] + dist[k][j];
                    }
                }
            }
        }

        int[] min = new int[v+1];
        int[] heads = new int[v+1];
        Arrays.fill(min, INF);
        Arrays.fill(heads, -1);

        for(int i=1; i<=v; i++) {
            int root = find(i), max = 0;
            for(int j=1; j<=v; j++) {
                if(dist[i][j] == INF) continue;
                max = Math.max(max, dist[i][j]);
            }

            if(min[root] > max) {
                min[root] = max;
                heads[root] = i;
            }
        }

        boolean[] isHead = new boolean[v+1];
        for(int i=1; i<=v; i++) {
            if(heads[i] == -1) continue;
            isHead[heads[i]] = true;
        }

        StringBuilder sb = new StringBuilder();
        sb.append(group).append("\n");

        for(int i=1; i<=v; i++) {
            if(isHead[i]) sb.append(i).append("\n");
        }

        System.out.print(sb);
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