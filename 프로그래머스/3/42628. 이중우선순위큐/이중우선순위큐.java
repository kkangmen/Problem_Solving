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
            // I라면
            if (op.equals("I")){
                // 두 힙에 모두 값을 삽입
                minHeap.offer(num);
                maxHeap.offer(num);
            }
            // 힙이 비어있다면 -> continue
            if (minHeap.isEmpty()) continue;
            // D 1이라면
            if (op.equals("D") && num == 1){
                // 최대힙에서 값 삭제. 그리고 해당 값으로 최소힙에서 remove
                minHeap.remove(maxHeap.poll());
            }
            // D -1이라면
            if (op.equals("D") && num == -1){
                // 최소힙에서 값 삭제. 해당 값으로 최대힙에서 remove
                maxHeap.remove(minHeap.poll());
            }
        }
        // 힙이 비었다면 [0,0]
        if (minHeap.isEmpty()){
            answer[0] = 0;
            answer[1] = 0;
        }
        // 아니라면 [최대힙, 최소힙]
        else {
            answer[0] = maxHeap.poll();
            answer[1] = minHeap.poll();
        }
        return answer;
    }
}