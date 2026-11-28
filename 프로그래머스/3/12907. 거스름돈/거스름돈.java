import java.util.*;

class Solution {
    public int solution(int n, int[] money) {
        int answer = 0;
        
        // money.length+1 * n 크기 dp 배열 선언
        int[][] dp = new int[money.length+1][n+1];
        // 0열은 1로 채움
        for (int row = 0; row < money.length+1; row++){
            dp[row][0] = 1;
        }
        // 행 1부터 열도 1부터
        for (int row = 1; row < money.length+1; row++){
            for (int col = 1; col < n+1; col++){
                // j-arr[i] < 0 이라면 -> dp[i-1][j]
                if (col-money[row-1] < 0){
                    dp[row][col] = dp[row-1][col];
                }
                // 아니라면 dp[i-1][j] + dp[i][j-arr[i-1]]
                else {
                    dp[row][col] = dp[row-1][col] + dp[row][col-money[row-1]];
                }
            }
        }
        
        // for (int i = 0; i < money.length+1; i++){
        //     for (int j = 0; j < n+1; j++){
        //         System.out.print(dp[i][j] + " ");
        //     }
        //     System.out.println();
        // }
        return dp[money.length][n];
    }
}

 
// dp[i][j] = money의 i번째 인덱스까지의 동전을 사용해서 j원을 만들 수 있는 경우의 수
// dp[i][j] = dp[i-1][j] + dp[i][j-arr[i-1]]
// money[2, 3, 5]
//     0  1  2  3  4  5
// 0   1  0  0  0  0  0
// 1   1  0  1  0  1  0
// 2   1  0  1  1  1  1
// 3   1  1  2  2  3  4
    
//     dp[1][2] = dp[0][2] + dp[1][2-money[1]] = dp[0][2] + dp[1][0]
//     dp[2][5] = dp[1][5] + dp[2][0]
//     1,2원을 사용해서 5원 만들기 + 1,2,5원 사용해서 0원 만들기