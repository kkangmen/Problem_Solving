import java.util.*;

class Solution {
    static String[][] map;
    static boolean[][] isVisited;
    static int n; 
    static int m;
    static int[] dx = {0, 1, 0, -1};
    static int[] dy = {1, 0, -1, 0};
    
    public void bfs(String str){
        // isVisited 초기화
        isVisited = new boolean[n][m];
        // (0,0) 큐에 삽입, true
        Queue<int[]> q = new LinkedList<>();
        q.offer(new int[]{0,0});
        isVisited[0][0] = true;
        // 큐가 빌때까지
        while (!q.isEmpty()){
            // 큐에서 하나 추출
            int[] curNode = q.poll();
            // 상하좌우 탐색
            for (int i = 0; i < 4; i++){
                int nx = curNode[0] + dx[i];
                int ny = curNode[1] + dy[i];
                if (0 <= nx && nx < n && 0 <= ny && ny < m && !isVisited[nx][ny]){
                    // false이고 '-'라면 true후 큐에 삽입
                    if (map[nx][ny].equals("-")){
                        q.offer(new int[]{nx, ny});
                        isVisited[nx][ny] = true;
                    }
                    // 찾는 문자라면 true와 '-'로 변경
                    if (map[nx][ny].equals(str)){
                        map[nx][ny] = "-";
                        isVisited[nx][ny] = true;
                    }
                }
            }
        }
    }
    
    public int solution(String[] storage, String[] requests) {
        int answer = 0;
        
        // 가로, 세로 패딩 추가
        // map 선언 및 저장
        n = storage.length+2;
        m = storage[0].length()+2;
        map = new String[n][m];
        for (int i = 0; i < n; i++){
            for (int j = 0; j < m; j++){
                if (i == 0 || j == 0 || i == n-1 || j == m-1){
                    map[i][j] = "-";
                }
                else {
                    map[i][j] = String.valueOf(storage[i-1].charAt(j-1));
                }
            }
        }
        
        // 각 요청마다
        for (String request : requests){
            // 한 자리 수라면 -> BFS
            if (request.length() == 1){
                bfs(request);
            }
            // 두 자리라면
            else {
                // 이중 for문으로 해당 문자 '-'로 바꿈
                for (int i = 0; i < n; i++){
                    for (int j = 0; j < m; j++){
                        if (map[i][j].equals(String.valueOf(request.charAt(0)))){
                            map[i][j] = "-";
                        }
                    }
                }
            }
        }
        
        // 전체 map을 순회하며 '-'의 갯수 총합이 정답
        for (int i = 1; i < n-1; i++){
            for (int j = 1; j < m-1; j++){
                if (!map[i][j].equals("-")){
                    answer+=1;
                }
            }
        }
        return answer;
    }
}