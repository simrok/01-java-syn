package ch08;

import static java.lang.Thread.sleep;

public class ForCountDownTest {
    public static void main(String[] args) throws InterruptedException {
        for(int i=10;i>0;i--) {
            System.out.println("카운트 다운: " + i);
            sleep(1000);
        }
        System.out.println("2027년이 밝았습니다! 새해 복 많이 받으세용~");
    }
}
