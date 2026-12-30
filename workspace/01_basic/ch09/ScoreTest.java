package ch09;

// 국어, 영어, 수학 점수를 이용해서 총점과 평균을 계산하시오.
public class ScoreTest {
    public static void main(String[] args) {
        // 하루의 성적
        int haruKor = 100;  // 국어
        int haruEng = 90;  // 영어
        int haruMath = 85;  // 수학
        int[] haruScore = new int[]{100, 90, 85};
        // 나무의 성적
        int namuKor = 100;  // 국어
        int namuEng = 90;  // 영어
        int namuMath = 85;  // 수학

        // 각 학생의 총 점과 평균 출력
        int haruSum = haruKor + haruEng + haruMath;
        double haruAvg = haruSum / 3.0; // 평균: 91.66666
//        double haruAvg = Math.round(haruSum / 3.0); // 첫 째자리에서 반올림: 92
        haruAvg = Math.round(haruAvg * 10) / 10.0; // 둘 째자리에서 반올림: 917.66666 => 917.6 => 91.7
        System.out.println("하루의 총 점: " + haruSum);

        int namuSum = namuKor + namuEng + namuMath;
        double namuAvg = Math.round(namuSum / 3.0); // 평균
        System.out.println("나무의 총 점: " + namuSum);
        System.out.println("나무의 평균: " + namuAvg);

        // 반 총점과 평균 출력
        int totalSum = haruSum + namuSum;
        double totalAvg = totalSum / (2.0 * 3); // 2명 * 3 과목: 총 6과목의 평균
        System.out.println("전체 총점: " + totalSum);
        System.out.println("전체 평균: " + totalAvg);
    }
}
