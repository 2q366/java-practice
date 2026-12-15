public class W4D2 {
    public static void main(String[] args) {
        //复习：int属于基本数据类型，传进方法的是真实值，传进方法后那个值是方法的，不是一开始的int的，只要方法里的值没有return + 赋值，那就和方法外的变量没有关系

        int x = 5;
        change(x);
        System.out.println(x);//5
        int[] a = {1,2,3};
        changeArr(a);
        System.out.println(a[0]);//99,传的是地址值
        int[] b = {1,2,3};
        changeArr2(b);
        System.out.println(b[0]);//1,新开一个堆空间并有新的地址值，但是这个地址值是给方法里的数组的，方法外无影响

        /*① 为什么 void 方法改 health，外面不变？
        int 是(基本数据)类型，变量里存的是(真实值)。
        传进方法时，复制的是(复制值)，方法里改的是(复制值不是真实值)。
        所以外面的 health (不变)。

        ② 为什么改 int 返回 health，还是没变？
        (return) 把值返回了，但 main 里没有 (赋值)，返回值就(不被接住)了。
        正解：health = event(health, sc, ra);

        ③ 「生命值打印两遍」哪来的？
        (方法) 里打印了一次，(main) 又打印了一次。*/

        int[] arr = {11,22,33,44,55};
        System.out.println(printArr(arr));
        System.out.println(getMax(arr));
        System.out.println(exists(arr,33));
    }

    static void change(int x){
        x = 100;
    }

    static void changeArr(int[] a){
        a[0] = 99;
    }

    static void changeArr2(int[] a){
        a = new int[]{9,9,9};
    }

    static String printArr(int[] array){
        System.out.print("[");
        for (int i = 0; i < array.length; i++) {
            if (i == array.length - 1) {
                System.out.print(array[i]);
            } else {
                System.out.print(array[i] + ",");
            }
        }
        return "]";
    }

    static int getMax(int[] array){
        int max = array[0];
        for (int i = 1; i < array.length; i++) {
            if (max < array[i]){
                max = array[i];
            }
        }
        return max;
    }

    static boolean exists(int[] array,int num){
        for (int i : array){
            if (i == num){
                return true;
            }
        }
        return false;
    }
}
