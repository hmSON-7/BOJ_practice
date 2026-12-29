package gold_3;

import java.io.*;
import java.util.*;

public class Main_28099 {

    /*
     * 자료구조 및 알고리즘 : 해시맵, 세그먼트 트리
     *
     * 각 수가 등장한 마지막 시점을 기록할 배열 또는 맵과, 구간 최대값을 관리할 세그먼트 트리가 필요하다.
     * 아직 크기가 동일한 수가 입력된 적 없다면 현재 시점을 기록한다.
     * 크기가 x로 동일한 수가 입력된 적 있다면 두 시점 사이의 구간 최대값을 확인하여 x보다 큰 지 확인한다.
     *
     * 한 번이라도 구간 최대값이 x보다 큰 경우가 등장하면 이 배열은 이미 "이상한 배열"이 아니다.
     * 모든 구간이 조건을 충족하면 이 배열은 "이상한 배열"이다.
     * 검수해야 할 구간이 아예 없다면 조건을 미충족한 것은 아니므로 "이상한 배열"이다.
     */

    static int n, p;
    static int[] tree;
    static Map<Integer, Integer> map = new HashMap<>();

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int tc = Integer.parseInt(br.readLine());

        StringBuilder sb = new StringBuilder();
        StringTokenizer st;

        while(tc-- > 0) {
            n = Integer.parseInt(br.readLine());
            build();

            boolean flag = true;
            st = new StringTokenizer(br.readLine());
            for(int i=0; i<n; i++) {
                int val = Integer.parseInt(st.nextToken());
                if(map.containsKey(val)) {
                    int last = map.get(val);
                    int max = getMax(last + 1, i - 1);
                    if(max > val) {
                        flag = false;
                        break;
                    }
                }

                map.put(val, i);
                update(i, val);
            }

            sb.append(flag ? "Yes" : "No").append("\n");
        }

        System.out.print(sb);
    }

    static void build() {
        p = 1;
        while(p < n) p <<= 1;
        tree = new int[p*2];
        map.clear();
    }

    static int getMax(int left, int right) {
        left += p; right += p;

        int max = 0;
        while(left <= right) {
            if(left % 2 == 1) max = Math.max(max, tree[left++]);
            if(right % 2 == 0) max = Math.max(max, tree[right--]);
            left >>= 1; right >>= 1;
        }

        return max;
    }

    static void update(int idx, int val) {
        idx += p;
        tree[idx] = val;

        while(idx > 1) {
            idx >>= 1;
            tree[idx] = Math.max(tree[idx << 1], tree[idx << 1 | 1]);
        }
    }

}