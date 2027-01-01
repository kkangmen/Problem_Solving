import java.util.*;

class Solution {
    public int solution(int sticker[]) {
        int answer = 0;
        
        if (sticker.length == 1){
            return sticker[0];
        }
        // dp
        // 첫번째 스티커를 떼어냈을 때, 떼거나 떼지 않거나
        // dp[0] = 14
        // dp[1] = dp[0] = 14
        // dp[2] = Math.max(dp[0]+sticker[2] , dp[1]) i) 현재 스티커를 떼기, ii) 현재 스티커를 떼지 않기 (19, 14)
        // dp[3] = 
        int[] dp1 = new int[sticker.length];
        dp1[0] = sticker[0];
        dp1[1] = dp1[0];
        for (int i = 2; i < sticker.length-1; i++){
            dp1[i] = Math.max(dp1[i-2] + sticker[i], dp1[i-1]);
        }
        dp1[sticker.length-1] = dp1[sticker.length-2];

        // 첫번째 스티커를 떼어내지 않았을 때
        // [0, 6, 6, 17, 17, 26, 26, 36]
        int[] dp2 = new int[sticker.length];
        dp2[0] = 0;
        dp2[1] = sticker[1];
        for (int i = 2; i < sticker.length; i++){
            dp2[i] = Math.max(dp2[i-2] + sticker[i], dp2[i-1]);
        }
        
        answer = Math.max(dp1[sticker.length-1], dp2[sticker.length-1]);
        return answer;
    }
}