import java.util.*;

class Solution {
    public String toStrTime(int time){    
        return String.format("%02d:%02d", time/60, time%60);
    }
    public int toTime(String time){
        String[] hourMin = time.split(":");
        int hour = Integer.parseInt(hourMin[0]);
        int min = Integer.parseInt(hourMin[1]);
        
        return hour*60 + min;
    }
    
    public String solution(int n, int t, int m, String[] timetable) {
        String answer = "";
        
        // timetable을 오름차순 정렬
        Arrays.sort(timetable);
        
        int time = 540;
        int count = 1;
        int idx = 0;
        // 아래를 n만큼 반복
        while (count <= n){
            // 해당 시간과 작거나 같은 시간에 온 사람들 태운다.
            int peopleCnt = 0;
            int lastPerson = 0;
            while (idx < timetable.length && toTime(timetable[idx]) <= time 
                   && peopleCnt < m){
                lastPerson = toTime(timetable[idx]);
                idx += 1;
                peopleCnt += 1;
            }
            
            // 마지막 차가 아니었다면
            if (count != n){
                // count와 시간을 증가시킨다.
                count += 1;
                time += t;
            }
            // 만약 마지막 차였다면 중단
            else {
                // 남은 자리가 있다면 버스 출발과 같은 시작
                if (peopleCnt < m){
                    // System.out.println("남은 자리가 있다, 시간 = " + time);
                    answer = toStrTime(time);
                }
                // 남은 자리가 없다면 min(이전 태운 사람보다 1분 빠르게, 버스 출발시각)
                else {
                    answer = toStrTime(Math.min(lastPerson-1, time));
                }
                break;
            }
        }
        return answer;
    }
}