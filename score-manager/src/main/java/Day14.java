/**
 * 阶段 1 · W3 第 1 天（2026-12-07 周一）· 数组入门
 * 用法：每个题写完后注释掉，再写下一题（你的习惯）。
 * 必查 4 件事（写完看一遍）：
 *   ① 需要小数的地方有没有发生整数除法？
 *   ② 测了边界吗（单个元素 / 空数组 / 负数 / 相等值）？
 *   ③ 循环该用 < 还是 <=？（数组下标 0 ~ length-1）
 *   ④ 擂台初始化用 a[0] 还是 0？（负数数组必须 a[0]）
 */
public class Day14 {

    public static void main(String[] args) {

        // ========== 旧题闭卷重写：成绩统计 ==========
        // 要求：不用看 12-05 的代码，从空白写。
        // 数组 {85, 92, 78, 60, 99} → 总分 414，平均分 82.80（保留 2 位小数）
        int[] oldScores = {85, 92, 78, 60, 99};
        int sum = 0;
        for (int i = 0; i < oldScores.length; i++) {
            sum = sum + oldScores[i];
        }
        System.out.println("总分：" + sum);
        System.out.printf("平均分：%.2f", ((double)sum / oldScores.length));
        System.out.println();

        // ========== 新题 1：数组基本操作 ==========
        // 用 {12, 45, 7, 89, 23} 输出 5 行
        int[] arr = {12, 45, 7, 89, 23};
        //int[] arr = {5};改成5不是必崩吗
        System.out.println("数组长度：" + arr.length);
        System.out.println("第 1 个元素：" + arr[0]);
        System.out.println("第 3 个元素：" + arr[2]);
        System.out.println("最后一个元素：" + arr[arr.length - 1]);
        System.out.print("所有元素：");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();

        // 做完后再把 arr 改成 {5} 测一次，程序不能崩



        // ========== 新题 2：求最值 + 求平均 ==========
        // 数组 {88, 62, 95, 71, 100, 43} → max 100 / min 43 / avg 76.5
        int[] scores = {88, 62, 95, 71, 100, 43};
        //int[] scores = {5};
        //int[] scores = {-3,-10,-1};
        int max = scores[0];
        int min = scores[0];
        int sum1 = 0;
        for (int i : scores){
            if (max < i){
                max = i;
            }
            if (min > i){
                min = i;
            }
            sum1 = sum1 + i;
        }
        System.out.println("最大值为：" + max);
        System.out.println("最小值为：" + min);
        System.out.printf("平均值为：%.2f", ((double)sum1 / scores.length));
        System.out.println();

        // 必测 3 组：{88,62,95,71,100,43} / {5} / {-3,-10,-1}



        // ========== 新题 3：数组反转（原地，不许新建数组）==========
        int[] a = {1, 2, 3, 4, 5};
        //int[] a ={1,2,3,4};
        //int[] a ={7};
        //int[] a ={};
        int temp;
        for (int i = 0; i < a.length ; i++) {
            temp = a[i];
            a[i] = a[(a.length - 1) - i];
            a[(a.length - 1) - i] = temp;
            if (((a.length - 1) - i) == i){
                break;
            } else if (a.length % 2 == 0) {
                if (((a.length - 1) - i) == (i + 1)){
                    break;
                }
            }
        }
        for (int number : a){
            System.out.print(number + " ");
        }

        // 提示：i 从 0 往后、j 从 length-1 往前，交换到中间
        // 关键：循环条件 i < a.length / 2（不是 i < a.length，否则换回去了）
        // 必测 4 组：{1,2,3,4,5} / {1,2,3,4} / {7} / {}
    }
}
