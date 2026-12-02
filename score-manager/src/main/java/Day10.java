import java.util.Scanner;

/**
 * W2 第 3 天 · 2026-12-02（周三）
 * 主题：switch 语句 + switch 扩展
 * 写之前先看一眼 阶段1-W2-Day3.md，里面写了必测数据。
 * 每写完一题就编译运行一次，别四题都写完再跑。
 */

public class Day10 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // ============================================================
        // 题 1 · 星期几（switch 入门）
        // 读 1~7，输出「星期一」~「星期日」；0 或 8 或其它 → 「没有这一天」
        // 必测：1 / 4 / 7 / 0 / 8
        // 提示：default 分支就是干这个用的
        // ============================================================
        System.out.print("请输入星期（1-7）：");
        int day = sc.nextInt();

        // TODO 题1：写 switch
        switch (day) {
            case 1:
                System.out.println("星期一");
                break;
            case 2:
                System.out.println("星期二");
                break;
            case 3:
                System.out.println("星期三");
                break;
            case 4:
                System.out.println("星期四");
                break;
            case 5:
                System.out.println("星期五");
                break;
            case 6:
                System.out.println("星期六");
                break;
            case 7:
                System.out.println("星期日");
                break;
            default:
                System.out.println("没有这一天");
                break;
        }

        // ============================================================
        // 题 2 · 这个月有几天（switch + case 穿透）
        // 读月份 1~12，输出天数（2 月按 28 天算）
        //   1/3/5/7/8/10/12 → 31 天
        //   4/6/9/11        → 30 天
        //   2               → 28 天
        //   其它            → 「月份不对」
        // 必测：1 / 4 / 2 / 13
        // 要求：必须用 case 穿透，写成 case 1: case 3: case 5: ... 这种
        // ============================================================
        System.out.print("请输入月份（1-12）：");
        int month = sc.nextInt();

        // TODO 题2：写 switch，用穿透
        switch (month) {
            case 1:
            case 3:
            case 5:
            case 7:
            case 8:
            case 10:
            case 12:
                System.out.println("31天");
                break;
            case 4:
            case 6:
            case 9:
            case 11:
                System.out.println("30天");
                break;
            case 2:
                System.out.println("28天");
                break;
            default:
                System.out.println("月份不存在");
                break;
        }

        // ============================================================
        // 题 3 · 简易计算器（switch 判运算符）
        // 读两个整数和一个运算符字符（+ - * /）
        //   除法保留 2 位小数
        //   除数为 0     → 「除数不能为 0」
        //   运算符不认识 → 「不支持的运算符」
        // 必测：7 2 + → 9       7 2 - → 5      7 2 * → 14
        //       7 2 / → 3.50    7 0 / → 除数不能为 0
        //       7 2 % → 不支持的运算符
        // 坑1：sc.next().charAt(0) 读一个字符
        // 坑2：除数为 0 要先判再算，别算完再判（会抛异常）
        // ============================================================
        System.out.print("请输入第一个数：");
        int a = sc.nextInt();
        System.out.print("请输入运算符（+ - * /）：");
        char op = sc.next().charAt(0);
        System.out.print("请输入第二个数：");
        int b = sc.nextInt();

        // TODO 题3：写 switch (op)
        switch (op) {
            case '+' -> System.out.println(a + b);
            case '-' -> System.out.println(a - b);
            case '*' -> System.out.println(a * b);
            case '/' -> {
                switch (b) {//可以用if，但是为了应用刚学的知识没用
                    case 0:
                        System.out.println("除数不能为 0");
                        break;
                    default:
                        System.out.printf("%.2f", (double) a / b);
                        break;
                }
            }
            default -> System.out.println("不支持的运算符");
        }
        // ============================================================
        // 题 4 · 分数转等级（if 和 switch 各写一遍）
        // 90~100 → A   80~89 → B   70~79 → C   60~69 → D   0~59 → E
        // 其它（<0 或 >100）→ 「分数不合法」
        // 必测：100 / 90 / 89 / 60 / 59 / -1 / 101
        // 要求：写两个方法，main 里各调一次，打印两个结果对比
        //   gradeByIf     —— 用 if-else if 写
        //   gradeBySwitch —— 用 switch 写（提示：先 score / 10）
        // 目的：亲手体会「switch 判不了区间」
        // ============================================================
        System.out.print("请输入分数（0-100）：");
        int score = sc.nextInt();

        // TODO 题4：调用两个方法，把结果打印出来
        System.out.println("if 版：");//这里写成System.out.println("switch 版：" + gradeBySwitch(score));结果会在字符串上面一行
        System.out.println(gradeByIf(score));
        System.out.println("switch 版：");
        System.out.println(gradeBySwitch(score));

        sc.close();
    }

    // ================================================================
    // 下面是题 4 要写的两个方法（方法写在 main 外面、类里面）
    // 现在先返回空串占位，让程序能编译。你把里面换成真正的逻辑。
    // ================================================================

    static String gradeByIf(int score) {
        // TODO 题4-a：用 if-else if 写
        if (score < 0 || score > 100) {
            System.out.println("分数不合法");
        } else if (score >= 90) {
            System.out.println("A");
        } else if (score >= 80) {
            System.out.println("B");
        } else if (score >= 70) {
            System.out.println("C");
        } else if (score >= 60) {
            System.out.println("D");
        } else {
            System.out.println("E");
        }
        return "";
    }

    static String gradeBySwitch(int score) {
        // TODO 题4-b：用 switch 写
        // 提示：switch (score / 10) —— 100 会变成 10，要注意这个边界
        switch (score / 10) {//判断-9~-1和101~109结果是错的
            case 9, 10 -> System.out.println("A");
            case 8 -> System.out.println("B");
            case 7 -> System.out.println("C");
            case 6 -> System.out.println("D");
            case 0, 1, 2, 3, 4, 5 -> System.out.println("E");
            default -> System.out.println("分数不合法");
        }
        return "";
    }
}
