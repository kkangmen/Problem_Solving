import java.util.*;

class Solution {
    public int solution(int[][] jobs) {
        List<Integer> timeList = new ArrayList<>();
        int answer = 0;
        
        // 우선순위 큐
        Queue<int[]> pq = new PriorityQueue<>((o1, o2) -> {
            if (o1[1] == o2[1]){
                return Integer.compare(o1[0], o2[0]);
            }
            return Integer.compare(o1[1], o2[1]);
        });
        
        // jobs를 작업 요청 시점 오름차순 정렬
        Arrays.sort(jobs, (o1, o2) -> {
           return Integer.compare(o1[0], o2[0]); 
        });
        
        int curTime = jobs[0][0];
        int idx = 0;
        int completedJobCnt = 0;
        // 모든 jobs를 실행할 때까지
        while (completedJobCnt < jobs.length){
            // 현재 시간보다 작거나 같은 요청 시점을 큐에 넣음
            while (idx < jobs.length && jobs[idx][0] <= curTime){
                pq.offer(new int[]{jobs[idx][0], jobs[idx][1]});
                idx++;
            }
            
            // 만약 큐가 없다면 다음 idx로 이동 후 continue
            if (idx < jobs.length && pq.isEmpty()){
                curTime = jobs[idx][0];
                continue;
            }
            
            // 우선순위 큐에서 빼서 현재 시간 += 소요시간
            // 현재시간 - 요청시간의 값을 리스트에 추가
            int[] job = pq.poll();
            curTime += job[1];
            timeList.add(curTime - job[0]);
            completedJobCnt += 1;
        }
        
        for (int i : timeList){
            answer += i;
        }
        return answer/jobs.length;
    }
}