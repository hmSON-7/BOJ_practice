package gold_5;

import java.io.*;
import java.util.*;

public class Main_20444 {

    /*
     * 자료구조 및 알고리즘 : 수학, 이분 탐색
     *
     * 가위질로 만들 수 있는 총 조각 수는 (가로로 자른 횟수 + 1) * (세로로 자른 횟수 + 1)
     * n= 4일 때 만들어질 수 있는 조각의 수는 3가지
     * - (0+1) * (4+1) = 5
     * - (1+1) * (3+1) = 8
     * - (2+1) * (2+1) = 9
     * 두 방향으로 자른 횟수 차가 작을 수록 총 조각 수가 늘어나는 형태
     *
     * 따라서 가로로 자른 횟수를 임의로 정하면 세로로 자른 횟수도 정해지며,
     * 그 결과에 따라 가로로 자른 횟수의 범위를 구체화할 수 있다.
     */

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        long k = Long.parseLong(st.nextToken());

        int lo = 0, hi = n/2;
        while(lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            long cnt = getPieceCnt(mid, n - mid);

            if(cnt == k) {
                System.out.println("YES");
                return;
            } else if(cnt < k) {
                lo = mid + 1;
            } else {
                hi = mid - 1;
            }
        }

        System.out.println("NO");
    }

    // (height = 2^31 - 1)로 주어질 가능성이 있어서 처음부터 long 타입으로 받아야 정상적으로 계산됨
    static long getPieceCnt(long width, long height) {
        return (width + 1) * (height + 1);
    }

}