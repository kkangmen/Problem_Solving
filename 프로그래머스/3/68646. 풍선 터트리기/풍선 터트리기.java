import java.util.*;

class Solution {
    public int solution(int[] a) {
        int answer = 0;
        
        // 둘 중 작은 거 터뜨리는 거는 딱 한 번만 가능
        // 왼쪽 최소 배열, 오른쪽 최소 배열 선언 및 저장
        int[] left = new int[a.length];
        int[] right = new int[a.length];
        int leftMin = a[0];
        for (int i = 0; i < a.length; i++){
            if (leftMin > a[i]){
                leftMin = a[i];
            }
            left[i] = leftMin;
        }
        int rightMin = a[a.length-1];
        for (int i = a.length-1; i >= 0; i--){
            if (rightMin > a[i]){
                rightMin = a[i];
            }
            right[i] = rightMin;
        }
        // 1 부터 a.length-2까지
            // 만약 양쪽 수 모두 a[i]보다 작으면 불가
            // 아니라면 정답+1
        for (int i = 1; i < a.length-1; i++){
            if (left[i-1] >= a[i] || right[i+1] >= a[i]) answer += 1;
        }
        // 양쪽 끝은 항상 가능. 정답 +2
        return answer+2;
    }
}

// [ ,  -16, -92] -> -16 가능
// [-16, 27, -92] -> 27 불가능(양 쪽 수가 모두 27보다 작음)
// [-16, 65, -92] -> 65 불가능
// [-16, -92, -71] -> 가능 (양 쪽 수가 모두 -92보다 큼)
// [-92, -71, -68] -> 가능 (하나만 -71보다 큼)

// [-16, -16, -16, -16, -16, -92, -92, -92, -92, -92]
// [-92, -92, -92, -92, -92, -92, -71, -68, -61, -33]