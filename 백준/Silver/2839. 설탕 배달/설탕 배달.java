import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int answer = -1;

        for (int i = N/5; i >= 0; i--){
            int remain = N - (5*i);
            if (remain % 3 == 0){
                answer = i + (remain/3);
                break;
            }
        }
        System.out.println(answer);
    }
}
