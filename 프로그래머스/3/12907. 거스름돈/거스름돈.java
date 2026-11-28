import java.util.*;

class Solution {
    public int solution(int n, int[] money) {
        int answer = 0;
        
        // n 크기 dp 배열 선언
        int[] dp = new int[n+1];
        // dp[0] = 1
        dp[0] = 1;
        // money를 순회하며
        for (int coin : money){
            // 해당 money부터 n까지
            for (int j = coin; j <= n; j++){
                // dp[j] += dp[j-money]
                dp[j] += dp[j-coin];
            }
        }
        
        return dp[n];
    }
}

// // 1차원 dp
// dp[i] = i원을 만드는 경우의 수

// i      0 1 2 3 4 5
// dp[i]  1 1 2 2 3 3