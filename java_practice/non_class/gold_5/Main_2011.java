package gold_5;

import java.io.*;
import java.util.*;

public class Main_2011 {

    /*
     * 자료구조 및 알고리즘 : DP
     *
     * A=1, B=2, ..., Z=26으로 암호화된 숫자열을 해석할 수 있는 경우의 수를 구해야 함
     * 각 자리는 혼자 한 글자가 되거나(1~9), 앞자리와 묶여 두 자리 글자(10~26)가 될 수 있음
     * -> i번째 자리에서 끝나는 해석을 마지막 글자의 길이에 따라 두 상태로 나눔
     *
     * - singleDP[i] : i번째 자리가 한 자리 글자로 끝나는 경우의 수 = singleDP[i-1] + doubleDP[i-1] (현재 자리가 0이 아닐 때)
     * - doubleDP[i] : (i-1, i)번째 자리가 두 자리 글자로 끝나는 경우의 수 = singleDP[i-1] (두 자리가 10~26일 때)
     *
     * 0은 혼자 글자가 될 수 없고 반드시 10 또는 20으로만 쓰일 수 있음
     * -> 첫 자리가 0이거나, 0 앞에 1 또는 2가 없으면 잘못된 암호문이므로 0 출력
     */

    static final int MOD = 1_000_000;

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        char[] line = br.readLine().toCharArray();

        // 첫 자릿수가 0인가? -> 잘못된 암호문
        if(line[0] == '0') {
            System.out.println(0);
            return;
        }

        int len = line.length;

        int[] singleDP = new int[len], doubleDP = new int[len];
        singleDP[0] = 1;
        char prev = line[0];

        for(int i=1; i<len; i++) {
            char cur = line[i];
            // 현재 숫자가 0인가?
            if(cur == '0') {
                // 앞 자릿수가 1 또는 2가 아닌가? -> 잘못된 암호문
                if(prev != '1' && prev != '2') {
                    System.out.println(0);
                    return;
                }
            } else {
                singleDP[i] = (singleDP[i-1] + doubleDP[i-1]) % MOD;
            }

            // 앞 자릿수 + 현재 숫자를 붙인 값이 10~26 사이인가?
            if(prev == '1' || (prev == '2' && cur >= '0' && cur <= '6')) {
                doubleDP[i] = singleDP[i-1];
            }

            prev = cur;
        }

        System.out.println((singleDP[len-1] + doubleDP[len-1]) % MOD);
    }

}