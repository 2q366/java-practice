import java.util.Scanner;

public class Day7 {
    public static void main(String[] args){
        //一：
        //问题1：因为三个数两两相比每个都比一遍要3次，2次可能比不完，有些情况两次够了，4次一定比多了
        //问题2：a和b比完后，能保证大的在第二位，大的能和第三位比，第二位比第三位大的话再交换，这样无论谁大，第三位就是最大的，如果第二位比第三位小，那么只要比两次
        //问题3：三次比完，每个数都相当于移动过了位置，中间那次a和c比实际是一开始的b和c比，可以用数学来说就是ab比，ac比，bc比，三个按顺序比，只是Java里的abc会变化

        //二：
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入三个数字：");
        int number1 = sc.nextInt();
        int number2 = sc.nextInt();
        int number3 = sc.nextInt();
        int number;
        if (number1 > number2){
            number = number2;
            number2 = number1;
            number1 = number;
        }
        if (number2 > number3){
            number = number3;
            number3 = number2;
            number2 = number;
        }
        if (number1 > number2){
            number = number2;
            number2 = number1;
            number1 = number;
        }
        System.out.println(number1 + " " + number2 + " " + number3);
    }
}
