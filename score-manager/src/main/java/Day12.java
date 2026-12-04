import java.util.Scanner;

/**
 * W2 第 5 天 · 2026-12-04（周五）
 * 主题：while / do-while + 第一次碰力扣题
 * 写之前先看 阶段1-W2-Day5.md，必测数据在里面。
 * 每写完一题就编译运行一次，别四题都写完再跑。
 */
public class Day12 {

    public static void main(String[] args) {

        // ============================================================
        // 题 1 · while 版求和（和 for 对照）
        // 用 while 求 1+2+...+100
        // 必测：5050
        // 写完在旁边注释：while 的三段分别写在哪
        // ============================================================

        System.out.println(sumByWhile());

        // ============================================================
        // 题 2 · 数位数（while 的经典场景）
        // 给一个整数，用 while 反复 /10，数出它是几位数
        // 必测：987654→6位  12345→5位  7→1位  0→1位（这行是坑）
        // 提示：while (n > 0) 遇到 0 时一次都不进循环
        // ============================================================

        Scanner sc = new Scanner(System.in);
        System.out.print("请输入一个整数：");
        int x = sc.nextInt();
        if (x == 0) {
            System.out.println("它是" + 1 + "位数");
        } else {
            int count = 0;
            while (x != 0) {
                x = x / 10;
                count++;
            }
            System.out.println("它是" + count + "位数");
        }

        // ============================================================
        // 题 3 · 各位相加（力扣 258，用 do-while）
        // 把各位数字加起来；结果还是多位数就继续加，直到一位数
        // 必测：38→2（3+8=11→1+1=2）  0→0  999→9  10→1
        // 要求：用 do-while 写外层（"至少加一次"正好符合 do-while）
        // ============================================================

        System.out.print("请输入一个整数：");
        int number = sc.nextInt();
        while (number / 10 != 0) {
            int ge = number % 10;
            number = number / 10;
            number = number + ge;
        }
        System.out.println(number);

        // ============================================================
        // 题 4 · 回文数（力扣 9）
        // 判断整数是不是回文（正读倒读一样）
        // 必测：121→true  -121→false  10→false  0→true  12321→true
        // 要求：用整数运算，不许 String.valueOf 转字符串
        // 思路：while 一位位拆出来，拼成"倒过来的数"，和原数比
        // ============================================================

        System.out.print("请输入一个整数：");
        int shu = sc.nextInt();
        if (shu < 0) {
            System.out.println("false");
        } else {
            int sum = 0;
            int temp = shu;
            while (shu % 10 != 0) {
                int ge = shu % 10;
                shu = shu / 10;
                sum = sum * 10 + ge;
            }
            System.out.println(sum == temp);
        }
    }

    // ================================================================
    // 建议每题写成一个方法，main 里调用 + 打印。
    // 比如：
    //   static int sumByWhile() { ... }
    //   static int countDigits(int n) { ... }
    //   static int addDigits(int n) { ... }
    //   static boolean isPalindrome(int n) { ... }
    // 这样能反复用不同输入测，不用改代码重跑。
    // ================================================================
    static int sumByWhile() {
        int num = 0;
        int i = 1;//初始化语句
        while (i <= 100) {//条件判断语句
            num = num + i;//循环语句
            i = i + 1;//条件控制语句
        }
        return num;
    }
}
