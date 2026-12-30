package ch08;

// 첫 달에 1원을 받고 매 달 두 배 씩 받을 때,
// 3년 째 되는 달에는 얼마를 받는가?
public class ForSalaryTest {
    public static void main(String[] args) {
/*
        int salary = 1;
        int goal = 100_000_000;
        int month = 1;

        while (salary <= goal) {
            salary *= 2;
            month++;
        }
        System.out.println(month + " 달 후의 급여: " + salary);

 */
        long salary = 1L; // 1원, int => long으로 수정
        int count = 36;
        for(int i = 2;i<=count;i++) {
            salary *= 2;
            // System.out.println(salary);  // 마지막 출력: -2147483648
            // int 값의 최대 한도 21억을 넘어감
        }
        System.out.println("3년 째의 급여: " + salary);
    }
}
