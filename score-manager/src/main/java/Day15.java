import java.util.Scanner;
/**
 * 阶段 1 · W3 第 2 天（2026-12-08 周二）· 动态初始化 + 求和统计
 * 写完必查 4 件事：
 * ① 有整数除法吗？（平均分要 (double) sum / length）
 * ② 测边界了吗？（单元素 / 全0 / 找不到）
 * ③ char 打印是空白，要 (int)c 才看得见码值
 * ④ 动态/静态不能混用：new int[3]{...} 编译报错
 */
public class Day15 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // ========== 旧题闭卷重做：数组基本操作（不看昨天的代码）==========
        // {12, 45, 7, 89, 23} 输出 长度 / 第1个 / 第3个 / 最后一个 / 全部遍历
        int[] old = {12, 45, 7, 89, 23};
        System.out.println("长度：" + old.length);
        System.out.println("第一个：" + old[0]);
        System.out.println("第三个：" + old[2]);
        System.out.println("最后一个：" + old[old.length - 1]);
        for (int i : old) {
            System.out.print(i + " ");
        }
        System.out.println();

        // ========== 新题 1：动态初始化实验 ==========
        // 1) new int[4] 直接打印默认值
        // 2) 循环填 1~4 再打印
        // 3) double[3] / boolean[2] / String[3] / char[2] 各打印默认值
        //    char 要 (int)c 才看得见（默认码值 0）
        int[] arr = new int[4];
        System.out.println(arr[3]);
        for (int i = 0; i < arr.length; i++) {
            System.out.print("请输入第" + (i + 1) + "个数：");
            arr[i] = sc.nextInt();
        }
        for (int i : arr) {
            System.out.print(i + " ");
        }
        System.out.println();
        double[] arr1 = new double[3];//0.0
        boolean[] arr2 = new boolean[2];//false
        String[] arr3 = new String[3];//null
        char[] arr4 = new char[2];//\u0000
        System.out.println(arr4[1]);
        System.out.println(arr2[1]);
        System.out.println(arr3[1]);
        System.out.println(arr1[1]);


        // ========== 新题 2：求和 + 统计个数 ==========
        // {88, 62, 95, 71, 100, 43, 71} → 总分 530 / 平均 75.71 / ≥80 的 3 个 / max 100 / min 43
        // 再打印：低于平均分的：62 71 43 71
        int[] scores = {88, 62, 95, 71, 100, 43, 71};
        int sum = 0;
        for (int i = 0; i < scores.length; i++) {
            sum = sum + scores[i];
        }
        double avg = (double) sum / scores.length;
        int count = 0;
        for (int i = 0; i < scores.length; i++) {
            if (scores[i] >= 80) {
                count++;
            }
        }
        int max = scores[0];
        int min = scores[0];
        for (int i = 1; i < scores.length; i++) {
            if (max < scores[i]) {
                max = scores[i];
            }
            if (min > scores[i]) {
                min = scores[i];
            }
        }
        System.out.print("低于平均分的有：");
        for (int i = 0; i < scores.length; i++) {
            if (scores[i] < avg) {
                System.out.print(scores[i] + " ");
            }
        }
        System.out.println();
        System.out.println("总分：" + sum);
        System.out.printf("平均分：%.2f", avg);
        System.out.println();
        System.out.println(">=80的有" + count + "个");
        System.out.println("最高分：" + max);
        System.out.println("最低分：" + min);


        // ========== 新题 3：判断存在 + 找位置 ==========
        // {15, 28, 7, 92, 46} 里找 92 / 100 / 15
        // 找不到用 -1 表示；找到就 break
        int[] a = {15, 28, 7, 92, 46};
        System.out.println();
        System.out.print("请输入一个数：");
        int number = sc.nextInt();
        int count1 = -1;
        for (int i = 0;i < a.length;i++) {
            if (number == a[i]) {
                count1 = i;
                System.out.println("找到了在a[" + i + "]");
                break;
            }
        }
        if (count1 < 0) {
            System.out.println("不存在，-1");
        }
    }
}
