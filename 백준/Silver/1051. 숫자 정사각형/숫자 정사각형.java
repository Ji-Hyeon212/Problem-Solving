import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());

        char[][] grid = new char[N][M];

        for (int i = 0; i < N; i++) {
            grid[i] = br.readLine().toCharArray();
        }

        int answer = 1;

        for (int r = 0; r < N; r++) {
            for (int c = 0; c < M; c++) {
                for (int len = 1; len <= Math.min(N - r, M - c); len++) {
                    char a = grid[r][c];
                    char b = grid[r][c + len - 1];
                    char d = grid[r + len - 1][c];
                    char e = grid[r + len - 1][c + len - 1];

                    if (a == b && b == d && d == e) {
                        answer = Math.max(answer, len * len);
                    }
                }
            }
        }

        System.out.println(answer);
    }
}