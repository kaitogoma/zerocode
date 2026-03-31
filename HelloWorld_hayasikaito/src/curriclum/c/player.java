package curriclum.c;

public class player {

    public String getHandName(int hand) {
        if (hand == 0) return "グー";
        if (hand == 1) return "チョキ";
        if (hand == 2) return "パー";
        return "不正な値";
    }

    public int judge(int player, int cpu) {
        if (player == cpu) return 0;

        if ((player == 0 && cpu == 1) ||
            (player == 1 && cpu == 2) ||
            (player == 2 && cpu == 0)) {
            return 1;
        }

        return -1;
    }
}
