import java.util.*;

class Solution {
    static int[] discountRate = new int[]{10, 20, 30, 40};
    static int[] emotDiscount;
    static int[] answer = new int[2];
    
    public int[] calculate(int[] user, int[] emoticons, int[] candidate){
        int userDiscount = user[0];
        int userPayment = user[1];
        int totalPayment = 0;
        // emoticons과 이모티콘 할인율을 순회하며
        for (int i = 0; i < emoticons.length; i++){
            // user할인율 <= 이모티콘의 할인율라면
            if (userDiscount <= emotDiscount[i]){
                // 구매
                totalPayment += emoticons[i]*((100-emotDiscount[i]) / (double)100);
            }
        }
        // 만약 총 구매비용 >= user 가격
        if (totalPayment >= userPayment){
            // 임티플 가입
            candidate[0] += 1;
        }
        // 아니라면
        else {
            // 전체 판매액 +
            candidate[1] += totalPayment;
        }
        return candidate;
        
    }
    public void bTracking(int cnt, int[][] users, int[] emoticons){
        // cnt가 emoticons의 길이가 되면 중단
        if (cnt == emoticons.length){
            // System.out.print("discount: ");
            // for (int i = 0; i < emoticons.length; i++){
            //     System.out.print(emotDiscount[i] + " ");
            // }
            // System.out.println();
            // 각 user를 순회하며 계산
            int[] candidate = new int[2];
            for (int[] user : users){
                candidate = calculate(user, emoticons, candidate);
            }
            // System.out.println(candidate[0] + " " + candidate[1]);
            // 최댓값 갱신
            if (answer[0] < candidate[0] || (answer[0] == candidate[0] && answer[1] < candidate[1])){
                answer[0] = candidate[0];
                answer[1] = candidate[1];
            }
            return;
        }
        
        for (int i = 0; i < 4; i++){
            emotDiscount[cnt] = discountRate[i];
            bTracking(cnt+1, users, emoticons);
        }
    }   
    
    public int[] solution(int[][] users, int[] emoticons) {
        
        emotDiscount = new int[emoticons.length];
        // 각 이모티콘마다 할인율을 백트래킹으로 계산
        bTracking(0, users, emoticons);
        
        return answer;
    }
}