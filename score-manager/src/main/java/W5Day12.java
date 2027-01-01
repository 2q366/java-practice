import java.util.Scanner;

public class W5Day12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一个字符串：");
        String s = sc.next();
        String s2 = reverser(s);
        System.out.println("反转后：" + s2);
        System.out.println(s.equals(s2) ? "是回文" : "不是回文");


        /*System.out.println("请输入一个字符串：");
        String str = sc.next();
        System.out.println(reverser(str));*/
        /*int[] a = {1, 2, 3};
        String str = arrToString(a);
        System.out.println(str);*/
        /*System.out.println("请输入一个字符串：");
        String str = sc.next();
        int bigCount = 0;
        int smallCount = 0;
        int numberCount = 0;
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if (c >= 'a' && c <= 'z'){
                smallCount++;
            }else if (c >= 'A' && c <= 'Z'){
                bigCount++;
            } else if (c >= '0' && c <= '9') {
                numberCount++;
            }
        }
        System.out.println("小写字母有" + smallCount + "个");
        System.out.println("大写字母有" + bigCount + "个");
        System.out.println("数字字母有" + numberCount + "个");*/
        /*String str = sc.next();
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            System.out.println(c);
        }*/
        //自测：
        //1.取字符串第 i 个字符用charAt，取字符串长度用length；
        //2.反转字符串的循环，从 length() - 1 开始是为了从后往前取字符拼到结果串；如果从 0 开始打印的和原来一样；
        //3.判断 "12321" 和它的反转串内容是否相同，用equals，== 不行，== 对引用类型比的是地址值。s 是键盘输入的字符串对象，s2 是 reverser 里拼出来的新字符串对象——内容相同但不是同一个对象。
    }

    static String reverser(String a){
        String result = "";
        for (int i = a.length() - 1; i >= 0; i--) {
            char c = a.charAt(i);
            result = result + c;
        }
        return result;
    }

    static String arrToString(int[] arr) {
        String str = "[";
        if (arr == null) {
            return "";
        }
        if (arr.length == 0) {
            return "[]";
        }
        for (int i = 0; i < arr.length; i++) {
            if (i < arr.length - 1) {
                str = str + arr[i] + ", ";
            } else {
                str = str + arr[i];
            }
        }

        return str + "]";
    }
}
