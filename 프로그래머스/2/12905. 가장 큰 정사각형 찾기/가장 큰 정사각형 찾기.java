import java.util.*;

class Solution
{
    public int solution(int [][]board)
    {
        int answer = 0;

        // dp 배열 생성
        int n = board.length;
        int m = board[0].length;
        int[][] dp = new int[n][m];
        
        // i = 0부터 n까지
        for (int i = 0; i < n; i++){
            // j = 0부터 n까지
            for (int j = 0; j < m; j++){
                // i == 0 또는 j == 0이면 board숫자 그대로
                if (i == 0 || j == 0){
                    dp[i][j] = board[i][j];
                    answer = Math.max(answer, dp[i][j]);
                    continue;
                }
                
                // board가 0이면 dp도 0
                if (board[i][j] == 0) dp[i][j] = 0;
                // 0이 아니라면 
                else {
                    dp[i][j] = Math.min(dp[i-1][j-1], Math.min(dp[i-1][j], dp[i][j-1])) + 1;
                    answer = Math.max(answer, dp[i][j]);
                }
            }
        }
        return answer*answer;
    }
}

// 0 1 1 1
// 1 1 2 2
// 1 2 2 3
// 0 0 1 0
    

// 1 1 1 1
// 1 2 2 2
// 1 2 3 3
// 1 2 3 4