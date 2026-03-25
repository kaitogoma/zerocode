package curriculum.b;

public class Question1 {
	public class Main {
	    public static void main(String[] args) {

	        byte byteNum = 10;
	        short shortNum = 100;
	        int intNum = 1000;
	        long longNum = 10000L;

	        float floatNum = 9.5f;
	        double doubleNum = 10.5;

	        char letter = 'a';
	        String letters = "ハロー";

	        boolean isBoolean = true;


	        System.out.println(intNum + longNum + byteNum);
	        System.out.println(intNum + longNum + byteNum);


	        System.out.println(byteNum * 2);
	        System.out.println(byteNum * 2);


	        System.out.println(letter + " " + letters + " " + isBoolean);
	        System.out.println(letter + " " + letters + " " + isBoolean);


	        System.out.println(byteNum + shortNum + intNum + longNum + (int)floatNum + (int)doubleNum);


	        System.out.println((long)byteNum * shortNum * intNum * longNum);


	        System.out.println(doubleNum / 100);


	        System.out.println(byteNum - shortNum);

	                String name;
	                name = "山田太郎";

	                System.out.println("こんにちは、" + name + "さん！");

	                int age;
	                age = 25;

	                System.out.println("年齢:" + age + "歳");

	                int score;
	                score = 80;
	                score = score + 20;

	                System.out.println("最終スコア" + score);


	                double price = 99.99;
	                int intPrice = (int) price;

	                System.out.println("整数価格: " + intPrice);

	                String numStr = "123";
	                int num = Integer.parseInt(numStr);

	                System.out.println("変換後の値: " + (num + 10));


	                int num1 = 50;
	                String numStr1 = String.valueOf(num1);

	                System.out.println("得点: " + numStr1 + "点");


	                int a = 10;
	                int b = 20;

	                boolean result = a < b;

	                System.out.println(result);

	                int x = 15;

	                String result1 = (x >= 10) ? "OK" : "NG";

	                System.out.println(result1);

	                String text = "私はJavaが好きです。Javaは楽しい！";

	                String replacedText = text.replace("Java", "Python");

	                System.out.println(replacedText);





	                

















	            }
	        }

	}

