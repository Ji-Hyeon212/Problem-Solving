import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());

        int minPackage = Integer.MAX_VALUE;
        int minSingle = Integer.MAX_VALUE;

        for (int i = 0; i < M; i++) {
            st = new StringTokenizer(br.readLine());

            int packagePrice = Integer.parseInt(st.nextToken());
            int singlePrice = Integer.parseInt(st.nextToken());

            minPackage = Math.min(minPackage, packagePrice);
            minSingle = Math.min(minSingle, singlePrice);
        }

        // 패키지만 구매
        int cost1 = ((N + 5) / 6) * minPackage;

        // 낱개만 구매
        int cost2 = N * minSingle;

        // 패키지 + 낱개 구매
        int cost3 = (N / 6) * minPackage + (N % 6) * minSingle;

        int answer = Math.min(cost1, Math.min(cost2, cost3));

        System.out.println(answer);
    }
}