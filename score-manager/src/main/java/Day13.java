import java.util.Scanner;

/**
 * 阶段 1 · W2 第 6 天（2026-12-05 周六）
 * 主题：无限循环、break / continue、标签
 *
 * 题1 猜数字    —— 只写方法体，main 里已调好
 * 题2 逢七过    —— TODO 在方法里
 * 题3 break 对比 —— 两个方法都要写
 * 题4 成绩统计  —— 明天验收的预热
 */
public class Day13 {

    public static void main(String[] args) {
        System.out.println("=== 题1 猜数字 ===");
        guessNumber();

        System.out.println();
        System.out.println("=== 题2 逢七过 ===");
        sevenPass();

        System.out.println();
        System.out.println("=== 题3 break 只跳一层 vs 标签 ===");
        plainBreak();
        labeledBreak();

        System.out.println();
        System.out.println("=== 题4 成绩统计 ===");
        scoreStat();
    }

    /** 题1：心里想 42，让用户猜。用 while (true) + break 退出。 */
    static void guessNumber() {
        Scanner sc = new Scanner(System.in);
        int answer = 42;
        int count = 0;

        // TODO 在这里写循环
        // 提示：while (true) { 读一个数; count++; 比大小; 猜中就 break; }

        sc.close();
    }

    /** 题2：打印 1~100，逢七过。最后输出「过=N 数=M」。必须用 continue。 */
    static void sevenPass() {
        int guo = 0;
        int shu = 0;

        // TODO 循环 1~100
        // 判断：i % 7 == 0 || i % 10 == 7 || i / 10 == 7 → guo++ 并 continue
        // 否则 shu++

        System.out.println("过=" + guo + " 数=" + shu);
    }

    /** 题3-a：只用 break。i 从 1 到 3，j 从 1 到 3，i*j==4 时退出。 */
    static void plainBreak() {
        System.out.print("plainBreak   → ");
        // TODO
        System.out.println();
    }

    /** 题3-b：用标签 outer: + break outer; 其余同上。 */
    static void labeledBreak() {
        System.out.print("labeledBreak → ");
        // TODO
        System.out.println();
    }

    /**
     * 题4：读 5 个成绩，非法（<0 或 >100）的跳过并提示，合法的算平均分。
     * 输出格式：合法成绩 N 个，平均分 XX.XX
     */
    static void scoreStat() {
        Scanner sc = new Scanner(System.in);
        int sum = 0;
        int count = 0;

        // TODO 循环 5 次
        // 非法 → println("第 " + i + " 个成绩非法，跳过"); continue;
        // 合法 → sum += x; count++;
        // 最后：count == 0 要单独处理，不能除以 0

        sc.close();
    }
}
