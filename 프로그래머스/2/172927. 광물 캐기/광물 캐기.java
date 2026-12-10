import java.util.*;

class Solution {
    
    static int[][] info = {
        {1, 1, 1},
        {5, 1, 1},
        {25, 5, 1}
    };
    static int answer = Integer.MAX_VALUE;
    
    public int calculate(int pick, String[] minerals, int start, int end){
        int sum = 0;
        
        for (int i = start; i < end; i++){
            switch (minerals[i]) {
                case "diamond":
                    sum += info[pick][0];
                    break;
                case "iron":
                    sum += info[pick][1];
                    break;
                default:
                    sum += info[pick][2];
            }
        }
        // System.out.println("sum = " + sum);
        return sum;
    }
    
    public void bTracking(int[] picks, String[] minerals, int idx, int sum){
        // 만약 idx가 minerals의 끝이거나 더이상 사용할 곡괭이가 없다면
        if (idx == minerals.length || 
            (picks[0] == 0 && picks[1] == 0 && picks[2] == 0)){
            // 피로도 최소화하고 리턴
            answer = Math.min(answer, sum);
            return;
        }
        
        for (int i = 0; i < 3; i++){
            // 해당 곡괭이 사용이 가능하다면
            if (picks[i] > 0){
                // 총 피로도 누적하고
                int end = Math.min(minerals.length, idx+5);
                int cost = calculate(i, minerals, idx, end);
                // -1하고 idx도 +5
                picks[i] -= 1;
                bTracking(picks, minerals, end, sum+cost);
                picks[i] += 1;
            }
        }
    }
    public int solution(int[] picks, String[] minerals) {
        // 백트래킹
        bTracking(picks, minerals, 0, 0);
        return answer;
    }
}