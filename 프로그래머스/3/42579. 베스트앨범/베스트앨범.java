import java.util.*;

class Solution {
    class Info {
        String genre;
        int play;
        Info(String genre, int play){
            this.genre = genre;
            this.play = play;
        }
    }
    
    public List<Integer> solution(String[] genres, int[] plays) {
        List<Integer> answer = new ArrayList<>();
        
        // Map<장르, 총 재생수> 장르맵
        Map<String, Integer> genreMap = new HashMap<>();
        for (int i = 0; i < genres.length; i++){
            genreMap.put(genres[i], genreMap.getOrDefault(genres[i], 0) + plays[i]);
        }
        
        // Map<장르, LIst<등록번호, 재생 수>> 선언 및 저장
        // list 정렬 (재생 수 내림차순, 등록번호 오름차순)
        Map<String, List<int[]>> playMap = new HashMap<>();
        for (String key : genreMap.keySet()){
            playMap.put(key, new ArrayList<>());
        }
        for (int i = 0; i < genres.length; i++){
            playMap.get(genres[i]).add(new int[]{i, plays[i]});
        }
        for (String key : playMap.keySet()){
            Collections.sort(playMap.get(key), (o1, o2) -> {
                if (o1[1] == o2[1]){
                    return Integer.compare(o1[0], o2[0]);
                }
               return Integer.compare(o2[1], o1[1]); 
            });
        }
        // List<장르> 장르 리스트를 만들어 재생수 내림차순으로 정렬
        List<Info> genreList = new ArrayList<>();
        for (String key : genreMap.keySet()){
            genreList.add(new Info(key, genreMap.get(key)));
        }
        Collections.sort(genreList, (o1, o2) -> {
           return Integer.compare(o2.play, o1.play); 
        });
        // 리스트를 순회하며
        for (Info i : genreList){
            List<int[]> musicList = playMap.get(i.genre);
            // map.size()가 1이하라면 하나(등록번호)를 넣고
            if (musicList.size() <= 1){
                answer.add(musicList.get(0)[0]);
            }
            // 2이상이라면 2개까 넣음
            else {
                answer.add(musicList.get(0)[0]);
                answer.add(musicList.get(1)[0]);
            }
        }
        return answer;
    }
}