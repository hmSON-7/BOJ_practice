package silver_1;

import java.io.*;
import java.util.*;

public class Main_14651 {

    /*
     * 자료구조 및 알고리즘 : 수학, (DP)
     *
     * 숫자 3개(0, 1, 2)만 사용해서 만들 수 있는 3의 배수 개수를 구한다.
     * 3의 배수는 특수한 규칙 하나가 있다. 3의 배수는 모든 자릿수의 합도 3의 배수이다.
     * 따라서 각 숫자에 0, 1, 2를 더했을 때의 3으로 나눈 뒤 나머지가 0, 1, 2에 해당하는 값이 몇 개인가를 확인하는 것과 동일하다.
     * 0 : 0 2 6 18 54 ...
     * 1 : 1 2 6 18 54 ...
     * 2 : 1 2 6 18 54 ...
     *
     * 사실상 2자릿수 이상부터 3으로 나눈 나머지가 0, 1, 2인 값의 수가 모두 동일해진다.
     * 따라서 점화식을 세우면 다음과 같다.
     * -> dp[i] = 0 (i == 1)
     * -> dp[i] = dp[i-1] * 3 (mod 1,000,000,009) (i >= 2)
     * 근데 이러면 dp 배열이 굳이 필요할까?
     */

    static final int MOD = 1_000_000_009;

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());

        if(n == 1) {
            System.out.println("0");
            return;
        }

        long res = 2;
        for(int i=3; i<=n; i++) {
            res = res * 3 % MOD;
        }

        System.out.println(res);
    }

}