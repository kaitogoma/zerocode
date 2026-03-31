package curriculum.b;

public class Question5 {

    public static void main(String[] args) {

        // Q1
        helloWorld();

        // Q2
        int num = 10;
        int result = doubleValue(num);
        System.out.println(num + " を 2 倍すると " + result + " です。");

        // Q3
        int num1 = 7;
        int num2 = 10;

        if (isEven(num2)) {
            System.out.println(num2 + " は偶数です。");
        } else {
            System.out.println(num2 + " は奇数です。");
        }

        if (isEven(num1)) {
            System.out.println(num1 + " は偶数です。");
        } else {
            System.out.println(num1 + " は奇数です。");
        }

        // Q4
        sayHello();

        // Q5
        Animal animal = new Animal();
        animal.setName("ライオン");
        animal.setLength(2.1);
        animal.setSpeed(80);

        System.out.println("動物名：" + animal.getName());
        System.out.println("体長：" + animal.getLength() + "m");
        System.out.println("速度：" + animal.getSpeed() + "km/h");
    }

    // Q1
    public static void helloWorld() {
        System.out.println("Hello, World!");
    }

    // Q2
    public static int doubleValue(int num) {
        return num * 2;
    }

    // Q3
    public static boolean isEven(int num) {
        return num % 2 == 0;
    }

    // Q4（Greetingの代わり）
    public static void sayHello() {
        System.out.println("こんにちは！");
    }

    // Q5（Animalクラスを内部クラスとして作成）
    static class Animal {
        private String name;
        private double length;
        private int speed;

        public void setName(String name) {
            this.name = name;
        }

        public void setLength(double length) {
            this.length = length;
        }

        public void setSpeed(int speed) {
            this.speed = speed;
        }

        public String getName() {
            return this.name;
        }

        public double getLength() {
            return this.length;
        }

        public int getSpeed() {
            return this.speed;
        }
    }
}
