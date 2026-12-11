import java.util.*;

class Solution {
    public int[] solution(String[] gems) {
        int[] answer = new int[]{1, gems.length};
        int minLen = gems.length;
        // 투포인터 + 해시맵
        
        // set으로 보석 총 가짓수 세기 + 맵 선언
        Set<String> set = new HashSet<>();
        for (String gem : gems){
            set.add(gem);
        }
        int totalKind = set.size();
        Map<String, Integer> map = new HashMap<>();
        
        // left = 0, right=0시작
        int left = 0;
        // right를 gems의 오른쪽 idx로 이동하면서
        for (int right = 0; right < gems.length; right++){
            // 해당 idx 보석을 map에 추가
            map.put(gems[right], map.getOrDefault(gems[right], 0) + 1);
            
            // 만약 map에 모든 보석이 존재한다면 map에 전체 가짓수가 안될때까지
            while (map.size() == totalKind){
                // 정답 최신화
                if (minLen > (right-left+1)){
                    // System.out.println("left = " + left + " right = " + right);
                    minLen = right-left+1;
                    answer = new int[]{left+1, right+1};
                }
                // left를 오른쪽으로 한칸 이동
                // map에 보석 갯수가 0개라면 remove
                map.put(gems[left], map.get(gems[left]) -1);
                if (map.get(gems[left]) == 0){
                    map.remove(gems[left]);
                }
                left += 1;
            }
        }
        return answer;
    }
}