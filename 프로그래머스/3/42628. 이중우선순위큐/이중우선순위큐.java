import java.util.*;

class Solution {
    public int[] solution(String[] operations) {
        int[] answer = new int[2];
        
        // 최소힙, 최대힙 선언
        Queue<Integer> minHeap = new PriorityQueue<>();
        Queue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        
        // operations 반복
        for (String operation : operations){
            String op = operation.split(" ")[0];
            int num = Integer.parseInt(operation.split(" ")[1]);
            
            // I라면 양쪽에 모두 삽입
            if (op.equals("I")){
                minHeap.offer(num);
                maxHeap.offer(num);
            } else {
            // 최소힙 || 최대힙 비어있으면 continue
                if (minHeap.isEmpty() || maxHeap.isEmpty()) continue;
            // D 1이라면 최대값 삭제 (최대힙에서 제거)하고 최소힙.remove
                if (num == 1){
                    minHeap.remove(maxHeap.poll());
                }
            // D -1이라면 최소힙 삭제, 최대힙 remove
                else {
                    maxHeap.remove(minHeap.poll());
                }
            }
        }
        // 비어있다면 [0,0]
        if (minHeap.isEmpty()){
            answer[0] = 0;
            answer[1] = 0;
        }
        // 아니라면 최대힙, 최소힙에서 출력
        else {
            answer[0] = maxHeap.poll();
            answer[1] = minHeap.poll();
        }
        return answer;
    }
}