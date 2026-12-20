public class W4Day7 {
    public static void main(String[] args) {
        int[][] arr = new int[][]{{11, 22}, {33, 44}};
        int[][] arr1 = {{44, 55}, {66, 77}};
        System.out.println(arr[0][0]);
        printArr1(arr[0]);
        printArr(arr1);

        int[][] arr2 = new int[3][5];
        arr2[0][0] = 10;
        printArr(arr2);

        int[][] arr3 = {{22, 66, 44}, {77, 33, 88}, {25, 45, 65}, {11, 66, 99}};
        System.out.println(sumArr(arr3[0]));
        System.out.println(sumArr(arr3[1]));
        System.out.println(sumArr(arr3[2]));
        System.out.println(sumArr(arr3[3]));
        System.out.println(sumArr1(arr3));
    }

    static int sumArr(int[] a) {
        int sum = 0;
        for (int i : a) {
            sum = sum + i;
        }
        return sum;
    }

    static int sumArr1(int[][] a) {
        int sum = 0;
        for (int[] i : a) {
            for (int j : i) {
                sum = sum + j;
            }
        }
        return sum;
    }

    static void printArr(int[][] a) {
        for (int[] i : a) {
            for (int j : i) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
        System.out.println();
    }

    static void printArr1(int[] a) {
        for (int i : a) {
            System.out.print(i + " ");
        }
        System.out.println();
    }
}
