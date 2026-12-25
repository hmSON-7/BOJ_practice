package Rank6.platinum_5;

import java.io.*;
import java.util.*;

public class Main_7578 {

    /*
     * 자료구조 및 알고리즘 : 세그먼트 트리
     *
     * 교차하는 케이블 쌍의 개수를 구해야 함
     * 상단 열의 배치가 정해진 상태에서 하단 열의 식별 번호를 순서대로 조회하게 되면
     * 상단 열에서 동일한 식별 번호를 가진 기계보다 왼쪽에 있는 모든 기계의 케이블이 현재 조회하는 기계의 케이블과 교차하게 됨
     * 반대로 하단 열에서 이미 조회한 기계의 케이블과 현재 조회하고 있는 기계의 케이블은
     * 교차하지 않거나 이미 교차하고 있음이 입증된 케이블 쌍이므로 카운트할 필요가 없음
     * 같은 열에는 식별번호 중복이 없고, 반대쪽 열에는 반드시 동일한 식별번호를 가진 기계와 연결되어 있음이 보장됨
     *
     * 따라서 다음 순서대로 설계할 필요가 있음
     * 1. 하단 열의 식별번호를 왼쪽부터 순서대로 조회
     * 2. 상단 열에 동일한 식별번호가 어느 위치에 있는지 확인
     * 3. 상단 열의 왼쪽 끝부터 현재 조회하는 식별번호의 위치까지 아직 조회하지 않은 식별번호 수 카운트
     * 4. 현재 조회하는 식별번호는 더 이상 다룰 필요가 없으므로 카운트 후보에서 제외
     */

    static final int MAX_IDX = 1_000_001;
    static int n, p = 1;
    static int[] tree;

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        n = Integer.parseInt(br.readLine());

        int[] idxArr = new int[MAX_IDX];
        StringTokenizer st = new StringTokenizer(br.readLine());
        for(int i=0; i<n; i++) {
            int idx = Integer.parseInt(st.nextToken());
            idxArr[idx] = i;
        }

        while(p < n) p <<= 1;
        tree = new int[2*p];

        for(int i=0; i<n; i++) tree[p+i] = 1;
        for(int i=p-1; i>0; i--) tree[i] = tree[i << 1] + tree[i << 1 | 1];

        long cnt = 0;
        st = new StringTokenizer(br.readLine());
        for(int i=0; i<n; i++) {
            int serial = Integer.parseInt(st.nextToken());
            int idx = idxArr[serial];

            cnt += getCnt(idx - 1);
            removeCnt(idx);
        }

        System.out.println(cnt);
    }

    static long getCnt(int right) {
        long cnt = 0;
        int left = p;
        right += p;

        while(left <= right) {
            if(left % 2 == 1) cnt += tree[left++];
            if(right % 2 == 0) cnt += tree[right--];
            left >>= 1;
            right >>= 1;
        }

        return cnt;
    }

    static void removeCnt(int idx) {
        idx += p;
        tree[idx] = 0;

        while(idx > 1) {
            idx >>= 1;
            tree[idx] = tree[idx << 1] + tree[idx << 1 | 1];
        }
    }

}