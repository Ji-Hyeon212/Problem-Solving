import java.util.*;
import java.io.*;

public class Main {
  static class Node{
    int pos;
    int time;
    Node(int pos, int time){
      this.pos = pos;
      this.time = time;
    }
  }
  static int MAX = 100000;
  static int N, K; // 수빈, 동생 위치
  static int[] dist; // 현재 위치까지 도달하는 데 걸린 최소 시간
  public static void main(String[] args) throws Exception{
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    StringTokenizer st = new StringTokenizer(br.readLine());
    N = Integer.parseInt(st.nextToken());
    K = Integer.parseInt(st.nextToken());
    dist = new int[MAX+1];
    Arrays.fill(dist, Integer.MAX_VALUE);
    System.out.println(bfs(N, 0));
  }
  
  static int bfs(int n, int t){
    Deque<Node> q = new ArrayDeque<>();

    q.offer(new Node(n, t));
    dist[n] = 0;

    while(!q.isEmpty()){
      Node node = q.poll();
      int curr = node.pos;
      int time = node.time;
        
      if (time > dist[curr]) continue;
      if (curr == K) return time;

      int[] nexts = {curr-1, curr+1, 2*curr};
      int[] times = {1,1,0};

      for (int i = 0; i < 3; i++){
        int newTime = time + times[i];
        int next = nexts[i];

        if(next < 0 || next > MAX) continue;
        if(dist[next] <= newTime) continue;

        dist[next] = newTime;
        
        if(times[i] == 0){
          q.offerFirst(new Node(next, newTime));
        } else {
          q.offerLast(new Node(next, newTime));
        }
      }
    }
    return -1;
  }
}
