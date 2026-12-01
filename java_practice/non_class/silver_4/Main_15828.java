package silver_4;

import java.io.*;
import java.util.*;

public class Main_15828 {

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());

        int front = 0, rear = 0;
        int[] queue = new int[200_000];
        while(true) {
            int packet = Integer.parseInt(br.readLine());
            if(packet == -1) break;

            if(packet == 0) {
                front++;
            } else if(rear - front < n) {
                queue[rear++] = packet;
            }
        }

        if(front == rear) {
            System.out.println("empty");
            return;
        }

        StringBuilder sb = new StringBuilder();
        for(int i=front; i<rear; i++) {
            sb.append(queue[i]).append(" ");
        }
        System.out.println(sb);
    }

}