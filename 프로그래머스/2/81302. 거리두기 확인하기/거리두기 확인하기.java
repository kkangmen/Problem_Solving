import java.util.*;

class Solution {
    int[] dx = {0, 1, 0, -1};
    int[] dy = {1, 0, -1, 0};
    
    public boolean isPossible(int row, int col, String[] place){
        // bfs (경로까지)
        Queue<int[]> q = new LinkedList<>();
        q.offer(new int[]{row, col, 0});
        boolean[][] isVisited = new boolean[5][5];
        isVisited[row][col] = true;
        
        // 큐가 빌때까지
        while (!q.isEmpty()){
            // 큐 팝
            int[] node = q.poll();
            
            // 거리가 2이상이라면 continue
            if (node[2] == 2) continue;
            
            // 동서남북으로 이동하면서
            for (int i = 0; i < 4; i++){
                int nx = node[0] + dx[i];
                int ny = node[1] + dy[i];
                if (0 <= nx && nx < 5 && 0 <= ny && ny < 5){
                    // "O"이고 거리가 0이라면 큐에 푸시 (경로 1 추가)
                    if (place[nx].charAt(ny) == 'O'){
                        q.offer(new int[]{nx, ny, node[2]+1});
                    }
                    // "P"이고 시작점이 아니라면 그 즉시 false 리턴
                    if (place[nx].charAt(ny) == 'P' && !isVisited[nx][ny]) return false;
                }
            }
        }
        return true;
    }
    public int[] solution(String[][] places) {
        int[] answer = new int[places.length];
        
        // 각 대기실마다 반복
        for (int i = 0; i < places.length; i++){
            String[] place = places[i];
            boolean flag = true;
            // 각 행을 순회하며
            for (int row = 0; row < place.length; row++){
                for (int col = 0; col < place[row].length(); col++){
                    // "P"라면 검사 실시
                    if (place[row].charAt(col) == 'P' && !isPossible(row, col, place)){
                        flag = false;
                        break;
                    }
                }
                if (!flag) break;
            }
            // 모든 행을 다 통과했다면 1
            // flag=false라면 0 삽입 후, 다음 대기실로
            answer[i] = flag ? 1 : 0;
        }
        
        return answer;
    }
}