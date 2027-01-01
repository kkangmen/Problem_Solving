import java.util.*;

class Solution {
    int[] answer = null;
    boolean[] isWin = new boolean[11];
    int maxGap = 0;
    
    public boolean isGreater(int[] answer, int[] ryan){
        for (int i = 10; i >= 0; i--){
            // 두 값이 다른 지점에서, 가장 낮은 점수를 더 많이 맞혔다면 true 리턴
            if (answer[i] != ryan[i]) return answer[i] < ryan[i];
        }    
        return false;
    }
    
    public int calculate(int[] info, int[] ryan){
        int apeachSum = 0; int ryanSum = 0;
        // 과녁 점수 배열을 순회하며
        for (int i = 0; i < 11; i++){
            // 둘 다 0점이라면 continue
            if (info[i] == 0 && ryan[i] == 0) continue;
            // info >= ryan의 점수라면 apeach 승리
            if (info[i] >= ryan[i]) apeachSum += 10-i;
            // info < ryan 이라면 ryan 승리
            else ryanSum += 10-i;
        }
        // ryan - info 점수 리턴
        return ryanSum - apeachSum;
    }
    
    public void bTracking(int cnt, int n, int[] info){
        // t/f 배열이 완성되었다면
        if (cnt == 11){
            int remain = n;
            int[] ryan = new int[11];            
            // t/f 배열을 순회(0~10)하고 남은 화살 >= info+1이라면
            for (int i = 0; i < 10; i++){
                if (isWin[i]){
                    if (remain < info[i]+1) return;
                    // t라면 ryan의 점수 배열을 info+1로, 남은 화살 뺴기
                    else {
                        ryan[i] = info[i]+1;
                        remain -= info[i]+1;
                    }
                }
            }
            // ryan의 0점 배열(11)은 남은 화살로 채움
            ryan[10] = remain;
            
            // ryan과 info 배열을 통해 점수 계산
            int gap = calculate(info, ryan);
            // 0보다 작다면 return
            if (gap <= 0) return;
            
            // 점수 차가 최대값 크거나, 혹은 점수 차가 같은데 가장 낮은 점수를 더 많은 경우라면
            if (maxGap < gap || maxGap == gap && isGreater(answer, ryan)){
                // 최대값 갱신 및 answer 배열 갱신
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
        
        // t/f 백트래킹
        bTracking(0, n, info);
        
        // 만약 result 배열이 null이라면 -1 리턴
        return answer == null ? new int[]{-1} : answer;
    }
}