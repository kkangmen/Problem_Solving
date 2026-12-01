import java.util.*;

class Solution {
    
    static List<String> answer = new ArrayList<>();
    static boolean[] isUsed;
    static boolean flag = false;
    
    public void bTracking(String dest, String[][] tickets){
        // print
        // System.out.println("dest: " + dest);
        
        // 만약 정답이 tickets.length+1과 같아지면 정답 출력 + 중단
        if (answer.size() == tickets.length){
            answer.add(dest);
            flag = true;        
            return;
        }
        // 전체 tickets를 순회하며
        for (int i = 0; i < tickets.length; i++){
            // 목적지와 출발지가 같고 !isUsed라면
            if (!isUsed[i] && dest.equals(tickets[i][0])){
                // 정답추가 isUsed=true
                answer.add(dest);
                isUsed[i] = true;
                // 다음 백트래킹
                bTracking(tickets[i][1], tickets);
                
                // flag = true라면 그냥 리턴
                if (flag) return;
                
                // isUsed=false; + 정답 삭제
                answer.remove(answer.size()-1);
                isUsed[i] = false;
            }
        }
    }
    
    public List<String> solution(String[][] tickets) {
        
        // 1. tickets[1]을 알파벳 순으로 정렬
        Arrays.sort(tickets, (o1, o2) -> {
           return o1[1].compareTo(o2[1]);
        });
        
        isUsed = new boolean[tickets.length];
        
        // 2. ICN부터 백트래킹 시작
        for (int i = 0; i < tickets.length; i++){
            if (tickets[i][0].equals("ICN")){
                answer.add("ICN");
                isUsed[i] = true;
                bTracking(tickets[i][1], tickets);
                if (flag) break;
                isUsed[i] = false;
                answer.remove(answer.size()-1);
            }
        }
        
        return answer;
    }
}