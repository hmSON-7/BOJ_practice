package Rank5.gold_2;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Queue;
import java.util.StringTokenizer;

public class Main_16946 {

    /*
     * 자료구조 및 알고리즘 : BFS
     *
     * 각 벽을 부쉈을 때 그 칸에서 이동 가능한 칸 수(mod 10)를 구해야 함
     * 벽마다 BFS를 돌리면 O((RC)²) -> 불가능
     * -> 빈 칸 구역마다 번호를 매기고 크기를 미리 구해 둠
     * -> 벽 칸 = 1 + 상하좌우에 닿은 서로 다른 구역들의 크기 합
     * -> 같은 구역이 여러 방향에서 닿을 수 있으므로 이번 벽에서 더한 구역 번호를 기억해 중복 제거
     */

    static final int MOD = 10;

    static int r, c;
    static int[][] map, visited; // visited[y][x] = 구역 번호 (0이면 벽 또는 미방문)
    static int[] dy = {-1, 0, 1, 0}, dx = {0, 1, 0, -1};
    static Queue<int[]> q = new ArrayDeque<>();

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        r = Integer.parseInt(st.nextToken());
        c = Integer.parseInt(st.nextToken());

        map = new int[r][c];
        for(int i=0; i<r; i++) {
            char[] line = br.readLine().toCharArray();
            for(int j=0; j<c; j++) {
                map[i][j] = line[j] - '0';
            }
        }

        // 빈 칸 구역 라벨링 및 크기 계산
        int idx = 1;
        visited = new int[r][c];
        int[] area = new int[r*c+1]; // area[번호] = 구역 크기, 구역 수는 칸 수를 넘지 않음
        for(int i=0; i<r; i++) {
            for(int j=0; j<c; j++) {
                if(map[i][j] == 1 || visited[i][j] > 0) continue;
                int areaCnt = bfs(i, j, idx);
                area[idx++] = areaCnt;
            }
        }

        StringBuilder sb = new StringBuilder();
        int[] seen = new int[4]; // 현재 벽에서 방향별로 더한 구역 번호
        for(int i=0; i<r; i++) {
            for(int j=0; j<c; j++) {
                if(map[i][j] == 0) {
                    sb.append(0);
                    continue;
                }

                int sum = 1; // 부순 벽 자신
                Arrays.fill(seen, 0);
                for(int k=0; k<4; k++) {
                    int ny = i + dy[k];
                    int nx = j + dx[k];
                    if(!isIn(ny, nx) || visited[ny][nx] == 0 || haveSeen(k, visited[ny][nx], seen)) continue;

                    sum += area[visited[ny][nx]];
                    seen[k] = visited[ny][nx];
                }

                sb.append(sum % MOD);
            }

            sb.append("\n");
        }

        System.out.println(sb);
    }

    // (sy, sx)가 속한 구역에 idx 번호를 매기고 크기 반환
    static int bfs(int sy, int sx, int idx) {
        int areaCnt = 0;
        q.add(new int[]{sy, sx});
        visited[sy][sx] = idx;

        while(!q.isEmpty()) {
            int[] cur = q.poll();
            areaCnt++;

            for(int i=0; i<4; i++) {
                int ny = cur[0] + dy[i];
                int nx = cur[1] + dx[i];
                if(!isIn(ny, nx) || map[ny][nx] == 1 || visited[ny][nx] > 0) continue;

                visited[ny][nx] = idx;
                q.add(new int[]{ny, nx});
            }
        }

        return areaCnt;
    }

    static boolean isIn(int y, int x) {
        return y >= 0 && y < r && x >= 0 && x < c;
    }

    // 앞선 방향(0 ~ idx-1)에서 이미 target 구역을 더했는지 확인
    static boolean haveSeen(int idx, int target, int[] seen) {
        for(int i=0; i<idx; i++) {
            if(seen[i] == target) return true;
        }
        return false;
    }

}