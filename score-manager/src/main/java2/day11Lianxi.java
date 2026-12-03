import java.util.Scanner;

public class day11Lianxi {
    public static void main(String[] args) {
        int sum = 0;
        for (int i = 1; i <= 5; i++) {
            sum = sum + i;
        }
        System.out.println(sum);

        int sum1 = 0;
        for (int i = 1; i <= 100; i++) {
            if (i % 2 == 0) {
                sum1 = sum1 + i;
            }
        }
        System.out.println(sum1);

        Scanner sc = new Scanner(System.in);
        int count = 0;
        System.out.print("请输入第一个整数：");
        int a = sc.nextInt();
        System.out.print("请输入第二个整数：");
        int b = sc.nextInt();
        if (a < b) {
            System.out.print("这个范围里能被3和5同时整除的数有：");
            for (int i = a; i <= b; i++) {
                if (i % (3 * 5) == 0) {
                    count++;
                    System.out.print(i + " ");
                }
            }
            System.out.println();
            System.out.println("这个范围里能被3和5同时整除的数有" + count + "个");
        } else {
            System.out.print("这个范围里能被3和5同时整除的数有：");
            for (int i = b; i <= a; i++) {
                if (i % (3 * 5) == 0) {
                    count++;
                    System.out.print(i + " ");
                }
            }
            System.out.println();
            System.out.println("这个范围里能被3和5同时整除的数有" + count + "个");
        }
    }
}
