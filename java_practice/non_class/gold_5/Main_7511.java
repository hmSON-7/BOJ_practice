package gold_5;

import java.io.*;
import java.util.*;

public class Main_7511 {

    static int[] head;

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        StringTokenizer st;
        int tc = Integer.parseInt(br.readLine());

        int v, e, q;
        for(int i=1; i<=tc; i++) {
            sb.append("Scenario ").append(i).append(":\n");

            v = Integer.parseInt(br.readLine());
            head = new int[v];
            for(int j=0; j<v; j++) head[j] = j;

            e = Integer.parseInt(br.readLine());
            for(int j=0; j<e; j++) {
                st = new StringTokenizer(br.readLine());
                int v1 = Integer.parseInt(st.nextToken());
                int v2 = Integer.parseInt(st.nextToken());
                union(v1, v2);
            }

            q = Integer.parseInt(br.readLine());
            for(int j=0; j<q; j++) {
                st = new StringTokenizer(br.readLine());
                int r1 = find(Integer.parseInt(st.nextToken()));
                int r2 = find(Integer.parseInt(st.nextToken()));
                sb.append(r1 == r2 ? 1 : 0).append("\n");
            }

            sb.append("\n");
        }

        System.out.print(sb);
    }

    static int find(int x) {
        if(x == head[x]) return x;
        return head[x] = find(head[x]);
    }

    static void union(int a, int b) {
        int ra = find(a), rb = find(b);
        if(ra == rb) return;

        if(ra > rb) head[ra] = rb;
        else head[rb] = ra;
    }

}