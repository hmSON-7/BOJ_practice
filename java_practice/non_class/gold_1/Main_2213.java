package gold_1;

import java.io.*;
import java.util.*;

public class Main_2213 {

    /*
     * 자료구조 및 알고리즘 : DFS(Stack), 트리 DP, 역추적
     *
     * 트리에서 가중치 합이 최대인 독립 집합(서로 인접하지 않은 정점 집합)과 그 구성을 구해야 함
     * 루트는 임의로 0번 지정
     * -> selected[v]   : v를 선택했을 때 v 서브트리의 최대 합 = val[v] + Σ unselected[자식]
     * -> unselected[v] : v를 선택하지 않았을 때 최대 합 = Σ max(selected[자식], unselected[자식])
     * -> 리프부터 위로 올라오며 계산
     *
     * 역추적은 DP 식을 거꾸로 읽으며 루트부터 내려감
     * -> 부모 선택 : 그 값은 자식의 unselected로 만들어졌으므로 자식은 미선택
     * -> 부모 미선택(또는 루트) : 자식은 selected / unselected 중 큰 쪽
     */

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());

        int[] val = new int[n];
        StringTokenizer st = new StringTokenizer(br.readLine());
        for(int i=0; i<n; i++) {
            val[i] = Integer.parseInt(st.nextToken());
        }

        List<Integer>[] graph = new List[n];
        for(int i=0; i<n; i++) {
            graph[i] = new ArrayList<>();
        }

        for(int i=0; i<n-1; i++) {
            st = new StringTokenizer(br.readLine());
            int v1 = Integer.parseInt(st.nextToken()) - 1;
            int v2 = Integer.parseInt(st.nextToken()) - 1;
            graph[v1].add(v2);
            graph[v2].add(v1);
        }

        int[] selected = new int[n], unselected = new int[n];
        int[] stack = new int[n], parent = new int[n];
        int top = 1;
        stack[0] = 0;
        parent[0] = -1;

        // Bottom-Up DP : 첫 방문에 자식을 넣고, 두 번째 방문(자식 처리 완료)에 부모로 값 전달
        while(top > 0) {
            int cur = stack[top-1];
            int p = parent[cur];

            // 가중치가 양수이므로 selected가 0이면 첫 방문
            if(selected[cur] == 0) {
                selected[cur] += val[cur];

                for(int next : graph[cur]) {
                    if(next == p) continue;
                    parent[next] = cur;
                    stack[top++] = next;
                }
            } else {
                top--;
                if(p == -1) continue; // 루트

                selected[p] += unselected[cur];
                unselected[p] += Math.max(selected[cur], unselected[cur]);
            }
        }

        StringBuilder sb = new StringBuilder();
        sb.append(Math.max(selected[0], unselected[0])).append("\n");

        // Top-Down 역추적 : 부모의 결정이 항상 먼저 정해짐
        boolean[] chosen = new boolean[n];
        stack[top++] = 0;
        while(top > 0) {
            int cur = stack[--top];
            int p = parent[cur];

            // 부모가 선택됐다면 기본값 false(미선택) 유지
            if(p == -1 || !chosen[p]) chosen[cur] = selected[cur] >= unselected[cur];

            for(int next : graph[cur]) {
                if(next == p) continue;
                stack[top++] = next;
            }
        }

        // 번호 순으로 훑어 오름차순 출력
        for(int i=0; i<n; i++) {
            if(chosen[i]) sb.append(i+1).append(" ");
        }
        System.out.print(sb);
    }

}