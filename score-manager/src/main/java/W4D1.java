public class W4D1 {
    public static void main(String[] args) {
        //复习：①int[] a = {1,2,3} int[] b = a b[0] = 99 a[0] = 99
        //②int x = 5 传进方法里改为6，如果没有将方法改后的值赋给x,则x = 5
        System.out.println(isPrime(17));

        System.out.println(add(3,5));//调用int add
        System.out.println(add(3.5,5.5));//和(3,5.0)都调用double
        System.out.println(add(1,2,3));
        System.out.println(add(3,5.0));

        //int a = 10;                    // 基本数据类型
        //double b = 3.14;               // 基本数据类型
        //char c = 'A';                  // 基本数据类型
        //boolean d = true;              // 基本数据类型
        //int[] e = {1, 2, 3};           // 引用数据类型
        //String f = "hello";            // 引用数据类型，String不就是引用那一行的数据吗，是使用那一行的地址值。原型是String f = new String()两种写法，但表达含义不一样; String本身就是一个类
        //long g = 100L;                 // 基本数据类型

        /*原理 1（int[] b = a，改 b[0]）：
        int[] 是(引用数据)类型，变量里存的是(地址值)。
        b = a 时，复制的是(地址值)，所以两个变量(存的地址一样)。
        改 b[0] 等于改(地址值对应的空间里索引的真实数据)，所以 a[0] 会变。

        原理 2（int 传进方法）：
        int 是(基本数据)类型，变量里存的是(真实数据)。
        传进方法时，复制的是(这个值，放进被调用方法的栈帧)，方法里改的是(那份副本)。
        所以外面的变量(不变)。要让外面变，必须(用return + 赋值)。*/
    }

    static boolean isPrime(int n) {
        if (n < 2) {
            return false;
        } else {
            for (int i = 2; i < n; i++) {
                if (n % i == 0) {
                    return false;
                }
            }
        }
        return true;
    }

    static int add(int a,int b){
        return a + b;
    }

    static double add(double a,double b){
        return a + b;
    }

    static int add(int a,int b,int c){
        return a + b + c;
    }
}
