package silver_2;

import java.io.*;
import java.util.*;

public class Main_25516 {

    /*
     * 자료구조 및 알고리즘 : BFS
     *
     * 0번 노드가 루트이고, 간선 비용이 동일한 트리
     * 루트 노드에서 거리가 k 이하인 노드에 있는 사과 수를 카운트해야 한다.
     * 각 노드에는 사과가 1개 있거나, 없다.
     */

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int k = Integer.parseInt(st.nextToken());

        List<Integer>[] graph = new List[n];
        for(int i=0; i<n; i++) {
            graph[i] = new ArrayList<>();
        }

        for(int i=0; i<n-1; i++) {
            st = new StringTokenizer(br.readLine());
            int v1 = Integer.parseInt(st.nextToken());
            int v2 = Integer.parseInt(st.nextToken());
            graph[v1].add(v2);
            graph[v2].add(v1);
        }

        boolean[] hasApple = new boolean[n];
        st = new StringTokenizer(br.readLine());
        for(int i=0; i<n; i++) {
            hasApple[i] = Integer.parseInt(st.nextToken()) == 1;
        }

        Queue<int[]> q = new ArrayDeque<>();
        q.offer(new int[]{0, 0});
        boolean[] visited = new boolean[n];
        visited[0] = true;
        int cnt = 0;

        while(!q.isEmpty()) {
            int[] cur = q.poll();
            int idx = cur[0];

            if(hasApple[idx]) cnt++;
            if(cur[1] == k) continue;

            for(int next : graph[idx]) {
                if(visited[next]) continue;

                q.offer(new int[]{next, cur[1] + 1});
                visited[next] = true;
            }
        }

        System.out.println(cnt);
    }

}