import java.util.Random;
import java.util.Scanner;

public class fuXian {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random ra = new Random();
        int health = 5;//血量设置5
        while (true) {
            if (health == 0) {
                System.out.println("你死了");
                break;
            } else if (health >= 10) {
                System.out.println("恭喜通关！");
                break;
            }
            health = event(health, sc, ra);
        }
    }

    static void event1() {
        System.out.println("你遇到了一只怪，生命值-1");
    }

    static void event2() {
        System.out.println("你找到了补给，生命值+1");
    }

    static void event3() {
        System.out.println("这里什么都没有");
    }

    static int event(int health, Scanner sc, Random ra) {
        System.out.println("你选择那条路：");
        System.out.println("1.左边  2.中间  3.右边");
        System.out.print("你的选择是：");
        int choose = sc.nextInt();//暂时没用，给个交互键
        int random = ra.nextInt(3) + 1;
        if (choose == 1) {
            event1();
            health = health - 1;
        } else if (choose == 2) {
            if (random == 1) {
                event1();
                health = health - 1;
            } else if (random == 2) {
                event2();
                health = health + 1;
            } else {
                event3();
            }
        } else {
            event2();
            health = health + 1;
        }
        System.out.println("当前生命值：" + health);
        System.out.println("----------------------------------------------------");
        return health;
    }
}
