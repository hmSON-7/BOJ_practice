package silver_1;

import java.io.*;
import java.util.*;

public class Main_14675 {

    // 이 문제에서는 트리 구조를 전제로 함. 모든 정점이 연결되어 있고, 사이클이 없음을 전제로 함.
    // 따라서 트리 내 모든 간선이 단절선임. 사이클이 없어서 어떤 선을 끊어도 단절이 발생.
    // 반대로 단절점이 아닌 정점은 존재함. 차수가 1인 정점은 없어져도 그래프가 분리되지 않음.
    // 루트 번호는 지정되지 않았으므로 임의 지정 가능

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());

        int[] degrees = new int[n];
        StringTokenizer st;
        for(int i=0; i<n-1; i++) {
            st = new StringTokenizer(br.readLine());
            int v1 = Integer.parseInt(st.nextToken()) - 1;
            int v2 = Integer.parseInt(st.nextToken()) - 1;
            degrees[v1]++;
            degrees[v2]++;
        }

        int q = Integer.parseInt(br.readLine());
        StringBuilder sb = new StringBuilder();

        for(int i=0; i<q; i++) {
            st = new StringTokenizer(br.readLine());
            int cmd = Integer.parseInt(st.nextToken());
            int idx = Integer.parseInt(st.nextToken()) - 1;

            if(cmd == 2) sb.append("yes");
            else {
                if(degrees[idx] < 2) sb.append("no");
                else sb.append("yes");
            }
            sb.append("\n");
        }

        System.out.println(sb);
    }

}