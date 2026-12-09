import java.util.Random;

/**
 * 阶段 1 · W3 第 3 天（2026-12-09 周三）· 交换 + 打乱 + 内存图
 * <p>
 * 写完必查 4 件事：
 * ① 有整数除法吗？
 * ② 测边界了吗？（单元素 / 找不到 / 两个相同的数）
 * ③ int[] b = a; 之后改 b，a 会变吗？（会！）
 * ④ 两数之和的内层循环是从 m+1 开始的吗？
 */
public class Day16 {

    public static void main(String[] args) {

        // ========== 旧题闭卷重做：求和统计（不看昨天的代码）==========
        // {88, 62, 95, 71, 100, 43, 71} → 530 / 75.71 / 3个 / 100 / 43 / 低于平均 62 71 43 71
        int[] scores = {88, 62, 95, 71, 100, 43, 71};
        int sum = 0;
        for (int i = 0; i < scores.length; i++) {
            sum = sum + scores[i];
        }
        double avg = (double) sum / scores.length;
        int count = 0;
        int max = scores[0];
        int min = scores[0];
        for (int i = 0; i < scores.length; i++) {
            if (scores[i] >= 80) {
                count++;
            }
            if (max < scores[i]) {
                max = scores[i];
            }
            if (min > scores[i]) {
                min = scores[i];
            }
        }
        System.out.printf("和为：" + sum + "   平均分为：%.2f", avg);
        System.out.println();
        System.out.println("高于80分的有" + count + "个");
        System.out.println("最高分：" + max + "   最低分：" + min);
        System.out.print("低于平均的有：");
        for (int i : scores) {
            if (i < avg) {
                System.out.print(i + " ");
            }
        }
        System.out.println();


        // ========== 新题 1 Part A：交换任意两个位置 ==========
        // {10,20,30,40,50} 交换 a[1] 和 a[3] → 10 40 30 20 50
        int[] a = {10, 20, 30, 40, 50};
        int i = 1, j = 3;
        int temp;
        temp = a[i];
        a[i] = a[j];
        a[j] = temp;
        for (int number : a) {
            System.out.print(number + " ");
        }
        System.out.println();


        // ========== 新题 1 Part B：打乱数组 ==========
        // {1..10} 用 Random(42) 从后往前洗牌 → 5 7 3 2 8 10 9 6 4 1
        int[] b = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        Random r = new Random(42);//这里老师好像没教在使用方法的时候定义参数,不知道这个参数表示什么意思，但结果和答案一样
        //Random r = new Random();
        int temp1;
        for (int k = b.length - 1; k > 0; k--) {
            int p = r.nextInt(k + 1);
            temp1 = b[k];
            b[k] = b[p];
            b[p] = temp1;
        }
        for (int s : b) {
            System.out.print(s + " ");
        }
        System.out.println();

        // ========== 新题 2：两数之和 ==========
        // {2,7,11,15} target=9 → 下标 0,1
        // {3,2,4} target=6 → 下标 1,2
        // {3,3} target=6 → 下标 0,1
        //int[] nums = {2,7,11,15};
        //int[] nums = {3,2,4};
        int[] nums = {3,3};
        int target = 6;
        int temp2 = -1;
        int temp3 = -1;
        for (int m = 0; m < nums.length; m++) {
            for (int n = m + 1; n < nums.length; n++) {
                if (nums[m] + nums[n] == target) {
                    temp2 = m;
                    temp3 = n;
                    break;
                }
            }
            if (temp2 >= 0) {
                break;
            }
        }
        if (temp2 < 0) {
            System.out.println("无");
        } else {
            System.out.println("下标：" + temp2 + "，" + temp3);
        }


        // ========== 内存图实验（P62 看完后跑一下，不用改）==========
        // 这四行是给你看的，直接跑，观察结果
        int[] p1 = {1, 2, 3};
        int[] p2 = p1;        // 不是复制，是同一块内存------>地址值是一样的，表示读取的值是一样的，一个数组改了，另外一个读取的是改了之后的数
        p2[0] = 99;
        System.out.println("P62 实验：改 p2[0] 之后 p1[0] = " + p1[0]);   // 猜猜是多少？ 99
    }
}
