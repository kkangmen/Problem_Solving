import java.util.*;

class Solution {
    static boolean[] isWin = new boolean[10];
    static int[] answer = null;
    static int maxGap = 0;
    
    public boolean isGreater(int[] ryan, int[] answer){
        for (int i = 10; i >= 0; i--){
            if (ryan[i] != answer[i]) return ryan[i] > answer[i];
        }
        return false;
    }
    
    public int calculate(int[] info, int[] ryan){
        // 완성된 배열을 순회하며
        int apeachSum = 0;
        int ryanSum = 0;
        for (int i = 0; i < 11; i++){
            if (info[i] == 0 && ryan[i] == 0){
                continue;
            }
            // info >= 완성된배열이라면
            if (info[i] >= ryan[i]){
                // 어피치 점수 추가
                apeachSum += 10-i;
            }
            // 아니라면
            else {
                // 라이언 점수 추가
                ryanSum += 10-i;
            }
        }
        
        // 어피치 < 라이언이라면 true
        return ryanSum - apeachSum;
    }
    
    public void bTracking(int cnt, int n, int[] info){
        // cnt가 10이라면 중단
        if (cnt == 10){
            // t/f 배열을 순회하며 점수 계산
            int remainArrow = n;
            int[] ryan = new int[11];
            for (int i = 0; i < 10; i++){
                // true이고 남은 화살 >= info+1이라면 info보다 한 발 많게 설정 + 화살 빼기
                if (isWin[i] && remainArrow >= info[i]+1){
                    ryan[i] = info[i] + 1;
                    remainArrow -= ryan[i];
                }
            }
            // 남은 화살은 배열 맨끝에 남은 화살 추가 후 중단
            ryan[10] = remainArrow;
            
            // 총 점수 계산
            int gap = calculate(info, ryan);
            if (gap <= 0) return;
            
            if (maxGap < gap || maxGap == gap && isGreater(ryan, answer)){
                maxGap = gap;
                answer = ryan;
            }
            return;
        }
        
        isWin[cnt] = true;
        bTracking(cnt+1, n, info);
        isWin[cnt] = false;
        bTracking(cnt+1, n, info);
    }
    
    public int[] solution(int n, int[] info) {
        
        // t/f 백트래킹 2^11
        bTracking(0, n, info);
        
        // answer이 null이라면 -1리턴
        return answer == null ? new int[]{-1} : answer;
    }
}