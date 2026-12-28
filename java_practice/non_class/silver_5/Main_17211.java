package silver_5;

import java.io.*;
import java.util.*;

public class Main_17211 {

    /*
     * 자료구조 및 알고리즘 : DP
     *
     * N일 뒤 기분 좋은 날일 확률과 싫은 날일 확률을 순서대로 출력해야 함
     * 주어지는 정보는 현재 기분과 당일 기분에 따라 다음 날의 기분이 정해지는 확률 정보
     * DP 배열 2개를 이용해 각 날짜마다 기분이 좋은 날일 확률과 싫은 날일 확률을 기록
     *
     * 당일 기분이 좋을 확률 = (전날 기분이 좋을 확률 * 그 다음날도 기분이 좋을 확률) + (전날 기분이 나쁠 확률 * 그 다음 날은 기분이 좋을 확률)
     * 당일 기분이 나쁠 확률 = (전날 기분이 좋을 확률 * 그 다음날은 기분이 나쁠 확률) + (전날 기분이 나쁠 확률 * 그 다음 날도 기분이 나쁠 확률)
     */

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        char cur = st.nextToken().charAt(0);

        double[] good = new double[n+1], bad = new double[n+1];
        // 0번째는 현재. 현재 기분의 확률을 1.00으로 초기화
        if(cur == '0') good[0] = 1.00;
        else bad[0] = 1.00;

        st = new StringTokenizer(br.readLine());
        double[] prob = new double[4]; // { good -> good, good -> bad, bad -> good, bad -> bad }
        for(int i=0; i<4; i++) {
            prob[i] = Double.parseDouble(st.nextToken());
        }

        for(int i=1; i<=n; i++) {
            good[i] = (good[i-1] * prob[0]) + (bad[i-1] * prob[2]);
            bad[i] = (good[i-1] * prob[1]) + (bad[i-1] * prob[3]);
        }

        System.out.println(Math.round(good[n] * 1000));
        System.out.println(Math.round(bad[n] * 1000));

        /*
        원래 이렇게 써서 제출했었는데
        System.out.println((int)(good[n] * 1000));
        System.out.println((int)(bad[n] * 1000));

        옳은 방식은 아님. 다만 절대 오차 허용 범위를 벗어나지 않아 강제 형변환을 해도 문제 없이 제출됨
        물론 의도를 따졌을 때, 당연히 Math.round()를 써야 하는 게 맞음
         */
    }
}