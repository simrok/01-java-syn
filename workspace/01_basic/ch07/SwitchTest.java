package ch07;
import java.util.Scanner;

public class SwitchTest {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int month = scanner.nextInt();

        // v01
        switch(month) {
            case 4:
            case 6:
            case 9:
            case 11:
                System.out.println(month + " 월의 마지막 날은 30일 입니다.");
                break;
            case 2:
                System.out.println(month + " 월의 마지막 날은 28일 입니다.");
                break;
            default:
                System.out.println(month + " 월의 마지막 날은 31일 입니다.");
        }
    }
}
