package ch05;   // 폴더 정보. 폴더 아래에 있다는 뜻. 패키지명은 숫자로 시작하면 안됨

import static java.lang.Math.pow;

public class PrimitiveTypeTest {
    public static void main(String[] args) {    // main 메서드: 자바 프로그램의 시작점
        int age;  // int: 4 byte
        age = 25;
        System.out.printf("age1: %d%n", age);

        age = 30;
        System.out.printf("age2: %d%n", age);

        int score = 100;
        System.out.printf("score: %d%n", age);  // sout + tab => 자동 완성

        byte b = -127;
        System.out.printf("age: %d%n", b);

        short s = 10000;
        System.out.printf("s: %d%n", s);

        int num = 1000000000;   // 21억까지 표현 가능 (현재 10억 입력)
        System.out.printf("num: %d%n", num);

        long bigNum = 100000000000L;
        System.out.printf("bigNum: %d%n", bigNum);

        double pi = 3.14515926535;
        System.out.printf("pi: %f%n", pi);
        // 반지름이 5인 원의 넓이를 계산해서 출력
        System.out.printf("원의 넓이: %f%n", pi * pow(5,2));

        float shortPi = 3.14F;
        System.out.printf("shortPi: %f%n", shortPi);

        boolean isGood = true;
        System.out.printf("isGood: %b%n", isGood);

        char grade = 'A';
        System.out.println("결과는 " + grade + " 입니다");  // ctrl + /: 문장 전체 주석

        String lion = "멋쟁이사자처럼";
        System.out.printf("%s%n", lion);

        final float PI = 3.14F;
        System.out.printf("PI의 값은: %f", PI);
    }
}
