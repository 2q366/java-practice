class Phone{
    int money;
    String brand;
    public void call(){
        System.out.println("打电话");
    }
    public void playGame(){
        System.out.println("打游戏");
    }
}

class GirlFriend{
    int age;
    String name;
    double height;
    public void jie(){
        System.out.println("逛街");
    }
    public void playGame(){
        System.out.println("打游戏");
    }
    public void eat(){
        System.out.println("吃饭");
    }
}
public class W4Day4 {
    public static void main(String[] args) {
        GirlFriend girlFriend = new GirlFriend();
        girlFriend.age = 18;
        girlFriend.name = "源源";
        girlFriend.height = 100.1;
        System.out.println(girlFriend.age);
        System.out.println(girlFriend.name);
        System.out.println(girlFriend.height);
        girlFriend.eat();
        girlFriend.jie();
        girlFriend.playGame();
        GirlFriend girlFriend2 = new GirlFriend();
        girlFriend2.age = 19;
        girlFriend2.name = "晨晨";
        girlFriend2.height = 98;
        System.out.println(girlFriend2.age);
        System.out.println(girlFriend2.name);
        System.out.println(girlFriend2.height);
        girlFriend2.eat();
        girlFriend2.jie();
        girlFriend2.playGame();

        Phone p = new Phone();
        p.money = 2000;
        p.brand = "小米";
        System.out.println(p.money);
        System.out.println(p.brand);
        p.call();
        p.playGame();
        Phone p2 = new Phone();
        p2.money = 20000;
        p2.brand = "苹果";
        System.out.println(p2.money);
        System.out.println(p2.brand);
        p2.call();
        p2.playGame();
    }
}
