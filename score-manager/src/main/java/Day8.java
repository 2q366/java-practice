import java.util.Scanner;

public class Day8 {
    public static void main(String[] args) {

        // ============ 题 1：三元基础 ============
        int score = 78;
        // TODO: 用三元把 及格/不及格 存进 String 变量并打印
        String s = "";

        // TODO: 三元的嵌套——一行求 x, y, z 的最大值
        int x = 3, y = 9, z = 5;
        int max = 0;

        System.out.println("----------");

        // ============ 题 2：优先级实验（先写注释猜，再跑） ============
        System.out.println(true || false && false);   // 猜：
        System.out.println((true || false) && false); // 猜：
        System.out.println(1 + 2 > 2);                // 猜：

        System.out.println("----------");

        // ============ 题 3：if 三种格式 ============
        int n = -5;
        // 格式一：单 if，只判断 n > 0 打印「正数」
        // TODO:

        // 格式二：if-else，n > 0 打「正数」，否则「非正数」
        // TODO:

        // 格式三：if - else if - else，n>100「大」/ n>0「中」/ 否则「小」
        // TODO:

        System.out.println("----------");

        // ============ 题 4：悬垂 else 陷阱 ============
        // 先猜：n = -5 时，else 属于哪个 if？会不会打印？
        // 猜：

        if (n > 0)
            if (n > 10) System.out.println("大于10");
            else System.out.println("0~10之间");

        // TODO: 然后加一对大括号把内层 if（含 else）包起来，再跑一次，看结果变不变
    }
}
