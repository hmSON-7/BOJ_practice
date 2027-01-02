package gold_1;

import java.io.*;
import java.util.*;

public class Main_6213 {

    /*
     * 자료구조 및 알고리즘 : 세그먼트 트리
     *
     * 지정된 구간 내에서 키가 가장 큰 소와 가장 작은 소의 키 차이를 구해야 한다.
     * 최대값 세그트리와 최소값 세그트리를 각각 만들어 매 질의마다 구간 최대값과 최소값을 조회한다.
     * 최소값 세그트리는 기본값 초기화가 필요함에 유의
     */

    static final int INF = 1_000_001;

    static int n, p = 1;
    static int[] maxTree, minTree;

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        n = Integer.parseInt(st.nextToken());
        int q = Integer.parseInt(st.nextToken());

        while(p < n) p <<= 1;
        maxTree = new int[p*2];
        minTree = new int[p*2];
        Arrays.fill(minTree, INF);

        for(int i=0; i<n; i++) {
            maxTree[p+i] = minTree[p+i] = Integer.parseInt(br.readLine());
        }

        for(int i=p-1; i>0; i--) {
            maxTree[i] = Math.max(maxTree[i << 1], maxTree[i << 1 | 1]);
            minTree[i] = Math.min(minTree[i << 1], minTree[i << 1 | 1]);
        }

        StringBuilder sb = new StringBuilder();
        for(int i=0; i<q; i++) {
            st = new StringTokenizer(br.readLine());
            int left = Integer.parseInt(st.nextToken()) - 1;
            int right = Integer.parseInt(st.nextToken()) - 1;

            sb.append(left == right ? 0 : getDiff(left, right)).append("\n");
        }

        System.out.print(sb);
    }

    static int getDiff(int left, int right) {
        left += p;
        right += p;

        int max = 0, min = INF;
        while(left <= right) {
            if(left % 2 == 1) {
                max = Math.max(max, maxTree[left]);
                min = Math.min(min, minTree[left]);
                left++;
            }
            if(right % 2 == 0) {
                max = Math.max(max, maxTree[right]);
                min = Math.min(min, minTree[right]);
                right--;
            }

            left >>= 1;
            right >>= 1;
        }

        return max - min;
    }

}