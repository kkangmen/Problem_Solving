import java.util.*;

class Solution {
    class Info {
        String carNum;
        int pay;
        Info (String carNum, int pay){
            this.carNum = carNum;
            this.pay = pay;
        }
    }
    public int toTime(String time){
        String[] arr = time.split(":");
        int hour = Integer.parseInt(arr[0]);
        int min = Integer.parseInt(arr[1]);
        
        return hour*60 + min;
    }
    
    public List<Integer> solution(int[] fees, String[] records) {
        List<Integer> answer = new ArrayList<>();
    
        // 차량 map <번호, 총 시간>
        Map<String, Integer> carMap = new HashMap<>();
        // 입출 시간 <번호, 입차 시간>
        Map<String, Integer> inOutMap = new HashMap<>();
        
        // record를 순회하면서
        for (String record : records){
            String[] arr = record.split(" ");
            int time = toTime(arr[0]);
            String carNum = arr[1];
            String op = arr[2];
            // "in"이면 
            if (op.equals("IN")){
                // 입출 시간 map에 삽입
                inOutMap.put(carNum, time);
            }
            // "out"이면 
            else {
                // 입출 시간 map에서 해당 차량 번호를 통해 총 시간 조회
                int totalTime = time - inOutMap.get(carNum);
                // 입출 시간 map을 비우고,
                inOutMap.remove(carNum);
                // 차량 map에 총 시간 삽입
                carMap.put(carNum, carMap.getOrDefault(carNum, 0) + totalTime);
            }
        }
        // 입출 시간에 남아있는 차량은 23:59 - 입차 시간을 차량 map에 추가
        for (String carNum : inOutMap.keySet()){
            int totalTime = toTime("23:59") - inOutMap.get(carNum);
            carMap.put(carNum, carMap.getOrDefault(carNum, 0) + totalTime);
        }
        
        List<String> carList = new ArrayList<>(carMap.keySet());
        Collections.sort(carList);
        
        // map을 순회하며
        for (String carNum : carList){
            int totalPay = fees[1];
            int totalTime = carMap.get(carNum);
            // 총 시간이 기본시간 초과라면
            if (totalTime > fees[0]){
                // (총 시간 - 기본시간)/단위시간 (올림) * 단위요금
                float temp = (totalTime - fees[0]) / (float)fees[2];
                totalPay += Math.ceil(temp) * fees[3];
            }
        
            // 기본 요금 추가하여 정답 리스트(차량 번호, 요금)에 삽입
            answer.add(totalPay);
        }
        
        // 정답 리스트 정렬 후 정답 출력.

        return answer;
    }
}