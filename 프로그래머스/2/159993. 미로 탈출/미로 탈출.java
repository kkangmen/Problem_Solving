import java.util.*;

class Solution {
    char[][] graph;
    int[][] distance;
    int[] start;
    int[] labber;
    int[] end;
    int[] dx = {0, 1, 0, -1};
    int[] dy = {1, 0, -1, 0};
    
    public int bfs(int[] begin, int[] point, int row, int col){
        // 큐, distance 선언
        Queue<int[]> q = new LinkedList<>();
        distance = new int[row][col];
        for (int i = 0; i < row; i++){
            Arrays.fill(distance[i], -1);
        }
        q.offer(new int[]{begin[0], begin[1]});
        distance[begin[0]][begin[1]] = 0;
        
        // 큐가 빌때까지
        while (!q.isEmpty()){
            int[] node = q.poll();
            // 상하좌우로 이동하면서
            for (int i = 0; i < 4; i++){
                int nx = node[0] + dx[i];
                int ny = node[1] + dy[i];
                if (0 <= nx && nx < row && 0 <= ny && ny < col){            
                    // 새로운 지점이 "O"라면 방문 처리 후, 큐에 삽입
                    if (graph[nx][ny] != 'X' && distance[nx][ny] == -1){
                        q.offer(new int[]{nx, ny});
                        distance[nx][ny] = distance[node[0]][node[1]] + 1;
                    }
                    // 새로운 지점이 "L이라면 distance 리턴"
                    if (nx == point[0] && ny == point[1]) {
                        return distance[node[0]][node[1]] + 1;
                    }
                }
            }
        }
        return 0;
    }
    public int solution(String[] maps) {
        
        // maps를 통해 graph를 만들고 삽입 (시작점, 레버, 끝점 저장)
        graph = new char[maps.length][maps[0].length()];
        for (int i = 0; i < maps.length; i++){
            for (int j = 0; j < maps[0].length(); j++){
                graph[i][j] = maps[i].charAt(j);
                if (graph[i][j] == 'S') start = new int[]{i, j};
                if (graph[i][j] == 'L') labber = new int[]{i, j};
                if (graph[i][j] == 'E') end = new int[]{i, j};
            }
        }
        
        // 시작점으로부터 레버까지 bfs
        int toLabber = bfs(start, labber, maps.length, maps[0].length());
        
        // 만약 1차 bfs의 리턴값이 0이라면 -1 리턴
        if (toLabber == 0) return -1;

        // 레버로부터 끝점까지 bfs
        int toEnd = bfs(labber, end, maps.length, maps[0].length());
        
        // 만약 2차 bfs의 리턴값이 0이라면 -1 리턴
        if (toEnd == 0) return -1;
        
        // 아니라면 1차 bfs + 2차 bfs를 더한 값이 정답
        return toLabber + toEnd;
    }
}