import java.util.Scanner;

public class day10Lianxi {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("请输入你的选择：");
        int number = sc.nextInt();
        switch (number) {
            case  1 -> System.out.println("机票查询");
            case  2 -> System.out.println("机票预定");
            case  3 -> System.out.println("机票改签");
            //case  4 -> System.out.println("退出服务");
            default -> System.out.println("退出服务");
        }

        /*String noodles = sc.next();
        switch (noodles){
            case "武汉热干面":
                System.out.println("吃武汉热干面");
                break;
            case "北京杂酱面":
                System.out.println("吃北京杂酱面");
                break;
            case  "陕西油泼面":
                System.out.println("吃陕西油泼面");
                break;
            case  "兰州拉面":
                System.out.println("吃兰州拉面");
                break;
            default:
                System.out.println("吃方便面");
                break;
        }*/

        /*System.out.print("请录入星期：");
        String week = sc.next();
        switch (week){
            case "星期一":
                //System.out.println("跑步");
                //break;
            case "星期二":
                //System.out.println("游泳");
                //break;
            case  "星期三":
                //System.out.println("慢走");
                //break;
            case  "星期四":
                //System.out.println("动感单车");
                //break;
            case  "星期五":
                System.out.println("工作日");
                break;
            case  "星期六":
                //System.out.println("爬山");
                //break;
            case  "星期天":
                System.out.println("休息日");
                break;
            default:
                System.out.println("没有这个星期");
                break;
        }*/
    }
}
