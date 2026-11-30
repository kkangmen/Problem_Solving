import java.util.*;

class Solution {
    
    static List<String> token = new ArrayList<>();
    static String[] operator = new String[]{"+", "-", "*"};
    static boolean[] isUsed = new boolean[3];
    static String[] priority = new String[3];
    static long answer = 0;
    
    public long execute(long num1, long num2, String op){
        switch(op){
            case "+": return num1+num2;
            case "*": return num1*num2;
            default: return num1-num2;
        }
    }
        
    public List<String> calculate(List<String> copy, String op){
        // 스택을 활용하여 계산
        Stack<String> s = new Stack<>();
        
        for (int i = 0; i < copy.size(); i++){
            String token = copy.get(i);
            
            // 연산자라면, stack에서 하나 추출하고 다음 것도 연산
            if (token.equals(op)){
                long num1 = Long.parseLong(s.pop());
                long num2 = Long.parseLong(copy.get(++i));
                s.push(String.valueOf(execute(num1, num2, token)));
            } else {
                s.push(token);
            }
        }
        
        return new ArrayList<>(s);
    }
    
    public void bTracking(int cnt){
        // 3이 채워졌으면, 해당 연산자 우선순위에 따라 계산    
        // 값이 최대치라면, 정답 갱신
        if (cnt == 3){
            List<String> copy = new ArrayList<>(token);
            for (int i = 0; i < 3; i++){
                copy = calculate(copy, priority[i]);
            }
            
            answer = Math.max(answer, Math.abs(Long.parseLong(copy.get(0))));
        }
        
        for (int i = 0; i < 3; i++){
            if (!isUsed[i]){
                isUsed[i] = true;
                priority[cnt] = operator[i];
                bTracking(cnt+1);
                isUsed[i] = false;
            }
        }
    }
    
    public long solution(String expression) {
        
        // expression을 순회하면서 
        StringBuilder sb = new StringBuilder();
        for (char ch : expression.toCharArray()){
            if ('0' <= ch && ch <= '9'){
                sb.append(ch);
            } else {
                token.add(sb.toString());
                sb.setLength(0);
                token.add(String.valueOf(ch));
            }
        }
        token.add(sb.toString());
        sb.setLength(0);
        // 연산자 우선순위 백트래킹
        bTracking(0);
        
        return answer;
    }
}