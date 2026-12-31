import java.util.Scanner;
//计组：
//1.第一台电子数字计算机叫ENIAC，1946年，宾夕法尼亚大学。
//2.错，改正：「冯·诺依曼机中，I/O 设备与存储器之间的数据传送通过运算器完成。」
//Java：
//用 API 文档查一个类，先看在哪包和适用JDK版本，构造方法在Constructor Summary；
//String s = "abc"; 和 String s2 = new String("abc"); 的内容一样，它们指向的都堆内存，在堆内存中的地址不一样(或者说一个在堆内存，一个在串池)
//new String(char[] chs) 这个构造方法先通过new在堆内存中开辟一个空间，再把chs里的值赋进去
//自测：
//1.String s1 = "abc"; String s2 = new String("abc"); 问 s1 == s2 是false，s1.equals(s2) 是true；因为第一个比的是地址值，两个地址值不一样，第二个比的是内容
//2.比较字符串内容应该用equals，== 对引用类型比的是地址值；
//3.用户登录练习里 3 次机会用完后程序怎么结束？程序应该直接就结束了，因为这里循环上限就是3次。

public class W5Day11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] str1 = {"admin","123456"};
        String[] str2 = {"zhangsan","abc123"};
        for (int i = 0;i < 3;i++) {
            System.out.println("请输入用户名：");
            String username = sc.next();
            System.out.println("请输入密码：");
            String password = sc.next();
            if ((str1[0].equals(username) && str1[1].equals(password)) || (str2[0].equals(username) && str2[1].equals(password))){
                System.out.println("登录成功");
                break;
            }else {
                if (i == 2) {
                    System.out.println("登录失败，请稍后再试");
                }else {
                    System.out.println("用户名或密码错误，还剩" + (2 - i) + "次机会");
                }
            }
        }


        //这段是上课跟敲的
        /*String rightUsername = "zhangsan";
        String rightPassword = "1234567";
        for (int i = 0; i < 3; i++) {
            System.out.println("请输入用户名：");
            String username = sc.next();
            System.out.println("请输入密码：");
            String password = sc.next();
            if (username.equals(rightUsername) && password.equals(rightPassword)) {
                System.out.println("登录成功");
                break;
            } else {
                if (i == 2){
                    System.out.println("账户" + username +"已锁定，请联系10086");
                }else {
                    System.out.println("登录失败，用户名或密码有误，还剩" + (2 - i) + "次机会");
                }
            }
        }*/
    }
}
