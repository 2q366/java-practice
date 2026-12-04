import java.util.Scanner;

public class day14LianXi {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double hou = 0.1;
        int a1 = 0;
        while (hou <= 8844430) {
            hou *= 2;
            a1++;
        }
        System.out.println(a1);

        System.out.print("请输入一个整数：");
        int number = sc.nextInt();
        int temp = number;
        int num = 0;
        while (number != 0) {
            int ge = number % 10;
            number = number / 10;
            num = num * 10 + ge;
        }
        System.out.println(num);
        System.out.println(num == temp);

        System.out.print("请输入被除数：");
        int number1 = sc.nextInt();
        System.out.print("请输入除数：");
        int number2 = sc.nextInt();
        int num1 = 0;
        if (number1 > 0 && number2 > 0) {
            while (number1 >= number2) {
                number1 = number1 - number2;
                num1++;
            }
            System.out.println("商是：" + num1 + " 余数是：" + number1);
        }else {
            System.out.println("输入错误，请重新输入");
        }
    }
}
