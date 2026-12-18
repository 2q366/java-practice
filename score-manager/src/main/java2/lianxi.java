class Solution {
    public int[] twoSum(int[] nums, int target) {
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (i + j == target) {
                    int[] newNums = {i, j};
                    return newNums;
                }
            }
        }
        return new int[0];
    }
}

public class lianxi {
    public static void main(String[] args) {
        int[] nums = {2, 7, 9, 4, 2};
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (i + j == 9) {
                    System.out.println(i + " " + j);
                    int[] newNums = {i, j};
                    print(newNums);
                }
            }
        }
        Solution s = new Solution();
        int[] newNums = s.twoSum(nums, 9);
        print(newNums);







        /*Scanner sc = new Scanner(System.in);
        System.out.print("请输入一个三位数：");
        int a = sc.nextInt();
        System.out.println("百位是：" + a / 100);
        System.out.println("十位是：" + a / 10 % 10);
        System.out.println("个位是：" + a % 10);*/
        //char c = 'a';
        //System.out.println((int)c);
    }

    static void print(int[] a) {
        for (int i : a) {
            System.out.print(i + " ");
        }
    }
}
