/*class Phone {
    String brand;
    double price;
    String color;

    public void call() {
        System.out.println(brand + " 正在打电话");
    }

    public void sendMessage(String text) {
        System.out.println(brand + "发送：" + text);
    }
}

class Student {
    String name;
    int age;
    double score;

    public void study() {
        System.out.println(name + " 今年 " + age + " 岁，正在学习");
    }

    public String report() {
        return name + "的成绩是" + score;
    }
}

public class W4Day4 {
    public static void main(String[] args) {
        //复习1.java的唯一传参方式是值传递(看了一眼，后面的那句话记得)基本类型复制「值」，引用类型复制「地址值」
        //复习2:
        int[] a = {1, 2, 3, 4, 5, 6, 7, 8, 9, 0};
        int[] a1 = copyOfRange(a, 1, 4);
        int[] a2 = copyOfRange(a, 9, 9);
        int[] a3 = copyOfRange(a, 9, 4);
        printArr(a1);
        printArr(a2);
        printArr(a3);

        //新题1：
        Phone p1 = new Phone();
        p1.brand = "华为";
        p1.price = 3999;
        p1.color = "黑";
        Phone p2 = new Phone();
        p2.brand = "小米";
        p2.price = 2999;
        p2.color = "白";
        p1.call();
        p1.sendMessage("你好");
        p2.call();
        p2.sendMessage("我不好");
        System.out.println(p1.brand + " " + p1.price + " " + p1.color);
        System.out.println(p2.brand + " " + p2.price + " " + p2.color);
        p1.price = 1;
        System.out.println(p1.price);
        System.out.println(p2.price);

        //新题2：
        Student s1 = new Student();
        s1.name = "小美";
        s1.age = 18;
        s1.score = 88.8;
        Student s2 = new Student();
        s2.name = "小明";
        s2.age = 18;
        s2.score = 88;
        s1.study();
        s2.study();
        System.out.println(s1.report());
        System.out.println(s2.report());
        s1.score = 100;
        System.out.println(s1.score);
        System.out.println(s2.score);

        //新题3:
        //1.在java中，必须先设计类，才能获得对象。类是模板，对象是new出来的具体个体，一个类可以创建多个对象
        //2.成员变量写在类里，成员变量是 “修饰符 数据类型 变量名;”一般不在类里赋值，成员方法“修饰符 返回类型 方法名(){方法体}”
        //调用成员变量：对象.变量名(赋值或读取)  调用成员方法：对象.方法名()；
        //3.创建了多个对象，数据是各存各的
    }

    static int[] copyOfRange(int[] a, int from, int to) {
        int count = 0;
        if (from > to) {
            return new int[0];
        }
        int[] newA = new int[to - from];
        for (int i = from; i < to; i++) {
            newA[count] = a[i];
            count++;
        }
        return newA;
    }

    static void printArr(int[] a) {
        for (int i : a) {
            System.out.print(i + " ");
        }
        System.out.println();
    }
}*/
