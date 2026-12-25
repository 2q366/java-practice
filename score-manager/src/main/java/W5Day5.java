class Phone {
    private String brand;
    private int price;
    private String color;

    public Phone() {

    }

    public Phone(String brand, int price, String color) {
        this.brand = brand;
        this.price = price;
        this.color = color;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }
}

class GirlFriend {
    private String name;
    private int age;
    private char gender;
    private String hobby;

    public GirlFriend() {

    }

    public GirlFriend(String name, int age, char gender, String hobby) {
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.hobby = hobby;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public char getGender() {
        return gender;
    }

    public void setGender(char gender) {
        this.gender = gender;
    }

    public String getHobby() {
        return hobby;
    }

    public void setHobby(String hobby) {
        this.hobby = hobby;
    }
}

public class W5Day5 {
    public static void main(String[] args) {
        //复习Car[] arr = new Car[3]; 执行完这一行后，数组里有0个 Car 对象，数组对象本身有1个。
        //Car c = new Car(); arr[0] = c; 现在 c 和 arr[0] 是指向同一个对象，执行 arr[0].setPrice(100); 后 c 的价格变成100。
        //求 3 辆车的平均价：sum 已经声明为 double，不要 * 1.0，如果 sum 是 int 要 * 1.0或(double)强转。
        //类名和「装多个对象的变量名」各用什么形式？类名是大驼峰命名且单数，变量名可以简写，且用小驼峰命名。
        //用增强 for 循环遍历对象数组时，想打出「第 2 辆车」可以设置一个count累加，每轮打印第 count 辆车再 count++；
        //自测：判断用boolean记住结果，因为找到了就直接输出就行，计数器声明在循环外，因为如果在循环里每一次循环开始时都要重新赋值
        Phone[] arr = new Phone[3];
        Phone p1 = new Phone("小米", 1999, "白色");
        Phone p2 = new Phone("华为", 4999, "蓝色");
        Phone p3 = new Phone("魅族", 3999, "红色");
        arr[0] = p1;
        arr[1] = p2;
        arr[2] = p3;
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            Phone phone = arr[i];
            sum = sum + phone.getPrice();
        }
        double avg = (double) sum / arr.length;
        System.out.printf("%.2f", avg);
        System.out.println();

        GirlFriend[] arr1 = new GirlFriend[4];
        GirlFriend gf1 = new GirlFriend("小诗诗", 18, '女', "吃零食");
        GirlFriend gf2 = new GirlFriend("小丹丹", 19, '女', "玩游戏");
        GirlFriend gf3 = new GirlFriend("小慧慧", 20, '女', "学习");
        GirlFriend gf4 = new GirlFriend("小莉莉", 21, '女', "睡觉");
        arr1[0] = gf1;
        arr1[1] = gf2;
        arr1[2] = gf3;
        arr1[3] = gf4;
        sum = 0;
        for (int i = 0; i < arr1.length; i++) {
            GirlFriend gf = arr1[i];
            sum += gf.getAge();
        }
        avg = (double) sum / arr1.length;
        int count = 0;
        for (int i = 0; i < arr1.length; i++) {
            GirlFriend gf = arr1[i];
            if (avg > gf.getAge()) {
                count++;
                System.out.println(gf.getName() + " " + gf.getAge() + " " + gf.getGender() + " " + gf.getHobby());
            }
        }
        System.out.println("这" + count + "个女孩的年龄比平均年龄低");
    }
}
