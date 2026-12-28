package ch05;

import java.util.Scanner;

public class ScannerTest {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("이름 입력: ");
        String name = scanner.nextLine();

        System.out.println("나이 입력: ");
        int age = scanner.nextInt();

        System.out.println("키 입력: ");
        double height = scanner.nextDouble();
        System.out.printf("입력 결과 - 이름: %s, 나이: %d, 키: %.1f%n", name, age, height);
        System.out.println("이름은 " + name + ", 나이는 " + age + ", 키는 " + height);
    }
}
