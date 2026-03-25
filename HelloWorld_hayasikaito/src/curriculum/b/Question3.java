package curriculum.b;

import java.util.Scanner;
import java.util.Random;

public class Question3 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        // Q1: 1から10まで表示
        System.out.println("Q1:");
        for (int i = 1; i <= 10; i++) {
            System.out.println(i);
        }

        // Q2: 2から20まで偶数表示
        System.out.println("Q2:");
        for (int i = 2; i <= 20; i += 2) {
            System.out.println(i);
        }

        // Q3: 10から1までカウントダウン
        System.out.println("Q3:");
        for (int i = 10; i >= 1; i--) {
            System.out.println(i);
        }

        // Q4: 1から100までの合計
        System.out.println("Q4:");
        int sum = 0;
        for (int i = 1; i <= 100; i++) {
            sum += i;
        }
        System.out.println("合計: " + sum);

        // Q5: 三角形表示
        System.out.println("Q5:");
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

        // Q6: while文で1から10まで
        System.out.println("Q6:");
        int w = 1;
        while (w <= 10) {
            System.out.println(w);
            w++;
        }

        // Q7: while文で2から20まで偶数
        System.out.println("Q7:");
        int w2 = 2;
        while (w2 <= 20) {
            System.out.println(w2);
            w2 += 2;
        }

        // Q8: while文で10から1までカウントダウン
        System.out.println("Q8:");
        int w3 = 10;
        while (w3 >= 1) {
            System.out.println(w3);
            w3--;
        }

        // Q9: while文で1から100までの合計
        System.out.println("Q9:");
        int w4 = 1;
        int sum2 = 0;
        while (w4 <= 100) {
            sum2 += w4;
            w4++;
        }
        System.out.println("合計: " + sum2);

        // Q10: 0入力まで繰り返し
        System.out.println("Q10: 0を入力すると終了");
        int input;
        do {
            System.out.print("数値を入力: ");
            input = sc.nextInt();
        } while (input != 0);
        System.out.println("終了しました");

        // Q11: 九九表（01＊01＝01形式）
        System.out.println("Q11: 九九表（01＊01＝01形式）");
        for (int i = 1; i <= 9; i++) {
            for (int j = 1; j <= 9; j++) {
                System.out.print(String.format("%02d＊%02d＝%02d ", i, j, i*j));
            }
            System.out.println();
        }

        // Q12: 商品の残り台数
        System.out.println("Q12: 商品の残り台数を表示します");
        sc.nextLine(); // 改行バッファ消去
        System.out.print("商品名を、で区切って入力してください: ");
        String line = sc.nextLine();
        String[] items = line.split("、");

        for (String item : items) {
            int remaining = rand.nextInt(12); // 0～11
            switch (item) {
                case "テレビ":
                case "ディスプレイ":
                    System.out.println(item + "の残り台数は" + remaining + "台です");
                    break;
                case "パソコン":
                case "冷蔵庫":
                case "扇風機":
                case "洗濯機":
                case "加湿器":
                    System.out.println(item + "の残り台数は" + remaining + "台です");
                    break;
                default:
                    System.out.println("『" + item + "』は指定の商品ではありません");
            }
        }

        sc.close();
    }
}