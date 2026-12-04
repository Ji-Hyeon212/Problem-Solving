import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.PriorityQueue;
 
public class Solution {
    static int N; // 지도 크기
    static int[][] map; // 지도
    static int[][] dist; // 시작부터 해당 칸까지 최소 복구 비용
     
    static int[] dr = {-1, 1, 0, 0};
    static int[] dc = {0, 0, -1, 1};
     
    static final int INF = Integer.MAX_VALUE;
     
    static class Node implements Comparable<Node>{
        int r;
        int c;
        int cost;
         
        Node(int r, int c, int cost){
            this.r = r;
            this.c = c;
            this.cost = cost;
        }
         
        public int compareTo(Node o) {
            return Integer.compare(this.cost, o.cost);
        }
    }
     
    public static void main(String[] args) throws NumberFormatException, IOException {
        // TODO Auto-generated method stub
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int T = Integer.parseInt(br.readLine());
        for (int tc = 1; tc <= T; tc++) {
            N = Integer.parseInt(br.readLine());
            map = new int[N][N];
            dist = new int [N][N];
            //지도 입력
            for (int i = 0; i < N; i++) {
                String line = br.readLine();
                for (int j = 0; j < N; j++) {
                    map[i][j] = line.charAt(j) - '0';
                }
            }
            int answer = dijkstra();
            System.out.println("#" + tc + " " + answer);
             
        }
    }
     
    static int dijkstra() {
        // dist 초기화
        for (int i = 0; i < N; i++) {
            Arrays.fill(dist[i], INF);
        }
        // 시작점 거리 0
        PriorityQueue<Node> pq= new PriorityQueue<>();
        dist[0][0] = 0;
        pq.offer(new Node(0, 0, 0));
        // 우선순위 큐
        while (!pq.isEmpty()) {
            Node cur = pq.poll();
             
            if (cur.cost > dist[cur.r][cur.c]) {
                continue;
            }
             
            if (cur.r == N-1 && cur.c == N-1) {
                return cur.cost;
            }
             
            // 상하좌우
            for (int i = 0; i < 4; i++) {
                int nr = cur.r + dr[i];
                int nc = cur.c + dc[i];
                 
                if (nr<0 || nr>N-1 || nc<0 || nc>N-1) {
                    continue;
                }
                 
                int newCost = cur.cost + map[nr][nc];
                if(newCost < dist[nr][nc]) {
                    dist[nr][nc] = newCost;
                    pq.offer(new Node(nr, nc, newCost));
                }
            }
        }
        return dist[N-1][N-1];
    }
}