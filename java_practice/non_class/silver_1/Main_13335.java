package silver_1;

import java.io.*;
import java.util.*;

public class Main_13335 {

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int len = Integer.parseInt(st.nextToken());
        int limit = Integer.parseInt(st.nextToken());

        int[][] queue = new int[n][2];
        int front = 0, rear = 0, time = 0, weight = 0;

        st = new StringTokenizer(br.readLine());
        for(int i=0; i<n; i++) {
            time++;

            int curWeight = Integer.parseInt(st.nextToken());
            while(rear - front > 0 && weight + curWeight > limit) {
                weight -= queue[front][1];
                time = Math.max(time, queue[front][0] + len);
                front++;
            }

            queue[rear][0] = time;
            queue[rear][1] = curWeight;
            weight += curWeight;
            rear++;
        }

        while(rear - front > 0) {
            time = queue[front++][0] + len;
        }

        System.out.println(time);
    }

}