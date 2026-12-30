package ch08;

// 입력 받은 숫자로 구구단을 출력
public class ForGugudanTest {
    public static void main(String[] args) {
//        String dan = args[0];     // 커맨드 라인을 통해 받은 입력은 String으로 처리됨
        int dan = Integer.parseInt(args[0]);
        for(int i = 1;i <= 9;i++) {
            System.out.printf("%d x %d = %d\n", dan, i, dan * i);
        }
        // 1. 커맨드 라인에서 입력하는 법
        // java ForGugudanTest 123 abc "Hello World"

        // 2. 커맨드 라인에 쓰지 않고 실행 설정에서 넣기
        // run > Edit Configurations > add > aplication 선택 > 클래스명 적기 > arguments에 입력 적기 > 실행
    }
}
