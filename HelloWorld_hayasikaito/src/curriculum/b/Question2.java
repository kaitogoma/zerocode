package curriculum.b;

import java.util.Scanner;

public class Question2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Q1: score 判定
        int score = 75;
        if (score >= 60) {
            System.out.println("Q1: 合格です！");
        }

        // Q2: age 判定（25で例）
        int age = 25;
        if (age >= 20 && age <= 30) {
            System.out.println("Q2: 適正年齢です");
        } else {
            System.out.println("Q2: 対象外です");
        }

        // Q3: age 判定（18で例）
        int age2 = 18;
        if (age2 >= 20) {
            System.out.println("Q3: 成人です");
        } else if (age2 >= 13) {
            System.out.println("Q3: ティーンエイジャーです");
        } else {
            System.out.println("Q3: 子供です");
        }

        // Q4: 最大値判定
        int x = 30, y = 15, z = 50;
        int max;
        if (x >= y && x >= z) {
            max = x;
        } else if (y >= x && y >= z) {
            max = y;
        } else {
            max = z;
        }
        System.out.println("Q4: 最大値は " + max);

        // Q5: num の正負判定
        System.out.print("Q5: 数値を入力してください: ");
        int num = sc.nextInt();
        if (num > 0) {
            System.out.println("Q5: 正の数です");
        } else if (num == 0) {
            System.out.println("Q5: 0 です");
        } else {
            System.out.println("Q5: 負の数です");
        }

        // Q6: value の偶奇判定
        System.out.print("Q6: 数値を入力してください: ");
        int value = sc.nextInt();
        if (value % 2 == 0) {
            System.out.println("Q6: 偶数です");
        } else {
            System.out.println("Q6: 奇数です");
        }

        // Q7: score 評価
        System.out.print("Q7: 0～100の数値を入力してください: ");
        int score2 = sc.nextInt();
        if (score2 >= 90) {
            System.out.println("Q7: 優");
        } else if (score2 >= 70) {
            System.out.println("Q7: 良");
        } else if (score2 >= 50) {
            System.out.println("Q7: 可");
        } else {
            System.out.println("Q7: 不可");
        }

        // Q8: 文字列入力チェック
        sc.nextLine(); // 改行バッファを消す
        System.out.print("Q8: 文字列を入力してください: ");
        String inputStr = sc.nextLine();
        if (inputStr == null || inputStr.isEmpty()) {
            System.out.println("Q8: 入力が無効です");
        } else {
            System.out.println("Q8: 入力内容 → " + inputStr);
        }

        // Q9: 曜日判定（switch文）
        System.out.print("Q9: 1～7の数値を入力してください: ");
        int day = sc.nextInt();
        switch (day) {
            case 1: System.out.println("Q9: 月曜日"); break;
            case 2: System.out.println("Q9: 火曜日"); break;
            case 3: System.out.println("Q9: 水曜日"); break;
            case 4: System.out.println("Q9: 木曜日"); break;
            case 5: System.out.println("Q9: 金曜日"); break;
            case 6: System.out.println("Q9: 土曜日"); break;
            case 7: System.out.println("Q9: 日曜日"); break;
            default: System.out.println("Q9: 無効な入力です");
        }

        // Q10: 月から季節判定（switch文）
        System.out.print("Q10: 1～12の数値を入力してください: ");
        int month = sc.nextInt();
        switch (month) {
            case 12: case 1: case 2:
                System.out.println("Q10: 冬"); break;
            case 3: case 4: case 5:
                System.out.println("Q10: 春"); break;
            case 6: case 7: case 8:
                System.out.println("Q10: 夏"); break;
            case 9: case 10: case 11:
                System.out.println("Q10: 秋"); break;
            default:
                System.out.println("Q10: 無効な月です");
        }

        sc.close(); // Scannerを閉じる
    }
}