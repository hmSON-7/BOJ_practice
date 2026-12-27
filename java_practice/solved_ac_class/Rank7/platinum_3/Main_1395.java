package Rank7.platinum_3;

import java.io.*;
import java.util.*;

public class Main_1395 {

    /*
     * 자료구조 및 알고리즘 : 지연 갱신 세그먼트 트리
     *
     * 지속적으로 구간 내 스위치 상태를 동시에 변환시키거나 켜진 스위치 개수를 묻는 구간합 문제
     * 따라서 지연 갱신 세그먼트 트리로 이를 관리한다.
     * 단, 스위치를 키고 끄는 행위를 어떻게 지연 갱신으로 적용할 것인가를 따져야 한다.
     * 현재 다루는 구간의 길이를 알고 있다면 (전체 스위치 개수) - (켜진 스위치 개수) = (꺼진 스위치 개수)를 알 수 있다.
     * 따라서 Lazy에는 스위치 변환 여부를 boolean 타입으로 기록
     * 이를 세그먼트 트리에 적용할 때 스위치 변환 여부가 true라면 해당 구간의 켜진 스위치 개수 -> 꺼진 스위치 개수가 된다.
     * 스위치 변환 여부가 false라면 기존 값을 유지한다.
     */

    static int n, p = 1;
    static int[] tree;
    static boolean[] lazy;

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        n = Integer.parseInt(st.nextToken());
        int q = Integer.parseInt(st.nextToken());

        while(p < n) p <<= 1;
        tree = new int[p*2];
        lazy = new boolean[p*2];

        // 모든 스위치가 꺼진 상태로 시작

        StringBuilder sb = new StringBuilder();
        while(q-- > 0) {
            st = new StringTokenizer(br.readLine());
            char cmd = st.nextToken().charAt(0);
            int left = Integer.parseInt(st.nextToken()) - 1;
            int right = Integer.parseInt(st.nextToken()) - 1;

            if(cmd == '0') {
                update(1, 0, p-1, left, right);
            } else {
                sb.append(getOnCnt(1, 0, p-1, left, right)).append("\n");
            }
        }

        System.out.print(sb);
    }

    // 지연 갱신 값을 세그먼트 트리에 적용
    // lazy[x] == true라면 스위치 개수를 변환하고 하위 구간의 lazy 메모 갱신
    // lazy[x] == false라면 현상 유지
    public static void push(int x, int left, int right) {
        if(!lazy[x]) return;

        tree[x] = (right - left + 1) - tree[x];
        if(left != right) {
            lazy[x << 1] = !lazy[x << 1];
            lazy[x << 1 | 1] = !lazy[x << 1 | 1];
        }
        lazy[x] = false;
    }

    // 구간 갱신 메서드
    public static void update(int x, int left, int right, int ql, int qr) {
        push(x, left, right);
        if(left > qr || right < ql) return;

        if(left >= ql && right <= qr) {
            lazy[x] = !lazy[x];
            push(x, left, right);
            return;
        }

        int mid = left + (right - left) / 2;
        update(x << 1, left, mid, ql, qr);
        update(x << 1 | 1, mid+1, right, ql, qr);

        tree[x] = tree[x << 1] + tree[x << 1 | 1];
    }

    // 구간합 질의 처리 메서드
    public static int getOnCnt(int x, int left, int right, int ql, int qr) {
        push(x, left, right);
        if(left > qr || right < ql) return 0;
        if(left >= ql && right <= qr) return tree[x];

        int mid = left + (right - left) / 2;
        return getOnCnt(x << 1, left, mid, ql, qr) + getOnCnt(x << 1 | 1, mid+1, right, ql, qr);
    }

}