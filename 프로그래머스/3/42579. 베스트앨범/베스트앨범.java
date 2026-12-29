import java.util.*;

class Solution {
    public List<Integer> solution(String[] genres, int[] plays) {
        List<Integer> answer = new ArrayList<>();
        
        // 장르맵 <장르, 총 재생 수> 선언
        Map<String, Integer> genreMap = new HashMap<>();
        // 노래맵 <장르, List<int[]> 선언
        Map<String, List<int[]>> songMap = new HashMap<>();
        
        for (int i = 0; i < plays.length; i++){
            String genre = genres[i];
            int play = plays[i];
            
            genreMap.put(genre, genreMap.getOrDefault(genre, 0) + play);
            
            if (!songMap.containsKey(genre)){
                songMap.put(genre, new ArrayList<>());
            }
            songMap.get(genre).add(new int[]{i, play});
        }
        // 노래맵 list 정렬
        for (String genre : songMap.keySet()){
            Collections.sort(songMap.get(genre), (o1, o2) -> {
                return Integer.compare(o2[1], o1[1]);
            });
        }

        // List<String> 장르를 만들어 (map.keySet()), 재생 수 내림차순 정렬
        List<String> genreList = new ArrayList<>(genreMap.keySet());
        Collections.sort(genreList, (o1, o2) -> {
            return Integer.compare(genreMap.get(o2), genreMap.get(o1));
        });
        
        // 리스트를 순회하며
        for (String genre : genreList){
            List<int[]> songList = songMap.get(genre);
            // 노래맵.get(장르)의 사이즈가 1이라면
            if (songList.size() == 1){
                // 한 곡 출력
                answer.add(songList.get(0)[0]);
            }
            // 아니라면 두 곡 출력
            else {
                answer.add(songList.get(0)[0]);
                answer.add(songList.get(1)[0]);
            }
        }
        return answer;
    }
}