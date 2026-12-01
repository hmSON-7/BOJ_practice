package gold_4;

import java.io.*;
import java.util.*;

public class Main_3078 {

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int range = Integer.parseInt(st.nextToken());

        int[][] queue = new int[n][2];
        int front = 0, rear = 0;
        long cnt = 0;
        int[] nameCnt = new int[21];

        for(int i=0; i<n; i++) {
            if(rear > front && i - queue[front][0] > range) {
                nameCnt[queue[front][1]]--;
                front++;
            }

            int len = br.readLine().length();
            cnt += nameCnt[len];

            queue[rear][0] = i;
            queue[rear][1] = len;
            nameCnt[len]++;
            rear++;
        }

        System.out.println(cnt);
    }

}