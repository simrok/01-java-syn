package ch08;

public class ForStarTest {
    public static void main(String[] args) {
        System.out.println("Star1 메서드 호출");
        Star1();

        System.out.println("Star2 메서드 호출");
        Star2();

        System.out.println("Star3 메서드 호출");
        Star3();

        System.out.println("Star4 메서드 호출");
        Star4();
    }

    static void Star1() {
        // 출력:
        // *****
        // *****
        // *****
        // *****
        // *****
        for(int i=0;i<5;i++) {
            for(int k=0;k<5;k++) {
                System.out.print("*");
            }
            System.out.println();
        }
        System.out.println("=================");
    }

    static void Star2() {
        // 출력:
        // *
        // **
        // ***
        // ****
        // *****
        // ver1.이중 for문
        for(int i=1;i<=5;i++){
            for(int k=1;k<=i;k++){
                System.out.print("*");
            }
            System.out.println();
        }
        System.out.println("=================");
/*
        // ver2.for문 1개
        for(int i = 1; i <= 5; i++) {
            System.out.println("*".repeat(i));
        }
        System.out.println();
*/
    }

    static void Star3() {
        // 출력:
        // *****
        // ****
        // ***
        // **
        // *
        for(int i=5;i>=1;i--){
            for(int k=1;k<=i;k++){
                System.out.print("*");
            }
            System.out.println();
        }
        System.out.println("=================");
    }

    static void Star4() {
        // 출력:
        //     *
        //    **
        //   ***
        //  ****
        // *****
        for(int i=1;i<=5;i++){
            for(int k=1;k<=5-i;k++){
                System.out.print(" ");
            }
            for(int k=1;k<=i;k++){
                System.out.print("*");
            }
            System.out.println();
        }
        System.out.println("=================");
    }
}