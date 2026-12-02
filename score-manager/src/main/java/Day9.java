import java.util.Scanner;

/**
 * W2 Day2 · 2026-12-01（周二）
 * 主题：if 第二种格式（if-else） + 第三种格式（if-else if-else）
 * 规则：每道题自己写，写完立刻跑，按题目要求把测试数据全试一遍。
 * 跑通了再把这一题注释掉，写下一题。
 */
public class Day9 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // ============================================================
        // 题 1 · 气温提示
        // 读一个整数温度：
        //   >= 30  → 打印「太热了，开空调」
        //   否则    → 打印「温度适宜」
        // 必测：29 / 30 / 31 / -5 / 0
        // ============================================================
        System.out.print("请输入温度：");
        int temp = sc.nextInt();

        // TODO 题1：在这里写你的 if-else
        // 提示：今天学的是「二选一」，不是单独的 if
        if (temp >= 30) {
            System.out.println("太热了，开空调");
        }else {
            System.out.println("温度适宜");
        }


        // ============================================================
        // 题 2 · 考试奖励（if-else if-else 多分支）
        // 读一个分数（0-100）：
        //   >= 90 → 奖励手机
        //   >= 80 → 奖励平板
        //   >= 60 → 没有奖励
        //   < 60  → 挨一顿揍
        // 必测：100 / 90 / 89 / 80 / 60 / 59
        // 注意：不要写 score >= 80 && score < 90，else if 已经保证前面不成立了
        // ============================================================
        System.out.print("请输入分数：");
        int score = sc.nextInt();

        // TODO 题2：写四分支
        if (score >= 0 && score <= 100) {
            if (score >= 90) {
                System.out.println("奖励手机");
            } else if (score >= 80) {
                System.out.println("奖励平板");
            } else if (score >= 60) {
                System.out.println("没有奖励");
            } else {
                System.out.println("挨一顿揍");
            }
        }else {
            System.out.println("请输入正确分数");
        }

        // ============================================================
        // 题 3 · 会员折扣（区间阶梯）
        // 读消费金额（整数，元），输出实付金额（保留 1 位小数）：
        //   < 100      → 不打折
        //   100 ~ 499  → 9 折
        //   500 ~ 999  → 8 折
        //   >= 1000    → 7 折
        // 必测：99 / 100 / 499 / 500 / 999 / 1000
        // 输出示例：消费 100 元，实付 90.0 元
        // 提示：100 * 0.9 结果是 double，不用强转
        // ============================================================
        System.out.print("请输入消费金额：");
        int money = sc.nextInt();

        // TODO 题3：先算实付金额，再按格式打印
        // 可以先用一个 double pay 变量存结果，最后一个 println
        if (money > 0) {
            if (money >= 1000) {
                System.out.println("需要支付：" + (money * 0.7));
            } else if (money >= 500) {
                System.out.println("需要支付：" + (money * 0.8));
            } else if (money >= 100) {
                System.out.println("需要支付：" + (money * 0.9));
            } else {
                System.out.println("需要支付：" + (double)money);
            }
        }else {
            System.out.println("请输入正确金额");
        }

        // ============================================================
        // 题 4 · 这个月有几天（条件嵌套）
        // 读年份、月份（1-12），输出这个月多少天：
        //   1/3/5/7/8/10/12 月 → 31 天
        //   4/6/9/11 月       → 30 天
        //   2 月              → 闰年 29 天，平年 28 天
        // 闰年：(y % 4 == 0 && y % 100 != 0) || (y % 400 == 0)
        // 必测：2024-2(29) / 2025-2(28) / 1900-2(28) / 2000-2(29) / 2026-4(30) / 2026-12(31)
        // 输出示例：2024 年 2 月有 29 天
        // ============================================================
        System.out.print("请输入年份：");
        int year = sc.nextInt();
        System.out.print("请输入月份：");
        int month = sc.nextInt();

        // TODO 题4：先用 if-else if 判月份大类，2 月里再嵌一个闰年判断
        // 嵌套的时候记得加缩进，不然自己都看不懂
        if (month == 4 || month == 6 || month == 9 || month == 11) {
            System.out.println(year + "年" + month + "月有30天");
        } else if (month == 2) {
            if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
                System.out.println(year + "年2月有29天");
            }else {
                System.out.println(year + "年2月有28天");
            }
        }else {
            System.out.println(year + "年" + month + "月有31天");
        }


        sc.close();
    }
}
