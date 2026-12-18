public class W4Day3 {
    public static void main(String[] args) {
        //Java的传参方式是复制值，方法返回应该都用return
        int[] a = {84,98,29,54,55};
        System.out.println(printArr(a));

        int[] b = {1,2,3,4,5,6,7,8,9};
        int[] b1 = copyOfRange(b,6,9);
        int[] b2 = copyOfRange(b,9,9);
        int[] b3 = copyOfRange(b,0,9);
        int[] b4 = copyOfRange(b,9,4);
        printlnArr(b1);
        printlnArr(b2);
        printlnArr(b3);
        printlnArr(b4);

        int[] c = {5,12,3,8,20};
        int[] c1 = selectGreater(c,7);
        printlnArr(c1);

        //1.java只有一种传参方式是值传递，基本类型复制真实值，引用类型复制地址值
        //2.方法重载看传入参数的类型或数量，只改返回值类型不算
        //3.打印是直接把值打印出来，一次性的，返回的值可用通过赋值重复使用，String的方法应该将要返回的字符串在方法里相加再通过return补齐需要的符号
    }

    static String printArr(int[] a){
        String string = "";
        for (int i = 0;i < a.length;i++){
            if (i == a.length - 1){
                string = string + a[i];
            }else {
                string = string + a[i] + ", ";
            }
        }
        return "[" + string + "]";
    }

    static int[] copyOfRange(int[] a,int from,int to){
        if (to - from < 0){
            return new int[0];
        }
        int[] a1 = new int[to - from];
        int count = 0;
        for (int i = from; i < to; i++) {
            a1[count] = a[i];
            count++;
        }
        return a1;
    }

    static int[] selectGreater(int[] arr,int n){
        int count = 0;
        for (int i : arr) {
            if (i > n){
                count++;
            }
        }
        int[] newArr = new int[count];
        int temp = 0;
        for (int i = 0;i < arr.length;i++) {
            if (arr[i] > n){
                newArr[temp] = arr[i];
                temp++;
            }
        }
        return newArr;
    }

    static void printlnArr(int[] a){
        for (int i : a){
            System.out.print(i + " ");
        }
        System.out.println();
    }
}
