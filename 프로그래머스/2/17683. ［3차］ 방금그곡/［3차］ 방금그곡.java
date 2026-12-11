import java.util.*;

class Solution {
    
    public String change(String music){
        return music.replace("C#", "c")
            .replace("D#", "d")
            .replace("F#", "f")
            .replace("G#", "g")
            .replace("A#", "a");
    }
    
    public int toTime(String time){
        int hour = Integer.parseInt(time.split(":")[0]);
        int min = Integer.parseInt(time.split(":")[1]);
        
        return hour*60 + min;
    }
    
    public String solution(String m, String[] musicinfos) {
        String answer = "(None)";
        int answerLatency = 0;
        // musicinfos를 순회하면서
        for (String musicinfo : musicinfos){
            // 제목, 악보정보, 지속시간을 분리
            String[] info = musicinfo.split(",");
            String title = info[2];
            String music = change(info[3]);
            int latency = toTime(info[1]) - toTime(info[0]);
            
            // 총 음악정보는 지속시간/악보정보길이만큼 repeat
            // 지속시간%악보정보길이만큼 추가
            String totalMusic = music.repeat(latency/music.length())
                + music.substring(0, latency%music.length());
            
            // 총 음악정보안에 치환(m)이 포함되어있다면
            if (totalMusic.contains(change(m))){
                // 지속시간이 더 긴 것이 정답
                if (answerLatency < latency){
                    answerLatency = latency;
                    answer = title;
                }
            }
        }
        return answer;
    }
}