/*class Person {
    String name;
    int age;

    public void show() {
        System.out.println(this.name + " " + this.age);
        System.out.println("show 里的 this = " + this);
    }
}
class Student {
    String name = "成员张三";
    int age = 18;

    public void study(String name) {
        int age = 99;
        System.out.println("局部 name = " + name);
        System.out.println("成员 name = " + this.name);
        System.out.println("局部 age = " + age);
        System.out.println("成员 age = " + this.age);
    }

    public void show() {
        System.out.println("成员：" + name + " " + age);
    }
}
public class W5Day2 {
    public static void main(String[] args) {
        //1.Student s2 = s1后是一个对象，因为指向的是同一个地址值
        //2.java方法传参基本数据类型传的是复制值，引用数据类型传的是地址值的副本；因为是在方法里新给了个地址值，但没有改变方法外的地址值。

        Person p1 = new Person();
        p1.name = "张三";
        p1.age = 18;
        p1.show();//张三 18；地址值
        System.out.println("main 里的 p1 = " + p1);//地址值，this存储的是当前对象的地址值

        Person p2 = new Person();
        p2.name = "李四";
        p2.age = 20;
        p2.show();//李四 20；地址值
        System.out.println("main 里的 p2 = " + p2);//地址值

        Student s = new Student();
        s.study("参数李四");//参数李四 成员张三 99 18；直接写name是局部变量
        s.show();//成员张三 18；想访问成员变量加this，或在方法里不定义新的同名变量直接调用成员变量就行

        //1.//1.this 是关键字，存的是调用它的对象（调用者对象）的地址值；p1.show() 里的 this 是 p1；this.name 才是成员变量。
        //2.位置：成员变量是在类中方法外，局部变量是在方法内；作用域：成员变量作用于类里，局部变量作用于方法里；初始化值：成员变量有对应数据类型的默认初始化值，可以直接调用，而局部变量没有，必须赋值才能使用；内存：成员变量存储于堆内存中，局部变量存储于栈内存中
        //3。this 指向当前对象，this.name 访问当前对象的成员变量。
    }
}*/
