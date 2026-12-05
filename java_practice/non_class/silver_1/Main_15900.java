package silver_1;

import java.io.*;
import java.util.*;

public class Main_15900 {

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());

        List<Integer>[] graph = new List[n];
        for(int i=0; i<n; i++) {
            graph[i] = new ArrayList<>();
        }

        StringTokenizer st;
        for(int i=0; i<n-1; i++) {
            st = new StringTokenizer(br.readLine());
            int v1 = Integer.parseInt(st.nextToken()) - 1;
            int v2 = Integer.parseInt(st.nextToken()) - 1;
            graph[v1].add(v2);
            graph[v2].add(v1);
        }

        int[] stack = new int[n], depth = new int[n];
        Arrays.fill(depth, -1);
        stack[0] = 0;
        depth[0] = 0;
        int top = 1;
        long total = 0;

        while(top > 0) {
            int cur = stack[--top];
            int d = depth[cur];

            boolean leaf = true;
            for(int next : graph[cur]) {
                if(depth[next] != -1) continue;
                leaf = false;
                stack[top++] = next;
                depth[next] = d + 1;
            }

            if(leaf) total += d;
        }

        System.out.println(total % 2 != 0 ? "Yes" : "No");
    }

}