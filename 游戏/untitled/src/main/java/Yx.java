import java.util.Random;
import java.util.Scanner;

abstract class Event{
    public abstract void event();
}

class Event1 extends Event{
    @Override
    public void event(){
        System.out.println("你遇到了一只怪，生命值-1");
    }
}

class Event2 extends Event{
    @Override
    public void event(){
        System.out.println("你找到了补给，生命值+1");
    }
}

class Event3 extends Event{
    @Override
    public void event(){
        System.out.println("这里什么都没有");
    }
}

public class Yx {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random ra = new Random();
        Event event;
        int health = 5;//血量设置5
        while (true) {
            if (health == 0){
                System.out.println("你死了");
                break;
            } else if (health >= 10) {
                System.out.println("恭喜通关！");
                break;
            }
            System.out.println("你选择那条路：");
            System.out.println("1.左边  2.中间  3.右边");
            System.out.print("你的选择是：");
            int choose = sc.nextInt();//暂时没用，给个交互键
            int random = ra.nextInt(3) + 1;
            if (random == 1){
                event = new  Event1();
                event.event();
                health--;
            } else if (random == 2) {
                event = new Event2();
                event.event();
                health++;
            }else {
                event = new Event3();
                event.event();
            }
            System.out.println("当前生命值：" + health);
            System.out.println("----------------------------------------------------");
        }
    }
}
