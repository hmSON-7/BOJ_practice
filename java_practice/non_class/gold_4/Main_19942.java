package gold_4;

import java.io.*;
import java.util.*;

public class Main_19942 {

    static int n, mp, mf, ms, mv, minCost = Integer.MAX_VALUE;
    static int[] pro, fat, sug, vit, cost;
    static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        n = Integer.parseInt(br.readLine());

        StringTokenizer st = new StringTokenizer(br.readLine());
        mp = Integer.parseInt(st.nextToken());
        mf = Integer.parseInt(st.nextToken());
        ms = Integer.parseInt(st.nextToken());
        mv = Integer.parseInt(st.nextToken());

        pro = new int[n];
        fat = new int[n];
        sug = new int[n];
        vit = new int[n];
        cost = new int[n];

        for(int i=0; i<n; i++) {
            st = new StringTokenizer(br.readLine());
            pro[i] = Integer.parseInt(st.nextToken());
            fat[i] = Integer.parseInt(st.nextToken());
            sug[i] = Integer.parseInt(st.nextToken());
            vit[i] = Integer.parseInt(st.nextToken());
            cost[i] = Integer.parseInt(st.nextToken());
        }

        backtrack(0, 0, 0, 0, 0, 0, 0);
        System.out.print(minCost == Integer.MAX_VALUE ? -1 : sb);
    }

    static void backtrack(int p, int f, int s, int v, int c, int idx, int selected) {
        if(checkNutrient(p, f, s, v)) {
            if(c < minCost) {
                minCost = c;
                inputList(c, selected);
            }
            return;
        }

        for(int i=idx; i<n; i++) {
            backtrack(
                    p + pro[i], f + fat[i], s + sug[i], v + vit[i],
                    c + cost[i], i+1, selected | (1 << i)
            );
        }
    }

    static void inputList(int c, int selected) {
        sb.setLength(0);
        sb.append(c).append("\n");

        for(int i=0; i<n; i++) {
            if((selected & (1 << i)) != 0) sb.append(i+1).append(" ");
        }
    }

    static boolean checkNutrient(int p, int f, int s, int v) {
        return p >= mp && f >= mf && s >= ms && v >= mv;
    }

}