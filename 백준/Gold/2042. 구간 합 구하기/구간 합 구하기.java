import java.io.*;
import java.util.*;

public class Main {
    static int n;
    static long[] tree;

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());
        int k = Integer.parseInt(st.nextToken());

        long[] numbers = new long[n + 1];
        tree = new long[n + 1];

        for (int i = 1; i <= n; i++) {
            numbers[i] = Long.parseLong(br.readLine());
            tree[i] = numbers[i];
        }

        // 완성된 구간 합을 다음 상위 구간에 전달
        for (int i = 1; i <= n; i++) {
            int parent = i + (i & -i);
            if (parent <= n) {
                tree[parent] += tree[i];
            }
        }

        StringBuilder output = new StringBuilder();

        for (int i = 0; i < m + k; i++) {
            st = new StringTokenizer(br.readLine());
            int operation = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());

            if (operation == 1) {
                long newValue = Long.parseLong(st.nextToken());
                long difference = newValue - numbers[b];

                numbers[b] = newValue;
                add(b, difference);
            } else {
                int c = Integer.parseInt(st.nextToken());
                output.append(prefixSum(c) - prefixSum(b - 1)).append('\n');
            }
        }

        System.out.print(output);
    }
    
    static void add(int index, long difference) {
        for (int i = index; i <= n; i += i & -i) {
            tree[i] += difference;
        }
    }

    static long prefixSum(int index) {
        long sum = 0;

        for (int i = index; i > 0; i -= i & -i) {
            sum += tree[i];
        }

        return sum;
    }
}