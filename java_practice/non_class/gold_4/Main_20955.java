package gold_4;

import java.io.*;
import java.util.*;

public class Main_20955 {

    // 하나의 사이클 없는 무방향 그래프를 만들어야 함
    // 이미 연결되어 있는 그룹이 존재할 것이므로 연결 연산의 횟수는 (그릅 수 - 1)임
    // 사이클을 만들어내는 뉴런이 존재할 수 있음. 이를 끊는 행위도 연산 횟수 1회로 포함함

    static int[] head;

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int v = Integer.parseInt(st.nextToken());
        int e = Integer.parseInt(st.nextToken());

        head = new int[v];
        for(int i=0; i<v; i++) {
            head[i] = i;
        }

        int cnt = 0;
        for(int i=0; i<e; i++) {
            st = new StringTokenizer(br.readLine());
            int v1 = Integer.parseInt(st.nextToken()) - 1;
            int v2 = Integer.parseInt(st.nextToken()) - 1;
            if(union(v1, v2)) v--;
            else cnt++;
        }

        System.out.println(cnt + v - 1);
    }

    static int find(int x) {
        if(x == head[x]) return x;
        return head[x] = find(head[x]);
    }

    static boolean union(int a, int b) {
        int ra = find(a), rb = find(b);
        if(ra == rb) return false;

        if(ra < rb) head[rb] = ra;
        else head[ra] = rb;

        return true;
    }

}