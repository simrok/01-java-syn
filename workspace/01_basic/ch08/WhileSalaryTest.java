package ch08;

// 첫 달에 1원을 받고 매달 두 배씩 받을 때
// 몇 달이 지나야 급여가ㅏ 1억을 넘기는가?
public class WhileSalaryTest {
    public static void main(String[] args) {
        int salary = 1;
        int goal = 100_000_000;
        int month = 1;

        while (salary <= goal) {
            salary *= 2;
            month++;
        }
        System.out.println(month + " 달 후의 급여: " + salary);
    }
}
