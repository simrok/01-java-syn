package ch08;
import java.util.Scanner;

// 카페 메뉴 주문
public class DoWhileTest {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int menu;

        // ✅ while문으로 작성 시, menu 값이 초기화 돼있지 않아서 에러 발생.
        // 따라서 do-while을 사용해서 실행 -> 조건 체크해서 해결!
        do {
            System.out.println("===메뉴===");
            System.out.println("1. 아이스 아메리카노");
            System.out.println("2. 카페라떼");
            System.out.println("0. 종료");
            System.out.print("메뉴 선택: ");
            menu = scanner.nextInt();   // 사용자로부터 번호를 받음

            switch(menu) {
                case 1 -> System.out.println("아이스 아메리카노");
                case 2 -> System.out.println("카페 라떼");
                case 0 -> System.out.println("종료");
                default -> System.out.println("잘못된 메뉴입니다. 다시 선택해 주세요.");
            }
            System.out.println();
        } while(menu != 0);

        String[] names = {"Kim", "Min", "Ju"};
        for(int i = 0;i<names.length;i++) {
            System.out.println("names["+i+"]" + names[i]);
        }
    }
}