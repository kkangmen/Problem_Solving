import java.util.*;

class Solution {
    
    static List<int[]> answer = new ArrayList<>();
    
    public void hanoi(int N, int from, int to, int via){
        if (N == 1){
            answer.add(new int[]{from, to});        
            return;
        }    
        
        hanoi(N-1, from, via, to);
        answer.add(new int[]{from, to});
        hanoi(N-1, via, to, from);
    }
    
    public List<int[]> solution(int n) {
        hanoi(n, 1, 3, 2);
        return answer;
    }
}