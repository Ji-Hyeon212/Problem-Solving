import java.io.*;
import java.util.*;

public class Main {
    static int K, N;
    static int[] cables;
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        K = Integer.parseInt(st.nextToken());
        N = Integer.parseInt(st.nextToken());;
        cables = new int[K];
        for(int i = 0; i < K; i++){
            cables[i] = Integer.parseInt(br.readLine());
        }
        Arrays.sort(cables);
        long left = 1;
        long right = cables[K-1];
        long result = 0;
        while(left <= right){
            long mid = (left + right) / 2;
            if(countCables(mid) >= N){
                result = mid;
                left = mid + 1;
            } else{
                right = mid - 1;
            }
        }
        System.out.println(result);
    }

    static long countCables(long length){
        long count = 0; 
        for(int i = 0; i < K; i++){
            count += cables[i] / length;
        }
        return count;
    }
}
