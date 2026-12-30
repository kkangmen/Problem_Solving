import java.util.*;

class Solution {
    class Info {
        String subject;
        int remain;
        Info (String subject, int remain){
            this.subject = subject;
            this.remain = remain;
        }
    }
    public int toTime(String time){
        String[] arr = time.split(":");
        int hour = Integer.parseInt(arr[0]);
        int min = Integer.parseInt(arr[1]);
        return hour*60 + min;
    }
    public List<String> solution(String[][] plans) {
        List<String> answer = new ArrayList<>();
        
        Stack<Info> stack = new Stack<>();
            
        // plans 시작시각 오름차순 정렬
        Arrays.sort(plans, (o1, o2) -> o1[1].compareTo(o2[1]));
        // plans-1을 반복하며
        for (int i = 0; i < plans.length-1; i++){
            // 현재 시작시각과 다음 시작시각의 여유시간을 계산
            String subject = plans[i][0];
            int left = toTime(plans[i+1][1]) - toTime(plans[i][1]);
            int cost = Integer.parseInt(plans[i][2]);
            // 만약 여유시간 < 소요시간이면,
            if (left < cost){
                // 소요시각 - (다음 시작시각-현재 시작시각)을 스택에 삽입
                stack.push(new Info(subject, cost-left));
            }
            // 만약 여유시간 >= 소요시간이면,
            else {
                // 정답에 과목 삽입
                answer.add(subject);
                // 여유시간 -= 소요시간
                left -= cost;
                // 여유시간 > 0일 때까지
                while (left > 0 && !stack.isEmpty()){
                    // 스택 팝. 
                    Info info = stack.pop();
                    // 여유시간 >= 남은시간이라면
                    if (left >= info.remain){
                        // 여유시간 -= 남은시간, 스택 팝하여 정답에 출력
                        left -= info.remain;
                        answer.add(info.subject);
                    }
                    // 여유시간 < 남은시간이라면
                    else {
                        // 여유시간 = 0, 스택에 다시 (남은시간 - 여유시간) 삽입
                        info.remain -= left;
                        left = 0;
                        stack.push(info);
                    }
                }
            }
        }
        // plans의 마지막 과목을 넣은 후, 스택이 빌 때까지 팝
        answer.add(plans[plans.length-1][0]);
        while (!stack.isEmpty()){
            answer.add(stack.pop().subject);
        }
        return answer;
    }
}