package silver_2;

import java.io.*;
import java.util.*;

public class Main_13565 {

    /*
     * 자료구조 및 알고리즘 : BFS
     *
     * 격자 그래프 최상단의 모든 흰색 칸(0)이 시작점인 멀티 소스 BFS 또는 DFS
     * 어느 경로로든 흰색 칸만 통과하여 최하단의 흰색 칸까지 도달할 수 있는지 판단하는 문제
     * 격자의 크기는 최소 2*2이므로 최상단 == 최하단인 경우는 없음
     */

    static int r, c;
    static int[] dy = {1, 0, 0, -1}, dx = {0, -1, 1, 0};

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        r = Integer.parseInt(st.nextToken());
        c = Integer.parseInt(st.nextToken());

        boolean[][] conductable = new boolean[r][c];
        for(int i=0; i<r; i++) {
            char[] line = br.readLine().toCharArray();
            for(int j=0; j<c; j++) {
                conductable[i][j] = line[j] == '0';
            }
        }

        Queue<int[]> q = new ArrayDeque<>();
        for(int i=0; i<c; i++) {
            if(conductable[0][i]) {
                q.offer(new int[]{0, i});
                conductable[0][i] = false;
            }
        }

        while(!q.isEmpty()) {
            int[] cur = q.poll();

            for(int i=0; i<4; i++) {
                int y = cur[0] + dy[i];
                int x = cur[1] + dx[i];
                if(!isIn(y, x) || !conductable[y][x]) continue;
                if(y == r-1) {
                    System.out.println("YES");
                    return;
                }

                q.offer(new int[]{y, x});
                conductable[y][x] = false;
            }
        }

        System.out.println("NO");
    }

    static boolean isIn(int y, int x) {
        return y >= 0 && y < r && x >= 0 && x < c;
    }

}