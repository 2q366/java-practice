import java.util.Scanner;

public class day9Lianxi {
    public static void main(String[] args){
        int shang = 600;
        Scanner sc = new Scanner(System.in);
        /*System.out.print("请输入你的钱：");
        int money = sc.nextInt();
        if (money > shang) {
            System.out.println("付款成功");
        }
        else {
            System.out.println("付款失败");
        }

        System.out.print("请录入票号：");
        int number = sc.nextInt();
        if (number >= 0 && number <= 100) {
            if (number % 2 == 0) {
                System.out.println("坐右边");
            } else {
                System.out.println("坐左边");
            }
        }

        System.out.print("小明的考试成绩：");
        int score = sc.nextInt();
        if (score >= 0 && score <= 100) {
            if (score >= 95 && score <= 100) {
                System.out.println("自行车");
            } else if (score >= 90 && score > 95) {
                System.out.println("游乐场");
            } else if (score >= 80 && score < 89) {
                System.out.println("变形金刚");
            } else {
                System.out.println("揍一顿");
            }
        }
        else {
            System.out.println("当前录入的成绩不合法")
            }
         */
            System.out.print("商品价格：");
            int mone = sc.nextInt();
            System.out.print("请输入你的会员：");
            int hui = sc.nextInt();
            if (hui == 1){
                System.out.print("需要支付的价格：" + (mone * 0.9));
            } else if (hui == 2) {
                System.out.print("需要支付的价格：" + (mone * 0.8));
            } else if (hui == 3) {
                System.out.print("需要支付的价格：" + (mone * 0.7));
            }else {
                System.out.print("需要支付的价格：" + mone);
            }
        }
    }

