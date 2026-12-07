import java.util.Scanner;

public class day15LianXi {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int[] arr1 = {1,2,3,4,5};
        int sum = 0;
        for (int i = 0; i < arr1.length; i++) {
            System.out.print(arr1[i] + " ");
            sum = sum + arr1[i];
        }
        System.out.println();
        System.out.println(sum);

        int[] arr2 = {1,2,3,4,5,6,7,8,9,10};
        int count1 = 0;
        for (int i = 0; i < arr2.length; i++) {
            if (arr2[i] % 3 == 0){
                count1++;
            }
        }
        System.out.println(count1);

        int[] arr3 = {1,2,3,4,5,6,7,8,9,10};
        for (int i = 0; i < arr3.length; i++) {
            if (arr3[i] % 2 != 0){
                arr3[i] = arr3[i] * 2;
                System.out.print(arr3[i] + " ");
            }else {
                arr3[i] = arr3[i] / 2;
                System.out.print(arr3[i] + " ");
            }
        }

        /*//int[] arr = new int[]{15,16,17,18,19};
        int[] arr = {15,16,17,18,19};
        //String[] name = new String[]{"张三","李四","王五","陈一","小明"};
        String[] name = {"张三","李四","王五","陈一","小明"};
        //double[] height = new double[]{1.71,1.53,1.64,1.77,1.83};
        double[] height = {1.71,1.53,1.64,1.77,1.83};

        System.out.println(arr);

        for (int i = 0; i <= 4; i++) {
            System.out.print(name[i] + " ");
        }
        System.out.println();

        for (int i : arr){
            System.out.print(i + " ");
        }
        System.out.println();

        for (int i = 0; i <= 4; i++) {
            System.out.print("请输入第" + (i + 1) + "个数：");
            arr[i] = sc.nextInt();
        }
        System.out.println();

        for (int i : arr){
            System.out.print(i + " ");
        }
        System.out.println();

        int count = 0;
        while (true){
            System.out.print(arr[count] + " ");
            count++;
            if (count >= 5){
                break;
            }
        }

        for (int i = 0; i < arr.length; i++) {
            
        }*/
    }
}
