package gold_4;

import java.io.*;
import java.util.*;

public class Main_18116 {

    /*
     * 자료구조 및 알고리즘 : 유니온 파인드
     *
     * 부품의 번호는 1 ~ 1,000,000까지 임의로 주어짐 -> Map 사용은 일단 보류
     * 명령어 I : 두 부품이 동일한 로봇의 부품임을 의미 -> Union(a, b)
     * 명령어 Q : 해당 부품을 포함하는 로봇의 현재 부품 수 조회 -> cnt[find(x)]
     */

    static final int MAX = 1_000_000;
    static int[] head = new int[MAX+1], cnt = new int[MAX+1];

    public static void main(String[] args) throws Exception {
        for(int i=1; i<=MAX; i++) head[i] = i;
        Arrays.fill(cnt, 1);

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int q = Integer.parseInt(br.readLine());

        StringBuilder sb = new StringBuilder();
        StringTokenizer st;
        for(int i=0; i<q; i++) {
            st = new StringTokenizer(br.readLine());
            char query = st.nextToken().charAt(0);
            if(query == 'I') {
                int a = Integer.parseInt(st.nextToken());
                int b = Integer.parseInt(st.nextToken());
                union(a, b);
            } else {
                int x = Integer.parseInt(st.nextToken());
                sb.append(cnt[find(x)]).append("\n");
            }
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

        if(ra > rb) {
            head[ra] = rb;
            cnt[rb] += cnt[ra];
        } else {
            head[rb] = ra;
            cnt[ra] += cnt[rb];
        }
    }

}