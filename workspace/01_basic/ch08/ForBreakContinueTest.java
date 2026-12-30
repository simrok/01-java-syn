package ch08;

public class ForBreakContinueTest {
    public static void main(String[] args) {
        // continue를 이용한 홀수 합계
        int sum = 0;
        for(int i=1;i<=100;i++) {
            // 짝수일 때 sum을 누적하지 않는다.
            if (i % 2 == 0) continue;   // continue를 잘 쓰지는 않음
                                        // 굳이 이렇게 코드를 쓸 필요도 없음
            sum += i;
        }
        System.out.println(sum);

        // 1~100 합계
        sum = 0;
        int num = 1;
        while(true) {
            sum += num;
            num++;
            if(num > 100) {
                break;  // while문 중단
                        // 하지만 조건을 굳이 여기 적을 필요는 없음
            }
        }
    }
}
