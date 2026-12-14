import java.util.Scanner;

public class Day18 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入第一个数：");
        int a = sc.nextInt();
        System.out.println("请输入第二个数：");
        int b = sc.nextInt();
        System.out.println("它们两个的和为：" + add(a,b));

        System.out.println("请输入一个整数：");
        int n = sc.nextInt();
        System.out.println("它的平方为：" + square(n));

        //int[] scores = {5};
        //int[] scores = {-3,-10,-1};
        int[] scores = {88, 62, 95, 71, 100, 43};
        System.out.println("和为：" + sum(scores));
        System.out.printf("平均值为：%.2f", avg(scores));
        System.out.println();
        System.out.println("最大值为：" + max(scores));
        System.out.println("最小值为：" + min(scores));
        System.out.println("总和的两倍为：" + (sum(scores) * 2));
        System.out.println("最高分和最低分的差：" + (max(scores) - min(scores)));

        sc.close();
    }

    static int add (int a,int b){
        return a + b;
    }

    static int square(int n){
        return n * n;
    }

    static int max(int[] a){
        int max = a[0];
        for (int i = 1; i < a.length; i++) {
            if (max < a[i]){
                max = a[i];
            }
        }
        return max;
    }

    static int min(int[] a){
        int min = a[0];
        for (int i = 1; i < a.length; i++) {
            if (min > a[i]){
                min = a[i];
            }
        }
        return min;
    }

    static int sum(int[] a){
        int sum = 0;
        for (int i : a){
            sum = sum + i;
        }
        return sum;
    }

    static double avg(int[] a){
        return (double) sum(a) / a.length;
    }
}
