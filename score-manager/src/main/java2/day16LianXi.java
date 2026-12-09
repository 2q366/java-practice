import java.util.Random;

public class day16LianXi {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        int temp = 0;
        Random r = new Random();
        for (int i = 0; i < arr.length; i++) {
            int number = r.nextInt(arr.length);
            temp = arr[i];
            arr[i] = arr[number];
            arr[number] = temp;
        }
        for (int i : arr){
            System.out.print(i + " ");
        }
    }
}
