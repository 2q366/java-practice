/*class Student {
    private String name;
    private int age;
    private double score;

    public Student() {

    }

    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setAge(int age) {
        if (age >= 0 && age <= 150) {
            this.age = age;
        } else {
            System.out.println("非法年龄");
        }
    }

    public int getAge() {
        return age;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public double getScore() {
        return score;
    }
}

class Book {
    private String title;
    private double price;

    public Book() {

    }

    public Book(String title, double price) {
        this.title = title;
        this.price = price;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public double getPrice() {
        return price;
    }
}

public class W4Day6 {
    public static void main(String[] args) {
        //复习1：用private修饰，提供get/set方法，在set里做校验。private 是用来防止数据被改成非法值，不只是“变成私有变量”。this代表当前对象，setAge必须写是因为不写this就是自己给自己赋值，都不写就没法接收值
        //复习2：
        Student s1 = new Student();
        s1.setAge(18);
        System.out.println(s1.getAge());
        s1.setAge(-1);
        s1.setAge(999);
        System.out.println(s1.getAge());

        //新题1：
        Student s2 = new Student();//删掉无参构造就用不了了，因为自己写了构造，系统默认的无参构造就没了
        s2.setName("小美");
        s2.setAge(18);
        Student s3 = new Student("小明", 20);
        System.out.println(s2.getName() + s2.getAge());//其中必须有一个字符串类型的数据才能怎么写，如果要打印两个数字中间要加""
        System.out.println(s3.getName() + s3.getAge());
        s3.setAge(999);
        System.out.println(s3.getAge());

        //新题2：
        Book b1 = new Book();
        b1.setTitle("Java入门");
        b1.setPrice(59.0);
        Book b2 = new Book("算法",88.0);
        System.out.println(b1.getTitle() + b1.getPrice());
        System.out.println(b2.getTitle() + b2.getPrice());

        //新题3：
        //1.方法名和类名要完全一样；没有返回值类型；没有具体返回值。new 对象时由 JVM 自动调用。
        //2.因为自己写了带参构造后，系统自带的无参构造就没了
        //3.类名要见名知意；成员变量要用private修饰；至少提供两个构造方法，无参/全参；提供每一个成员变量的get/set方法，有其他方法也要补充
    }
}*/
