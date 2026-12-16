public class W4Day3 {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,7,8,9,0};
        int[] arr2 = copyOfRange(arr,3,8);
        printArr(arr2);
    }
    static int[] copyOfRange(int[] arr,int from,int to){
        int count = 0;
        int[] arr1 = new int[to - from];
        for (int i = from; i < to; i++) {
            arr1[count] = arr[i];
            count++;
        }
        return arr1;
    }
    static void printArr(int[] arr){
        for (int i : arr){
            System.out.print(i + " ");
        }
    }
}
