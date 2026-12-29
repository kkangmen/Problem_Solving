import java.util.*;

class Solution {
    class Info {
        String name;
        int time;
        Info (String name, int time){
            this.name = name;
            this.time = time;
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
        
        Stack<Info> s = new Stack<>();
        
        // plans를 시작시간 순으로 정렬
        Arrays.sort(plans, (o1, o2) -> {
           return o1[1].compareTo(o2[1]); 
        });

        // plans를 반복하면서 
        for (int i = 0; i < plans.length-1; i++){
            // 여유시간 = 다음 시작시간 - 현재 시작시간
            int playTime = toTime(plans[i+1][1]) - toTime(plans[i][1]);
            int needs = Integer.parseInt(plans[i][2]);
                // 만약 여유시간 < 소요시간
                if (playTime < needs){
                    // 소요시간 - 여유시간만큼 stack에 push
                    s.push(new Info(plans[i][0], needs - playTime));
                }
                // 만약 여유시간 >= 소요시간
                else {
                    // answer에 정답 추가
                    answer.add(plans[i][0]);
                    playTime -= needs;
                    // 여유시간이 남아있고 stack이 비어있지 않다면
                    while (playTime > 0 && !s.isEmpty()){
                        // stack에서 꺼내서 그만큼 시간을 뺀다. -> 0이 되면 answer에 추가
                        Info info = s.pop();
                        // 여유시간 < 뺀 작업의 남은 소요시간이라면
                        if (playTime < info.time){
                            // 뺀 작업의 남은 소요시간 - 여유시간 만큼 다시 push
                            // 여유시간 = 0;
                            info.time -= playTime;
                            s.push(info);
                            playTime = 0;
                        }
                        // 반대라면
                        else {
                            // 해당 과제를 answer에 추가
                            // playTime -= 해당 작업의 남은 소요시간
                            answer.add(info.name);
                            playTime -= info.time;
                        }
                    }
                }
        }
        // 마지막 과제를 넣고, stack 순으로 answer에 정답 추가
        answer.add(plans[plans.length-1][0]);
        while(!s.isEmpty()){
            answer.add(s.pop().name);
        }
        return answer;
    }
}