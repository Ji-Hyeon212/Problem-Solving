import java.util.*;
import java.io.*;
 
public class Solution {
 
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        for (int tc = 1; tc <= 10; tc++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int V = Integer.parseInt(st.nextToken());
            int E = Integer.parseInt(st.nextToken());
            //adjacent list
            List<Integer>[] graph = new ArrayList[V + 1];
             
            for (int i = 1; i <= V; i++) {
                graph[i] = new ArrayList<>();
            }
             
            int[] indegree = new int[V+1];
            st = new StringTokenizer(br.readLine());
             
            for (int i = 0; i < E; i++) {
                int from = Integer.parseInt(st.nextToken());
                int to = Integer.parseInt(st.nextToken());
                graph[from].add(to);
                indegree[to]++;
            }
             
            Queue<Integer> queue = new ArrayDeque<>();
             
            for(int i = 1; i<=V; i++) {
                if(indegree[i] == 0) {
                    queue.offer(i);
                }
            }
             
            StringBuilder sb = new StringBuilder();
             
            while(!queue.isEmpty()) {
                int current = queue.poll();
                sb.append(current).append(" ");
                for (int next: graph[current]) {
                    indegree[next]--;
                     
                    if(indegree[next]==0) {
                        queue.offer(next);
                    }
                }
            }
            System.out.println("#" + tc + " " + sb);
        }
    }
 
}
