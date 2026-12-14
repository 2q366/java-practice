import java.util.Scanner;

public class day18LianXi {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        getNum(sc);
        getLength(8, 4);
        getArea(2);
        double sum1 = getSum(10,20,30);
        double sum2 = getSum(29,84,19);
        double sum3 = getSum(28,65,24);
        double sum4 = getSum(93,42,53);
        double sum = sum1 + sum2 + sum3 + sum4;
        System.out.println(sum);
        double area1 = maxArea(8,4);
        double area2 = maxArea(4,8);
        if (area1 > area2){
            System.out.println("第一个面积大");
        }else if (area1 < area2){
            System.out.println("第二个面积大");
        }else {
            System.out.println("一样大");
        }
    }

    public static double maxArea(double h,double s){
        return h * s;
    }

    public static  double getSum(double num1,double num2,double num3){
        return num1 + num2 + num3;
    }

    public static void getNum(Scanner sc) {
        int num1 = sc.nextInt();
        int num2 = sc.nextInt();
        int result = num1 + num2;
        System.out.println(result);
    }

    public static void getLength(int h, int s) {
        int result = (h + s) * 2;
        System.out.println(result);
    }

    public static void getArea(double r) {
        double result = r * r * 3.14;
        System.out.println(result);
    }

}
