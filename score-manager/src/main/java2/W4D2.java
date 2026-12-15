import java.util.Scanner;

public class W4D2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] arr = {11,22,33,44,55};
        printArr(arr);

        int[] arr1 = {1,523,612,6,3,42,4};
        System.out.println("最大值：" + maxArr(arr1));

        int[] arr3 = {1,2,3,4,5,6};
        System.out.println(containsArr(arr3,sc));
        sc.close();
    }

    static void printArr(int[] a){
        System.out.print("[");
        for (int i = 0;i < a.length;i++){
            if (i == a.length - 1) {
                System.out.print(a[i]);
            }else {
                System.out.print(a[i] + ",");
            }
        }
        System.out.println("]");
    }

    static int maxArr(int[] a){
        int max = a[0];
        for (int i : a){
            if (max < i){
                max = i;
            }
        }
        return max;
    }

    static boolean containsArr(int[] a,Scanner sc){
        System.out.print("请输入你猜的数字：");
        int number = sc.nextInt();
        boolean temp = false;
        for (int i : a){
            if (number == i){
                temp = true;
            }
        }
        return temp;
    }
}
