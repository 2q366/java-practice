public class Day19 {
    public static void main(String[] args) {
        int[] score = {90, 98, 78, 24, 62};
        System.out.println("和为：" + sum(score));
        System.out.println("平均值为：" + avg(score));
        System.out.println("最大值为：" + max(score));
        System.out.println("最小值为：" + min(score));

        int[] a = {3, 7, 1, 9, 4};
        System.out.println(contains(a, 5));//已试过其它值

        int[] b = {3, 7, 3, 9, 3, 4};
        System.out.println(countOf(b, 5));//其他值已试过

        int[] s1 = {88, 62, 95, 71, 100, 43};
        System.out.println(passRate(s1, 60));

        int[] s2 = {50, 45, 30};
        System.out.println(passRate(s2, 60));

        int[] s3 = {90, 85};
        System.out.println(passRate(s3, 60));
    }

    static boolean contains(int[] a, int target) {
        for (int i : a) {
            if (target == i) {
                return true;
            }
        }
        return false;
    }

    static int countOf(int[] a, int target) {
        int count = 0;
        for (int i : a) {
            if (target == i) {
                count++;
            }
        }
        return count;
    }

    static int passCount(int[] score, int passLine) {
        int count = 0;
        for (int i : score) {
            if (i >= passLine) {
                count++;
            }
        }
        return count;
    }

    static double passRate(int[] score, int passLine) {
        return (double) passCount(score, passLine) / score.length;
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
        return (double) sum(a) / a.length;
    }
}
