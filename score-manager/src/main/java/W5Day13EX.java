import java.util.Scanner;

public class W5Day13EX {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int money;
        while (true) {
            System.out.println("请输入一个金额：");
            money = sc.nextInt();
            if (money >= 0 && money <= 9999) {
                break;
            } else {
                System.out.println("金额不合法");
            }
        }
        String moneyString = "";
        while (true) {
            int ge = money % 10;
            moneyString = getMoneyString(ge) + moneyString;
            money = money / 10;
            if (money == 0) {
                break;
            }
        }
        String[] str = {"仟", "佰", "拾", "元" };
        int count = 4 - moneyString.length();
        for (int i = 0; i < count; i++) {
            moneyString = "零" + moneyString;
        }
        String d = "";
        for (int i = 0; i < str.length; i++) {
            char c = moneyString.charAt(i);
            d = d + c + str[i];
        }
        System.out.println(d);
    }

    static String getMoneyString(int number) {
        String[] arr = {"零", "壹", "贰", "叁", "肆", "伍", "陆", "柒", "捌", "玖" };
        return arr[number];
    }
}
//自测：
//1.取一个整数的个位用%(取余)，去掉个位用/(整除)
//2.moneyStr = capitalNumber + moneyStr 往前拼是因为取ge是是从后取，把新的字放到ge的前面就是正确拼接，如果写成 moneyStr = moneyStr + capitalNumber 会是金额的倒过来的数。
//3. 4 位金额里，不足 4 位时用计数法循环补零，计数多少补几个零，是4位就不补，补到 4 位是因为要满足题意，并且不足四位且不补的话单位数组的长度大于字符串的长度，运行会报错。