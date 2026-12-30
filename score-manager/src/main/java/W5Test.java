class Phone1 {
    private String brand;
    private int price;

    public Phone1() {
    }

    public Phone1(String brand, int price) {
        this.brand = brand;
        this.price = price;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }
}

class Student1 {
    private int age;

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
    //Student[] arr = new Student[3]; 执行后：arr.length 是多少？arr[0] 是什么值？用两行注释回答。
    //arr.length是3
    //arr[0]的值是null
}

public class W5Test {
    public static void main(String[] args) {
        Phone1[] arr = new Phone1[4];
        arr[0] = new Phone1("小米", 1999);
        arr[1] = new Phone1("华为", 4999);
        arr[2] = new Phone1("魅族", 3999);
        double avg = avg(arr);
        System.out.printf("平均价格：%.2f", avg);
        System.out.println();
        int count = countAbove(arr, avg);
        System.out.println("高于平均价的手机数量：" + count);
        int[] a = {1, 2, 3, 4, 5};
        reverse(a);
        int[] b = copy(a);
        b[0] = 99;
        System.out.println("a[0]=" + a[0] + " b[0]=" + b[0]);
    }

    static void reverse(int[] arr) {
        int temp;
        for (int i = 0; i < arr.length / 2; i++) {
            temp = arr[i];
            arr[i] = arr[arr.length - 1 - i];
            arr[arr.length - 1 - i] = temp;
        }
        for (int i : arr) {
            System.out.print(i + " ");
        }
        System.out.println();
    }

    static int[] copy(int[] arr) {
        int[] newArr = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            newArr[i] = arr[i];
        }
        return newArr;
    }

    static void printArr(Phone1[] arr) {
        for (Phone1 i : arr) {
            if (i != null) {
                System.out.println(i.getBrand() + " " + i.getPrice());
            }
        }
    }

    static int sum(Phone1[] arr) {
        int sum = 0;
        for (Phone1 i : arr) {
            if (i != null) {
                sum += i.getPrice();
            }
        }
        return sum;
    }

    static int count(Phone1[] arr) {
        int count = 0;
        for (Phone1 i : arr) {
            if (i != null) {
                count++;
            }
        }
        return count;
    }

    static double avg(Phone1[] arr) {
        int sum = sum(arr);
        int count = count(arr);
        if (count != 0) {
            return (double) sum / count;
        }
        return 0;
    }

    static int countAbove(Phone1[] arr, double avg) {
        int count = 0;
        for (Phone1 i : arr) {
            if (i != null) {
                if (i.getPrice() > avg) {
                    count++;
                }
            }
        }
        return count;
    }
}
//四：1.public class Test1 {
//    public static void main(String[] args) {
//        int x = 10;
//        change(x);
//        System.out.println(x);
//    }
//
//    static void change(int n) {
//        n = 20;
//    }
//}
//这个代码输出10，因为方法中值传递传的是复制值，改变复制值不会影响真实值

//2.Phone p1 = new Phone("小米", 1999);
//Phone p2 = p1;
//p2.setPrice(2999);
//p1.getPrice() 是2999，因为这里p1存的是地址值，p2 = p1是把地址值传递给p2，相同的地址值指向同一个对象，p1,p2此时是一个对象的两个引用，改变p2的值是改变对应地址值里的真实值，所以p1会变

//五.static double average(Phone[] arr) {
//    double sum = 0;
//    for (int i = 0; i < arr.length; i++) {
//        sum += arr[i].getPrice();
//    }
//    return sum / arr.length;
//}
//当 arr 是长度为 4 的对象数组、只有 3 个元素不是 null 时：
//1.这段代码编译不会出问题，在运行的时候会报空指针错误
//2.static double average(Phone[] arr) {
//    double sum = 0;
//    int count = 0;
//    for (int i = 0; i < arr.length; i++) {
//        if (arr[i] != null){
//            count++;
//            sum += arr[i].getPrice();
//         }
//    }
//    if (count == 0){
//        return 0;
//    }
//    return sum / count;
//}
