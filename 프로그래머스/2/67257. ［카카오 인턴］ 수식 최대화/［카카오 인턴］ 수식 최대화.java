import java.util.*;

class Solution {
    List<String> tokens = new ArrayList<>();
    String[] operator = new String[]{"+", "-", "*"};
    String[] current = new String[3];
    boolean[] isUsed = new boolean[3];
    StringBuilder sb = new StringBuilder();
    long answer = 0;
    
    public String operate(long prev, long cur, String op){
        switch(op){
            case "+": return String.valueOf(prev+cur);
            case "*": return String.valueOf(prev*cur);
            default: return String.valueOf(prev-cur);
        }   
    }
    
    public List<String> calculate(String op, List<String> copy){
        // 스택 선언
        Stack<String> stack = new Stack<>();
        
        // 토큰 리스트를 순회하며
        for (int i = 0; i < copy.size(); i++){
            String token = copy.get(i);
            // 맞는 op라면 스택 팝 + 연산 + 현재 토큰 계산 후 다시 스택에 넣음
            if (token.equals(op)){
                long prev = Long.parseLong(stack.pop());
                long cur = Long.parseLong(copy.get(++i));
                stack.push(operate(prev, cur, token));
            }
            // 다른 op거나 숫자라면 스택에 그대로 넣음
            else stack.push(token);
        }
        // 토큰 리스트 리턴 (스택을)
        return new ArrayList<>(stack);
    }
    
    public void bTracking(int cnt){
        // 만든 조합이 된다면
        if (cnt == 3){
            // 각 조합을 순회하며
            List<String> copy = new ArrayList<>(tokens);
            for (int i = 0; i < 3; i++){
                // 계산 (토큰 리스트 갱신)
                copy = calculate(current[i], copy);
            }
            // 최종 result(abs)가 answer보다 크다면 갱신
            answer = Math.max(answer, Math.abs(Long.parseLong(copy.get(0))));
        }
        // 백트래킹
        for (int i = 0; i < 3; i++){
            if (!isUsed[i]){
                isUsed[i] = true;
                current[cnt] = operator[i];
                bTracking(cnt+1);
                isUsed[i] = false;
            }
        }
    }
    
    public long solution(String expression) {        
        // expression을 토큰화
        for (char ch : expression.toCharArray()){
            // 숫자라면 sb에 추가
            if (Character.isDigit(ch)){
                sb.append(ch);
            }
            // 문자라면 이전 sb.toString()후 op를 리스트에 추가
            else {
                tokens.add(sb.toString());
                sb.setLength(0);
                tokens.add(String.valueOf(ch));
            }
        }
        // 마지막 숫자도 토큰 리스트에 추가
        tokens.add(sb.toString());
        sb.setLength(0);
        
        // 백트래킹으로 +, -, *의 모든 조합을 만듦
        bTracking(0);
        
        return answer;
    }
}