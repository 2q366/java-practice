class Pig{
    String name;
    double weight;
    public void eat(){
        weight += 1;
    }
}
public class W5Day1 {
    public static void main(String[] args) {
        //1.this是当前对象，this.name是成员变量
        //2.方法名=类名；不允许有数据类型；不允许return。在new的时候由虚拟机执行

        Pig p1 = new Pig();
        p1.name = "佩奇";
        p1.weight = 50;
        p1.eat();
        System.out.println(p1.name);//佩奇
        System.out.println(p1.weight);//51.0
        Pig p2 = new Pig();
        p2.name = "乔治";
        p2.weight = 20;
        p2.eat();
        System.out.println(p1.weight);//51.0
        System.out.println(p2.weight);//21.0
        Pig p3 = new Pig();
        p3.name = "猪妈妈";
        p3.weight = 30;
        Pig p4 = p3;
        p4.weight = 100;//p3会变是因为两个对象是同一个地址值
        System.out.println(p3.name + " " + p3.weight + " " + p4.weight);//猪妈妈 100.0 100.0

        int a = 10;
        change(a);
        System.out.println(a);          // 猜：10

        int[] b = {1, 2, 3};
        changeArr(b);
        System.out.println(b[0]);       // 猜：1 错了，是100

        int[] c = {1, 2, 3};
        changeArr2(c);
        System.out.println(c[0]);       // 猜：1 changeArr2(c) 里 arr = new int[]{...} 让 arr 指向了新数组，实参 c 仍指向原数组，所以 c 不变。

        //只有一个对象，s1和s2两个引用指向同一个堆空间
        //Java里方法传参基本数据类型传的是真实值，引用数据类型传的是地址值，change(a)改不了外面是因为方法里拿到的是副本；改副本影响不了基本类型的外部变量，但通过地址副本改数组内容会影响原数组，而changeArr(b)传入的是地址值，方法里改动是对堆内空间改动，所以b[0]会变，而c不会变是因为c的地址值和地址值对应索引的值没有改变
    }
    public static void change(int x) {
        x = 100;
    }

    public static void changeArr(int[] arr) {
        arr[0] = 100;
    }

    public static void changeArr2(int[] arr) {
        arr = new int[]{9, 9, 9};
    }
}
