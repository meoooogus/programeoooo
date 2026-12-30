import java.io.*;
import java.util.*;

public class Main {
    static int[][] grid;
    static int[][] visited;
    static int[] dr = new int[]{-1, 1, 0, 0};
    static int[] dc = new int[]{0, 0, -1, 1};
    static Deque<int[]> q = new ArrayDeque<>();
    static int N, M;
    static int amount = 0;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        M = Integer.parseInt(st.nextToken());
        N = Integer.parseInt(st.nextToken());
        grid = new int[N][M];
        visited = new int[N][M];
        
        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < M; j++) {
                int val = Integer.parseInt(st.nextToken());
                grid[i][j] = val;
                if (val == 1) {
                    q.offer(new int[]{i, j});
                    visited[i][j] = 1;
                } else if (val == 0) {
                    amount++;
                }
            }
        }
        if (amount == 0) System.out.println(0);
        else System.out.println(bfs());
    }
    
    public static int bfs() {
        int result = 0;
        while (!q.isEmpty()) {
            int[] cur = q.poll();
            for (int d = 0; d < 4; d++) {
                int nr = cur[0] + dr[d];
                int nc = cur[1] + dc[d];
                if (nr < 0 || nr >= N || nc < 0 || nc >= M) continue;
                if (grid[nr][nc] == -1) continue;
                if (visited[nr][nc] != 0) continue;
                visited[nr][nc] = visited[cur[0]][cur[1]] + 1;
                result = visited[nr][nc];
                q.offer(new int[]{nr, nc});
                amount--;
            }
        }
        if (amount != 0) return -1;
        return result-1;
    }
}
