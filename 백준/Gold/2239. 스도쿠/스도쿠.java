import java.io.*;
import java.util.*;

public class Main {

    static int[][] map;
    static List<Node> nodeList = new ArrayList<>();
    static boolean flag = false;

    static class Node {
        int x;
        int y;
        public Node (int x, int y){
            this.x = x;
            this.y = y;
        }
    }

    public static boolean isPossible(int x, int y, int num){
        // 가로 행이 되는지 확인
        for (int j = 0; j < 9; j++){
            if (map[x][j] == num){
                return false;
            }
        }
        // 세로 행이 되는지 확인
        for (int i = 0; i < 9; i++){
            if (map[i][y] == num){
                return false;
            }
        }
        // 3*3 공간이 되는지 확인
        for (int i = x/3*3; i < x/3*3+3; i++){
            for (int j = y/3*3; j < y/3*3+3; j++){
                if (map[i][j] == num){
                    return false;
                }
            }
        }
        return true;
    }

    public static void bTracking(int cnt){
//        System.out.print("cnt: " + cnt);
        // 만약 List<Node> 사이즈와 같아진다면
        if (cnt == nodeList.size()) {
            // 정답 출력 후 중단
            flag = true;
            return;
        }

        for (int i = 1; i < 10; i++){
            int x = nodeList.get(cnt).x;
            int y = nodeList.get(cnt).y;
            // 해당 숫자가 가능하면 값 저장 후 bTracking()
            if (isPossible(x, y, i)){
                map[x][y] = i;
//                System.out.println(" map:" + x + " " + y + " = " + i);
                bTracking(cnt+1);
            }
            if (flag){
                return;
            }
            map[x][y] = 0;
        }
    }

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        // 9*9 배열 생성 및 값 저장
        map = new int[9][9];
        for (int i = 0; i < 9; i++){
            String line = br.readLine();
            for (int j = 0; j < 9; j++){
                map[i][j] = line.charAt(j) - '0';
            }
        }
        // 0이라면 List<Node>에 해당 좌표 정보 집어넣기
        for (int i = 0; i < 9; i++){
            for (int j = 0; j < 9; j++){
                if (map[i][j] == 0){
                    nodeList.add(new Node(i, j));
                }
            }
        }

        // 백트래킹 0부터
        bTracking(0);

        // print
        for (int i = 0; i < 9; i++){
            for (int j = 0; j < 9; j++){
                System.out.print(map[i][j]);
            }
            System.out.println();
        }
    }
}