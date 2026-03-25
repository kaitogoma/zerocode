package curriculum.b;

import java.util.Scanner;

public class QuestionArray {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Q1: 配列 [1,2,3,4,5] を順番に表示
        System.out.println("Q1:");
        int[] arr1 = {1, 2, 3, 4, 5};
        for (int n : arr1) {
            System.out.print(n + " ");
        }
        System.out.println("\n");

        // Q2: 配列 [10,20,30,40,50] を逆順に表示
        System.out.println("Q2:");
        int[] arr2 = {10, 20, 30, 40, 50};
        for (int i = arr2.length - 1; i >= 0; i--) {
            System.out.print(arr2[i] + " ");
        }
        System.out.println("\n");

        // Q3: 配列 [3,5,7,9,11] の合計
        System.out.println("Q3:");
        int[] arr3 = {3, 5, 7, 9, 11};
        int sum3 = 0;
        for (int n : arr3) {
            sum3 += n;
        }
        System.out.println("合計: " + sum3 + "\n");

        // Q4: 配列 [12,7,9,21,5,18] の最大値と最小値
        System.out.println("Q4:");
        int[] arr4 = {12, 7, 9, 21, 5, 18};
        int max4 = arr4[0];
        int min4 = arr4[0];
        for (int n : arr4) {
            if (n > max4) max4 = n;
            if (n < min4) min4 = n;
        }
        System.out.println("最大値: " + max4 + ", 最小値: " + min4 + "\n");

        // Q5: 配列 [1,2,3,4,5] を 2倍して表示（拡張for文）
        System.out.println("Q5:");
        int[] arr5 = {1, 2, 3, 4, 5};
        for (int n : arr5) {
            System.out.print(n * 2 + " ");
        }
        System.out.println("\n");

        // Q6: 配列 [4,7,10,15,20] にユーザー入力が含まれるか判定
        System.out.println("Q6:");
        int[] arr6 = {4, 7, 10, 15, 20};
        System.out.print("数値を入力してください: ");
        int input6 = sc.nextInt();
        boolean found = false;
        for (int n : arr6) {
            if (n == input6) {
                found = true;
                break;
            }
        }
        if (found) {
            System.out.println(input6 + "は配列に含まれています");
        } else {
            System.out.println(input6 + "は配列に含まれていません");
        }
        System.out.println();

        // Q7: 2次元配列 {{1,2},{3,4},{5,6}} の全要素表示
        System.out.println("Q7:");
        int[][] arr7 = {{1, 2}, {3, 4}, {5, 6}};
        for (int[] row : arr7) {
            for (int n : row) {
                System.out.print(n + " ");
            }
            System.out.println();
        }
        System.out.println();

        // Q8: 2次元配列 {{10,20,30},{40,50,60},{70,80,90}} の全要素合計
        System.out.println("Q8:");
        int[][] arr8 = {{10, 20, 30}, {40, 50, 60}, {70, 80, 90}};
        int sum8 = 0;
        for (int[] row : arr8) {
            for (int n : row) {
                sum8 += n;
            }
        }
        System.out.println("合計: " + sum8 + "\n");

        // Q9: 2次元配列 {{12,15,8},{6,19,25},{30,2,10}} の最大値と最小値
        System.out.println("Q9:");
        int[][] arr9 = {{12, 15, 8}, {6, 19, 25}, {30, 2, 10}};
        int max9 = arr9[0][0];
        int min9 = arr9[0][0];
        for (int[] row : arr9) {
            for (int n : row) {
                if (n > max9) max9 = n;
                if (n < min9) min9 = n;
            }
        }
        System.out.println("最大値: " + max9 + ", 最小値: " + min9 + "\n");

        // Q10: 3次元配列 {{{1,2},{3,4}},{{5,6},{7,8}}} の全要素表示
        System.out.println("Q10:");
        int[][][] arr10 = {{{1,2},{3,4}},{{5,6},{7,8}}};
        for (int[][] matrix : arr10) {
            for (int[] row : matrix) {
                for (int n : row) {
                    System.out.print(n + " ");
                }
                System.out.println();
            }
            System.out.println();
        }

        sc.close();
    }
}