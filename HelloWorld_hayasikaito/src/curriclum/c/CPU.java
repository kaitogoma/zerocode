package curriclum.c;

import java.util.Random;

public class CPU {

    public int getHand() {
        Random rand = new Random();
        return rand.nextInt(3);
    }

    public String getHandName(int hand) {
        if (hand == 0) return "グー";
        if (hand == 1) return "チョキ";
        if (hand == 2) return "パー";
        return "不正な値";
    }
}
