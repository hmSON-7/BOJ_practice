package silver_1;

import java.io.*;
import java.util.*;

public class Main_20364 {

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int q = Integer.parseInt(st.nextToken());

        boolean[] isOccupied = new boolean[n+1];
        StringBuilder sb = new StringBuilder();

        for(int i=0; i<q; i++) {
            int query = Integer.parseInt(br.readLine());

            int idx = query, occupied = 0;
            while(idx > 0) {
                if(isOccupied[idx]) occupied = idx;
                idx /= 2;
            }

            if(occupied == 0) isOccupied[query] = true;
            sb.append(occupied).append("\n");
        }

        System.out.println(sb);
    }

}