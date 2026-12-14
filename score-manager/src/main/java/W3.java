public class W3 {
    public static void main(String[] args) {
        int[] a = {5, 10, 15, 20};
        double[] b = new double[8];
        for (int i : a) {//没有arr数组，用a
            System.out.println(i);
        }

        System.out.println(isEven(3));
        printLine();

        int[] scores = {88, 62, 95, 71, 100, 43, 58, 77};
        System.out.println("最高分：" + max(scores));
        System.out.println("最低分：" + min(scores));
        System.out.println("总分：" + sum(scores));
        System.out.printf("平均分：%.2f", avg(scores));
        System.out.println();
        System.out.println("极差：" + (max(scores) - min(scores)));

        System.out.println(isPrime(8));

        //原理1：会变，因为此时b和a的地址值是同一个数组，改一个值另一个也会跟着变
        //原理2：外面的变量不会变，要返回变后的值并赋给外面的变量才会变，因为方法不影响外面的变量

        //改：int max = a[0],没改前输入{-3,-10,-1}时返回0,改后返回-1
    }

    static boolean isEven(int a) {
        return a % 2 == 0;
    }

    static void printLine() {
        for (int i = 1; i < 20; i++) {
            System.out.print("-");
        }
        System.out.println();
    }

    static int max(int[] a) {
        int max = a[0];
        for (int i : a) {
            if (max < i) {
                max = i;
            }
        }
        return max;
    }

    static int min(int[] a) {
        int min = a[0];
        for (int i : a) {
            if (min > i) {
                min = i;
            }
        }
        return min;
    }

    static int sum(int[] a) {
        int sum = 0;
        for (int i : a) {
            sum = sum + i;
        }
        return sum;
    }

    static double avg(int[] a) {
        int sum = sum(a);
        return (double) sum / a.length;
    }

    static boolean isPrime(int n) {
        boolean b = true;
        if (n < 2) {
            b = false;
        } else {
            for (int i = 2; i < n; i++){
                if (n % i == 0){
                    b = false;
                    break;
                }
            }
        }
        return b;
    }
}
