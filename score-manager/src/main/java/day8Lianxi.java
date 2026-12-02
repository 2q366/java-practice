import java.util.Scanner;

public class day8Lianxi {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        /*int a = sc.nextInt();
        int a1 = sc.nextInt();
        System.out.println(a > a1 ? a : a1);*/

        /*System.out.print("请输入第一只老虎的体重：");
        double tiger1 = sc.nextDouble();
        System.out.print("请输入第二只老虎的体重：");
        double tiger2 = sc.nextDouble();
        System.out.println(tiger1 == tiger2 ? "相同" : "不同");*/

        /*int h1 = 150,h2 = 165,h3 = 210;
        if (h1 > h2) System.out.println(h1 > h3 ? h1 : h2);
        else System.out.println(h2 > h3 ? h2 : h3);

        System.out.print("请输入你的酒量：");
        int wine = sc.nextInt();
        if (wine > 2) System.out.println("你过关！");
        else System.out.println("该罚！");*/

        //System.out.print("请输入小明的名次：");
        //int number = sc.nextInt();
        //if (number == 1) System.out.println("小红成为了小明的女朋友");

        boolean green = true;
        boolean yellow = false;
        boolean red = false;
        if (green) {
            System.out.println("前行");
        } else if (yellow) {
            System.out.println("减速");
        } else if (red) {
            System.out.println("停止");
        }

    }
}
