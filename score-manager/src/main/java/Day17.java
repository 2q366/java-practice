import java.util.Random;

/**
 * 阶段 1 · W3 第 4 天（2026-12-10 周四）· 方法入门
 * 今天只学「无参数 / 无返回值」这一种形态。
 * 写完必查 4 件事：
 * ① 方法定义在 main 外面（同一个类里，但在 main 的花括号外）
 * ② 方法名后面有括号 ()，即使没有参数
 * ③ 每个方法都有 static（今天的骨架）
 * ④ 调用时写 方法名();  不加 static、不加 void
 */
public class Day17 {

    public static void main(String[] args) {

        // ========== 旧题闭卷重做：交换 + 打乱（不看昨天的代码）==========
        // {10,20,30,40,50} 交换 a[1] 和 a[3] → 10 40 30 20 50
        int[] a = {10, 20, 30, 40, 50};
        int temp = a[1];
        a[1] = a[3];
        a[3] = temp;
        printAll(a);//下面已经有遍历方法了，直接使用就行
        System.out.println();

        // {1..10} 用 Random(42) 洗牌 → 5 7 3 2 8 10 9 6 4 1
        int[] b = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        Random r = new Random(42);
        for (int i = b.length - 1; i > 0; i--) {//这里只写了洗牌，没说从前往后还是从后往前，根据自己记忆写的，发现结果不对翻了昨天的题目
            int number = r.nextInt(i + 1);//这里我写的是nextInt(b.length)，明明i + 1 == b.length，但是结果不一样
            temp = b[i];
            b[i] = b[number];
            b[number] = temp;
        }
        printAll(b);
        System.out.println();


        // ========== 新题 1：写你的第一个方法 ==========
        // 调用 sayHello() 两次，每次输出：

        sayHello();
        sayHello();


        // ========== 新题 2：把数组题拆成方法（今天的核心）==========
        //int[] scores = {88, 62, 95, 71, 100, 43};
        //int[] scores = {5};
        int[] scores = {-3,-10,-1};
        printMax(scores);    // → 最大值：100
        printMin(scores);    // → 最小值：43
        printAvg(scores);    // → 平均分：76.50
        printAll(scores);    // → 88 62 95 71 100 43
        //printSum(scores);    // → 总和：459  这个和已经在计算平均数的时候计算过一次了，直接在计算平均分方法里输出和就行

        // 必测 3 组：
        //   {88,62,95,71,100,43} → 100 / 43 / 76.50 / 459
        //   {5}                  → 5 / 5 / 5.00 / 5
        //   {-3,-10,-1}          → -1 / -10 / -4.67 / -14
    }


    // ========== 在这里写你的方法（都在 main 外面）==========

    // 新题 1 的方法
    static void sayHello() {
        System.out.println("==========");
        System.out.println("你好，我是方法");
        System.out.println("==========");
    }

    // 新题 2 的五个方法，骨架给你了，自己填方法体：

    static void printMax(int[] a) {
        int max = a[0];
        for (int i = 0; i < a.length; i++) {
            if (max < a[i]) {
                max = a[i];
            }
        }
        System.out.println("最高分：" + max);
    }

    static void printMin(int[] a) {
        int min = a[0];
        for (int i = 0; i < a.length; i++) {
            if (min > a[i]) {
                min = a[i];
            }
        }
        System.out.println("最高分：" + min);
    }


    static void printAvg(int[] a) {
        // 求和 → (double) sum / a.length → printf("%.2f")
        int sum = 0;
        for (int i : a) {
            sum = sum + i;
        }
        double avg = (double) sum / a.length;
        System.out.printf("和为：" + sum + "  平均分为：%.2f", avg);
        System.out.println();
    }


    static void printAll(int[] a) {
        for (int i : a) {
            System.out.print(i + " ");
        }
        System.out.println();
    }

    /*static void printSum(int[] a) {
        int sum = 0;
        for (int i : a) {
            sum = sum + i;
        }
        System.out.println("和为：" + sum);
    }*/
}
