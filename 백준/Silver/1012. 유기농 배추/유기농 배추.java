import java.io.*;
import java.util.*;

public class Main {
    static int T, M, N, K; // 테케 수, 가, 세, 배추 위치 개수
    static int[][] land;
    static boolean[][] visited;
    static int[][] lettuces;
    static int answer;
    static int[] dr = {-1, 0, 1, 0};
    static int[] dc = {0, 1, 0, -1};
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        T = Integer.parseInt(br.readLine());
        for (int t = 0; t < T; t++){
            StringTokenizer st = new StringTokenizer(br.readLine());
            M = Integer.parseInt(st.nextToken());
            N = Integer.parseInt(st.nextToken());
            K = Integer.parseInt(st.nextToken());
            land = new int[N][M];
            visited = new boolean[N][M];
            lettuces = new int[K][2];
            answer = 0;

            for (int k = 0; k <K; k++){
                st = new StringTokenizer(br.readLine());
                int c = Integer.parseInt(st.nextToken());
                int r = Integer.parseInt(st.nextToken());

                land[r][c] = 1;
                
                lettuces[k][0] = r; // 행
                lettuces[k][1] = c; // 열
            }

            for (int k = 0; k< K; k++){
                int r = lettuces[k][0];
                int c = lettuces[k][1];
                if (!visited[r][c]) {
                    dfs(r, c);
                    answer++;
                }
            }
            System.out.println(answer);
        }
    }

    static void dfs(int r, int c){
        visited[r][c] = true;
        for (int d = 0; d < 4; d++){
            int nr = r + dr[d];
            int nc = c + dc[d];

            if(!inRange(nr, nc)) continue;
            if(visited[nr][nc]) continue;
            if(land[nr][nc] == 0) continue;

            dfs(nr, nc);
        }
    }

    static boolean inRange(int r, int c) {
        return r >= 0 && r < N && c >= 0 && c < M;
    }
}