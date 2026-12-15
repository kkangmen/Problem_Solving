import java.util.*;

class Solution {
    static int[] dx = {0, 1, 0, -1};
    static int[] dy = {1, 0, -1, 0};
    static boolean[][] isVisited;
    public boolean bfs(String[] place, int x, int y){
        // 현재 위치와 거리=0 큐에 삽입
        Queue<int[]> q = new LinkedList<>();
        q.offer(new int[]{x, y, 0});
        isVisited = new boolean[5][5];
        isVisited[x][y] = true;
        // 큐가 빌때까지
        while (!q.isEmpty()){
            // 큐 poll
            int[] curNode = q.poll();
            if (curNode[2] >= 2) continue;
            
            // System.out.println("큐 poll = " + curNode[0] + " " + curNode[1]);
            for (int i = 0; i < 4; i++){
                int nx = curNode[0] + dx[i];
                int ny = curNode[1] + dy[i];
                // 상하좌우 이동 가능하고
                if (0 <= nx && nx < 5 && 0 <= ny && ny < 5 && !isVisited[nx][ny]){
                    // "O"이라면 
                    if (place[nx].charAt(ny) == 'O'){
                        // 거리 1 증가 후 큐에 삽입
                        q.offer(new int[]{nx, ny, curNode[2]+1});
                        isVisited[nx][ny] = true;
                    }
                    // "P"라면 중단
                    if (place[nx].charAt(ny) == 'P'){
                        return false;
                    }
                }
            }
        }
        return true;
    }
    
    public int[] solution(String[][] places) {
        int[] answer = new int[places.length];
        Arrays.fill(answer, 1);
        
        // places마다 반복
        for (int i = 0; i < places.length; i++){
            boolean flag = true;
            String[] place = places[i];
            // 각 줄마다 반복
            for (int j = 0; j < place.length; j++){
                String str = places[i][j];
                for (int k = 0; k < str.length(); k++){
                    // 만약 P이고 위반이라면 중단
                    if (places[i][j].charAt(k) == 'P' && !bfs(place, j, k)){
                        // System.out.println("위치: " + j + " " + k + " 불가능");
                        flag = false;
                        break;
                    }
                }
                if (!flag) break;
            }
            if (!flag) {
                answer[i] = 0;
                continue;
            }
        }
        return answer;
    }
}