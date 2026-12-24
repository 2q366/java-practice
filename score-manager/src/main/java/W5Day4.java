import java.util.Scanner;

class Goods {
    private String name;
    private String ID;
    private double price;
    private int count;

    public Goods() {

    }

    public Goods(String name, String ID, double price, int count) {
        this.name = name;
        this.ID = ID;
        this.price = price;
        this.count = count;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
    }
}

class Cars {
    Scanner sc = new Scanner(System.in);
    private String brand;
    private double price;
    private String color;

    public Cars() {

    }

    public Cars(String brand, double price, String color) {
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

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }
}

public class W5Day4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Goods[] arr = new Goods[3];
        Goods g1 = new Goods("华为P40", "001", 5999.0, 100);
        Goods g2 = new Goods("保温杯", "002", 227.0, 50);
        Goods g3 = new Goods("枸杞", "003", 12.7, 70);
        arr[0] = g1;
        arr[1] = g2;
        arr[2] = g3;
        print(arr);

        Cars[] arr2 = new Cars[3];
        for (int i = 0; i < arr2.length; i++) {
            Cars c = new Cars();
            System.out.println("请输入第" + (i + 1) + "个品牌：");
            String brand = sc.next();
            c.setBrand(brand);
            System.out.println("请输入第" + (i + 1) + "个价格：");
            double price = sc.nextDouble();
            c.setPrice(price);
            System.out.println("请输入第" + (i + 1) + "个颜色：");
            String color = sc.next();
            c.setColor(color);
            arr2[i] = c;
        }
        for (Cars i : arr2) {
            System.out.println("第一辆车：" + i.getBrand() + " " + i.getPrice() + " " + i.getColor() + " ");
        }
        // 复习 Q1：new Car[3] 只创建数组对象，3 个元素都是 null，Car 对象 0 个；每 new Car() 才建 1 个。
        // 复习 Q2：r1.attack(r2) 时 this 是 r1；参数 role 接收 r2 的地址值副本（Java 只有值传递），role 和 r2 指向同一个对象，所以改 role 的血量 main 里的 r2 也变。
        // 自测 1：数组对象 1 个，Car 对象 0 个（3 个元素为 null）。
        // 自测 2：arr[0] 存第 1 个 Car 对象的引用（地址值）；c 和 arr[i] 指向同一个对象；每轮 new Car() 建 1 个，3 轮共 3 个。
        // 自测 3：sum 是 double，sum / arr.length 本来就是 double 除法，*1.0 可留可不留；只有 sum 是 int 时才需要 *1.0 或 (double) sum，否则会做整数除法。
    }

    static void print(Goods[] arr) {
        double sum = 0;
        for (Goods i : arr) {
            sum += i.getPrice();
            System.out.println(i.getID() + " " + i.getName() + " " + i.getPrice() + " " + i.getCount());
        }
        System.out.printf("平均价格为：%.2f", (sum / arr.length));
        System.out.println();
    }
}
