package curriculum.d;

import java.util.Scanner;
import java.util.Random;
import java.io.BufferedWriter;
import java.io.FileWriter;

public class Question7 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.print("プレイヤー名を入力: ");
        String name = scanner.nextLine();

        Player player = new Player(name);
        Daemon daemon = Daemon.loadDaemon("daemon_status.txt");

        // 読み込み失敗チェック
        if (daemon == null) {
            System.out.println("daemon_status.txt を確認してください");
            return;
        }

        Random rand = new Random();
        Character first;
        Character second;

        // 先攻決定
        if (player.sp > daemon.sp) {
            first = player;
            second = daemon;
        } else if (player.sp < daemon.sp) {
            first = daemon;
            second = player;
        } else {
            if (rand.nextBoolean()) {
                first = player;
                second = daemon;
            } else {
                first = daemon;
                second = player;
            }
        }

        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter("battle_log.txt"));

            bw.write("バトル開始\n");

            while (player.isAlive() && daemon.isAlive()) {

                first.attack(second);
                bw.write(first.name + " の攻撃！ " + second.name + " HP:" + second.hp + "\n");

                if (!second.isAlive()) break;

                second.attack(first);
                bw.write(second.name + " の攻撃！ " + first.name + " HP:" + first.hp + "\n");
            }

            if (player.isAlive()) {
                bw.write("プレイヤーの勝ち！\n");
                System.out.println("プレイヤーの勝ち！");
            } else {
                bw.write("デーモンの勝ち！\n");
                System.out.println("デーモンの勝ち！");
            }

            bw.close();

        } catch (Exception e) {
            System.out.println("ログ出力エラー");
        }

        scanner.close();
    }
}