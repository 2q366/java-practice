import java.util.Scanner;

/**
 * 阶段 1 · W2 第 6 天（2026-12-05 周六）
 * 主题：无限循环、break / continue、标签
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

    /**
     * 题1：心里想 42，让用户猜。用 while (true) + break 退出。
     */
    static void guessNumber() {
        Scanner sc = new Scanner(System.in);
        int answer = 42;
        int count = 0;

        while (true) {
            count++;
            System.out.print("请输入你想的数：");
            int gauss = sc.nextInt();
            if (gauss < answer) {
                System.out.println("猜小了");
            } else if (gauss > answer) {
                System.out.println("猜大了");
            } else {
                System.out.println("恭喜你，猜对了，一共猜了" + count + "次。");
                break;
            }
        }
        //sc.close();//这里加了这个下面的sc用不了，坞你的错误
    }

    /**
     * 题2：打印 1~100，逢七过。最后输出「过=N 数=M」。必须用 continue。
     */
    static void sevenPass() {
        int guo = 0;
        int shu = 0;

        for (int i = 1; i <= 100; i++) {
            if (i % 7 == 0 || i % 10 == 7 || i / 10 == 7) {
                guo++;
                continue;
            }
            shu++;
        }

        System.out.println("过=" + guo + " 数=" + shu);
    }

    /**
     * 题3-a：只用 break。i 从 1 到 3，j 从 1 到 3，i*j==4 时退出。
     */
    static void plainBreak() {
        System.out.print("plainBreak   → ");
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 3; j++) {
                if (i * j == 4) {
                    break;
                }
                System.out.print(i + "" + j + " ");
            }
        }
        System.out.println();
    }

    /**
     * 题3-b：用标签 outer: + break outer; 其余同上。
     */
    static void labeledBreak() {
        System.out.print("labeledBreak → ");
        // TODO
        //这个视频里好像没交，不知道outer是什么以及怎么用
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

        int[] score = new int[5];//不会创建这种数组，搜的
        for (int i = 0; i < 5; i++) {
            System.out.print("请输入第" + (i + 1) + "个成绩：");
            score[i] = sc.nextInt();
        }
        for (int j = 0; j < 5; j++) {
            if (score[j] < 0 || score[j] > 100) {
                System.out.println("第 " + (j + 1) + " 个成绩非法，跳过");
                continue;
            }
            sum = sum + score[j];
            count++;
        }

        if (count == 0) {
            System.out.println("无合法成绩。");
        } else {
            System.out.printf("合法成绩" + count + "个，平均成绩为：%.2f", ((double)sum / count));
        }
        sc.close();
    }
}
