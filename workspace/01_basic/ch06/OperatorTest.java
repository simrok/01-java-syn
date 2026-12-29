package ch06;

public class OperatorTest {
    public static void main(String[] args) {
        int num1 = 5;
        int num2 = 28;
        int num3, num4;
        double num5;

        num3 = num2 * num1; // 28 * 5 = 140
        num4 = num2 % num1; // 28 % 5 = 3
        num5 = (double) num2 / num1; // 28.0 / 5 = 5.6

        System.out.println(num2 + " * " + num1 + " = " + num3); // 문자열 결합됨. 즉 전체가 문자열이 됨
        System.out.println(num2 + " % " + num1 + " = " + num4);
        System.out.println(num2 + " / " + num1 + " = " + num5);

        // 전위 증가 vs 후위 증가
        System.out.println(" ++ " + num1 + " = " + ++num1); // num1 = 5 => ++num1 = 6 => 출력 6
        System.out.println(" ++ " + num1 + " = " + num1++); // num1 = 6 => 출력 6 => num1++ = 7
    }
}
