package silver_5;

import java.io.*;
import java.util.*;

public class Main_13301 {

    /*
     * 자료구조 및 알고리즘 : DP
     *
     * 한 변이 1인 정사각형 타일부터 시작하여 나선 모양으로 계속 정사각형 타일을 붙인다.
     * 나선 모양으로 돌리면서 붙이게 될 정사각형 타일의 변 길이는 현재 직사각형의 긴 변의 길이와 같게 한다.
     * 따라서 각 시점마다 붙여야 할 정사각형 타일의 변 길이는 직전에 붙인 정사각형 타일 2개의 변 길이와 같다.
     * -> 피보나치 수열
     *
     * 구해야 하는 것은 모든 타일 n개를 붙인 뒤 직사각형의 둘레이다.
     * 각 정사각형 타일의 변 길이를 dp[i]라 할 때, 완성된 직사각형의 짧은 변은 dp[n], 긴 변은 dp[n+1] = dp[n] + dp[n-1]이다.
     * 결과가 int 타입 범위를 넘길 수 있음에 주의
     */

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());

        long[] dp = new long[n+1];
        dp[0] = 0;
        dp[1] = 1;

        for(int i=2; i<=n; i++) {
            dp[i] = dp[i-1] + dp[i-2];
        }

        System.out.println(2 * (2 * dp[n] + dp[n-1]));
    }

}