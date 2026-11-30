
import java.io.*;
import java.util.*;

public class Main {

    static class Point {
        int l, r, c, time;

        Point(int l, int r, int c, int time) {
            this.l = l;
            this.r = r;
            this.c = c;
            this.time = time;
        }
    }

    static int L, R, C;
    static char[][][] grid;
    static boolean[][][] visited;

    static int[] dl = {0, 0, 0, 0, 1, -1};
    static int[] dr = {-1, 1, 0, 0, 0, 0};
    static int[] dc = {0, 0, -1, 1, 0, 0};

    public static void main(String[] args) throws Exception {
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    StringBuilder sb = new StringBuilder();

    while (true) {
        StringTokenizer st = new StringTokenizer(br.readLine());

        L = Integer.parseInt(st.nextToken());
        R = Integer.parseInt(st.nextToken());
        C = Integer.parseInt(st.nextToken());

        if (L == 0 && R == 0 && C == 0) break;

        grid = new char[L][R][C];
        visited = new boolean[L][R][C];

        Point start = null;

        for (int l = 0; l < L; l++) {
            for (int r = 0; r < R; r++) {
                String str = br.readLine();

                for (int c = 0; c < C; c++) {
                    grid[l][r][c] = str.charAt(c);

                    if (grid[l][r][c] == 'S') {
                        start = new Point(l, r, c, 0);
                    }
                }
            }

            br.readLine(); // 각 층 이후의 빈 줄 소비
        }

        int answer = bfs(start);

        if (answer == -1) {
            sb.append("Trapped!\n");
        } else {
            sb.append("Escaped in ")
              .append(answer)
              .append(" minute(s).\n");
        }
    }

    System.out.print(sb);
}

    static int bfs(Point start) {
        Queue<Point> q = new ArrayDeque<>();

        q.offer(start);
        visited[start.l][start.r][start.c] = true;

        while (!q.isEmpty()) {
            Point curr = q.poll();

            if (grid[curr.l][curr.r][curr.c] == 'E') {
                return curr.time;
            }

            for (int d = 0; d < 6; d++) {
                int nl = curr.l + dl[d];
                int nr = curr.r + dr[d];
                int nc = curr.c + dc[d];

                if (nl < 0 || nl >= L ||
                    nr < 0 || nr >= R ||
                    nc < 0 || nc >= C) {
                    continue;
                }

                if (visited[nl][nr][nc]) continue;
                if (grid[nl][nr][nc] == '#') continue;

                visited[nl][nr][nc] = true;
                q.offer(new Point(nl, nr, nc, curr.time + 1));
            }
        }

        return -1;
    }
}
