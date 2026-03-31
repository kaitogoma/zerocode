package curriclum.c;

import java.util.Scanner;

public class Qusetion6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        player player = new player();
        CPU cpu = new CPU();

        while (true) {
            System.out.print("グー(0), チョキ(1), パー(2) を入力: ");
            int playerHand = scanner.nextInt();

            int cpuHand = cpu.getHand();

            System.out.println("あなたの手: " + player.getHandName(playerHand));
            System.out.println("CPUの手: " + cpu.getHandName(cpuHand));

            int result = player.judge(playerHand, cpuHand);

            if (result == 1) {
                System.out.println("あなたの勝ち！");
                break;
            } else if (result == 0) {
                System.out.println("あいこ！もう一度！");
            } else {
                System.out.println("あなたの負け！もう一度！");
            }
        }

        scanner.close();
    }
}