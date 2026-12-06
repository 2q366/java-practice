import java.util.Scanner;

public class w2YanShou {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("请输入你的分数：");
        int score = sc.nextInt();
        if (score < 0 || score > 100){
            System.out.println("分数不合法");
        } else if (score >= 90) {
            System.out.println("A");
        } else if (score >= 80) {
            System.out.println("B");
        } else if (score >= 60) {
            System.out.println("C");
        } else {
            System.out.println("D");
        }
    }
}
