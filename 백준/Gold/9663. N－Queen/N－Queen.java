import java.io.*;

public class Main {
    static int N;
    static int[] queens;
    static int answer = 0;

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        N = Integer.parseInt(br.readLine());

        queens = new int[N];
        dfs(0);
        System.out.println(answer);
    }

    static void dfs(int row) {
        if (row == N) {
            answer++;
            return;
        }
        for (int col = 0; col < N; col++) {
            if (isPossible(row, col)) {
                queens[row] = col;
                dfs(row + 1);
            }
        }
    }

    static boolean isPossible(int row, int col) {
        for (int i = 0; i < row; i++) {
            // 같은 열에 퀸이 있는 경우
            if (queens[i] == col) {
                return false;
            }
            // 같은 대각선에 퀸이 있는 경우
            if (Math.abs(row - i) == Math.abs(col - queens[i])) {
                return false;
            }
        }
        return true;
    }
}