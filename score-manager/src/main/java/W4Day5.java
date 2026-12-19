/*class Student {
    String name;
    int age;
    double score;

    public void study() {
        System.out.println("学生正在学习");
    }

    public String report() {
        return age + " 岁的 " + name + " 考了 " + score + " 分";
    }
}

class Student1 {
    private String name;

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    private int age;

    public void setAge(int age) {
        if (age >= 0 && age <= 150) {
            this.age = age;
        } else {
            System.out.println("年龄不合法");
        }
    }

    public int getAge() {
        return age;
    }

    private double score;

    public void setScore(double score) {
        this.score = score;
    }

    public double getScore() {
        return score;
    }
}

class Person {
    private String name;

    public void setName(String name) {
        this.name = name;
    }

    private int age;

    public void setAge(int age) {
        this.age = age;
    }
    public void test(){
        String name = "局部名字";
        System.out.println(name);
        System.out.println(this.name);
        int age = 18;
        System.out.println("局部年龄：" + age);
        System.out.println("真实年龄：" + this.age);
    }

}

public class W4Day5 {
    public static void main(String[] args) {
        //复习1：类名 对象名 = new 类名(); 对象名.成员变量 = 值; 对象名.方法名();  改一个属性另一个不会跟着变，因为两个对象是独立的
        //复习2：
        Student s1 = new Student();
        s1.score = 88;
        s1.study();
        Student s2 = new Student();
        s2.score = 99;
        s2.name = "小明";
        s2.age = 18;
        System.out.println(s2.report());
        s1.score = 98;
        System.out.println(s2.score);

        //新题1：
        Student1 s3 = new Student1();
        s3.setName("小美");
        s3.setAge(18);
        s3.setScore(88.5);
        System.out.println(s3.getName());
        System.out.println(s3.getAge());
        System.out.println(s3.getScore());
        s3.setAge(-5);
        s3.setAge(999);
        System.out.println(s3.getAge());
        //s3.age = 999;

        //新题2：
        Person p1 = new Person();
        p1.setName("张三");
        p1.setAge(20);
        p1.test();
        Person p2 = new Person();
        p2.setName("李四");
        p2.setAge(21);
        p2.test();

        //新题3：
        //1.成员变量加private，提供set/get，在set中做校验。用private是为了防止外部把数据改成非法值
        //2.在方法里直接用听局部变量的，想要用成员变量得加this.
        //3.this代表当前对象，因为写age = age的话相当于自己给自己赋值，没有意义，不写的话外面的值传不到里面来
    }
}*/
