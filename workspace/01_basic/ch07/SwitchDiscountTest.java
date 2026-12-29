package ch07;

/*
    회원 등급에 따른 할인 혜택을 적용하는 에제
    A, 골드 등급: 50% 할인
    B, 골드 등급: 30% 할인
    C, 골드 등급: 10% 할인
    D, 골드 등급: 0% 할인
 */

public class SwitchDiscountTest {
    public static void main(String[] args) {
        int price = 10_000; // 정상가
        char grade = 'C';   // 회원등급
        double discountRate = 0;   // 할인율
        int lastPrice = price;  // 할인가

        // if문 사용
        if(grade == 'A') {
            discountRate = 50;
        }else if(grade=='B') {
            discountRate = 30;
        }else if(grade=='C') {
            discountRate = 10;
        }

        lastPrice = (int)(price * (1 - discountRate / 100.0));
        System.out.println(lastPrice);
        System.out.printf("회원님은 %c 등급이므로 정상가 %d원에서 %.1f%% 할인된 가격 %d원 입니다.%n", grade, price, discountRate, lastPrice);

        // switch
/*
        switch(grade) {
            case 'A':
                discountRate = 50;
                break;
            case 'B':
                discountRate = 30;
                break;
            case 'C':
                discountRate = 10;
                break;
            default:
                discountRate = 0;
        }
*/
        discountRate = switch (grade) {
            case 'A' -> 50;
            case 'B' -> 30;
            case 'C' -> 10;
            default -> 0;
        };
    }
}
