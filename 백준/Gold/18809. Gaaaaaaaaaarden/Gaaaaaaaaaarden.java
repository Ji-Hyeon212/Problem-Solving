import java.io.*;
import java.util.*;

public class Main {
    static class Point {
        int r, c;
        Point (int r, int c) {
            this.r = r;
            this.c = c;
        }
    }

    static int N, M, G, R;
    static int[][] garden;
    static ArrayList<Point> yellowGround;
    static Point[] selectedGrounds;
    static boolean[] isRed;
    static int maxFlower = 0;

    static int[] dr = {-1, 0, 1, 0};
    static int[] dc = {0, 1, 0, -1};

    static final int EMPTY = 0;
    static final int RED = 1;
    static final int GREEN = 2;
    static final int FLOWER = 3;

    public static void main(String[] args) throws IOException {
        // TODO
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());
        G = Integer.parseInt(st.nextToken());
        R = Integer.parseInt(st.nextToken());
        garden = new int[N][M];
        selectedGrounds = new Point[G+R];
        isRed = new boolean[G+R];
        yellowGround = new ArrayList<>();

        for (int r = 0; r < N; r++) {
            st = new StringTokenizer(br.readLine());
            for (int c = 0; c < M; c++) {
                garden[r][c] = Integer.parseInt(st.nextToken());
                if (garden[r][c] == 2) {
                    yellowGround.add(new Point(r, c));
                }
            }
        }
        selectGrounds(0, 0);
        System.out.println(maxFlower);

    }

    static void selectGrounds(int start, int depth) {
        if(depth == G + R) {
            // 빨간색 배양액 뿌릴 땅 R 개 선택
            selectRed(0, 0);
            return;
        } else {
            for (int i = start; i < yellowGround.size(); i++) {
                selectedGrounds[depth] = yellowGround.get(i);
                selectGrounds(i + 1, depth + 1);
            }
        }
    }

    static void selectRed(int start, int depth) {
        if(depth == R) {
            maxFlower = Math.max(maxFlower, bfs());
            return;
        } else {
            for (int i = start; i < R + G; i++){
                isRed[i] = true;
                selectRed(i + 1, depth +1);
                isRed[i] = false;
            }
        }
    }

    static int bfs() {
        int[][] color = new int[N][M];
        int[][] time = new int[N][M];
        int flowerCount = 0;

        Queue<Point> q = new ArrayDeque<>();

        // 배양액 초기 배치
        for (int i = 0; i < G + R; i++) {
            Point p = selectedGrounds[i];

            color[p.r][p.c] = isRed[i] ? RED : GREEN;
            time[p.r][p.c] = 0;

            q.offer(p);
        }

        while (!q.isEmpty()) {
            Point curr = q.poll();

            int r = curr.r;
            int c = curr.c;

            // 꽃이 핀 위치에서는 전파 안함
            if (color[r][c] == FLOWER) continue;

            for (int d = 0; d < 4; d++) {
                int nr = r + dr[d];
                int nc = c + dc[d];

                // 범위 검사
                if (nr < 0 || nr >= N || nc < 0 || nc >= M)
                    continue;

                // 호수 또는 이미 꽃이 핀 위치
                if (garden[nr][nc] == 0) continue;
                if (color[nr][nc] == FLOWER) continue;

                int nextTime = time[r][c] + 1;

                // 아직 배양액이 도착하지 않은 위치
                if (color[nr][nc] == EMPTY) {
                    color[nr][nc] = color[r][c];
                    time[nr][nc] = nextTime;

                    q.offer(new Point(nr, nc));
                }

                // 다른 색 배양액이 동일한 시간에 도착
                else if (color[nr][nc] != color[r][c]
                        && time[nr][nc] == nextTime) {

                    color[nr][nc] = FLOWER;
                    flowerCount++;
                }
            }
        }

        return flowerCount;
    }
}
