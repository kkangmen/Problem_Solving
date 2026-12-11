import java.util.*;

class Solution
{
    public int findIfOdd(String s, int idx){
        // 가운데부터 시작해서 양쪽으로 증가
        // 만약 좌우가 서로 다르면 중단, 길이 리턴
        int left = idx;
        int right = idx;
        while (0 <= left && right < s.length()
               && s.charAt(left) == s.charAt(right)){
            left -= 1;
            right += 1;
        }
        return right-left-1;
    }
    
    public int findIfEven(String s, int leftIdx, int rightIdx){
        // 가운데부터 시작해서 양쪽으로 증가 adda
        // 만약 좌우가 다르면 중단, 길이 리턴
        int left = leftIdx;
        int right = rightIdx;
        
        if (s.charAt(left) != s.charAt(right)){
            return 0;
        }
        
        while (0 <= left && right < s.length()
               && s.charAt(left) == s.charAt(right)){
            left -= 1;
            right += 1;
        }
        return right-left-1;
    }
    
    public int solution(String s)
    {
        int answer = 0;

        if (s.length() == 1){
            return 1;
        }
        
        // s를 순회하면서 각 지점마다 펠린드롬을 찾음
        for (int i = 0; i < s.length()-1; i++){
            // 홀수일때,
            int length1 = findIfOdd(s, i);   
            // 짝수일때
            int length2 = findIfEven(s, i, i+1);
            
            // System.out.println("i = " + i + " length1 = " + length1 + " length2 = " + length2);
            answer = Math.max(length2, Math.max(length1, answer));
        }
        return answer;
    }
}