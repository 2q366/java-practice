import java.util.Random;
import java.util.Scanner;

public class wuLiao {
    public static void main(String[] args) {
        Random r = new Random();
        Scanner sc = new Scanner(System.in);
        System.out.println("我们来玩一个猜数字的小游戏吧，一共有15次机会，猜1-1000的随机数！");
        while (true) {
            game(sc, r);
            System.out.println("还要再玩一次吗？ 1.再来一次 2.不来了");
            int a = sc.nextInt();
            if (a != 1){
                if (a != 2){
                    System.out.print("你选错了哦，不过还是  ");
                }
                System.out.println("欢迎下次再来！");
                break;
            }
        }
    }

    public static void game(Scanner sc, Random r) {
        int random = r.nextInt(1000) + 1;
        //System.out.println(random); //测试用的
        int count = 0;
        while (true) {
            if (count >= 15) {
                System.out.println("不用猜了，笨蛋，正确答案是" + random);
                break;
            }
            count++;
            System.out.print("请输入你猜的数：");
            int number = sc.nextInt();
            if (number > random) {
                System.out.println("猜大了");
            } else if (number < random) {
                System.out.println("猜小了");
            } else {
                System.out.println("恭喜你，猜对了！一共猜了" + count + "次");
                if (count == 1) {
                    System.out.println("虽然但是，你是不是作弊了");
                }
                break;
            }
        }
    }
}