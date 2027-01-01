package gold_4;

import java.io.*;
import java.util.*;

public class Main_13250 {

    /*
     * 자료구조 및 알고리즘 : DP, 확률과 기댓값
     *
     * 사탕을 적어도 N개 받을 때까지 주사위를 던지는 횟수의 기댓값을 구해야 함
     * 기댓값 = 나올 수 있는 각 결과 값 × 그 결과가 나올 확률의 합 (= 무한히 반복했을 때의 평균)
     * 모든 경우를 나열하면 경우의 수가 폭발하므로, 상태별 기댓값을 숫자 하나로 저장함
     *
     * dp[x] : 사탕을 x개 더 받아야 할 때, 앞으로 던질 횟수의 기댓값
     * -> 앞으로의 과정은 지금까지의 기록과 무관하게 남은 개수 x로만 결정됨
     *
     * 다음 한 번을 던지면 (던진 1번) + (남은 상황에서 더 던질 횟수)가 됨
     * -> 눈 k(1~6)가 각각 1/6 확률로 나오고, 그 뒤의 상황은 dp[x-k]
     * -> dp[x] = 1 + (1/6) × (dp[x-1] + dp[x-2] + ... + dp[x-6])
     * -> x-k <= 0이면 이미 N개 이상을 받은 상태이므로 0
     */

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());

        double[] dp = new double[n+1];
        dp[0] = 0;
        dp[1] = 1;

        for(int i=2; i<=n; i++) {
            double sum = 0;

            for(int j=1; j<=6 && i-j>0; j++) sum += dp[i-j];
            dp[i] = 1 + (sum / 6);
        }

        System.out.println(dp[n]);
    }

}