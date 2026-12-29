package ch07;

public class IfLastDayTest {
    public static void main(String[] args) {
        int month = 2;
/*
        // ver 01
        if (month ==2) {
            System.out.println(month + "월의 마지막 날은 28일 입니다.");
        }
        else if (month < 8)  {   // 1 ~ 7월
            if (month % 2 == 0) {
                System.out.println(month + "월의 마지막 날은 30일 입니다.");
            } else {
                System.out.println(month + "월의 마지막 날은 31일 입니다.");
            }
        } else {    // 8월 ~ 12월
            if (month % 2 == 0) {
                System.out.println(month + "월의 마지막 날은 31일 입니다.");
            } else {
                System.out.println(month + "월의 마지막 날은 30일 입니다.");
            }
        }

        // ver2
        if (month == 1 || month == 3 || month == 5 ||month == 7 ||month == 8 || month == 10 || month == 12) {
            System.out.println(month + "월의 마지막 날은 31일 입니다.");
        } else if (month == 4 || month == 6 || month == 9 || month == 11) {
            System.out.println(month + "월의 마지막 날은 30일 입니다.");
        } else {
            System.out.println(month + "월의 마지막 날은 28일 입니다.");
        }
*/
        // ver3
        if (month == 2) {
            System.out.println(month + "월의 마지막 날은 28일 입니다.");
        } else if (month == 4 || month == 6 || month == 9 || month == 11) {
            System.out.println(month + "월의 마지막 날은 30일 입니다.");
        } else {
            System.out.println(month + "월의 마지막 날은 31일 입니다.");
        }
    }
}
