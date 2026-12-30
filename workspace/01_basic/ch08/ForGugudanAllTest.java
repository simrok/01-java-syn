package ch08;

// 2 ~ 9단까지 출력
public class ForGugudanAllTest {
    public static void main(String[] args) {
        for(int i=1;i<=9;i++) {
            for(int k=2;k<=9;k++) {
                System.out.printf("%d x %d = %d\t", k, i, i * k);
            }
            System.out.println();
        }
    }
}
