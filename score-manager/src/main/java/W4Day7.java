class Student {
    private String name;
    private int age;
    private double score;

    public Student() {

    }

    public Student(String name, int age, double score) {
        this.name = name;
        this.age = age;
        this.score = score;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setAge(int age) {
        if (age >= 0 && age <= 150) {
            this.age = age;
        } else {
            System.out.println("年龄不合法");
        }
    }

    public int getAge() {
        return age;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public double getScore() {
        return score;
    }

    public String report() {
        return name + " 的成绩是 " + score;
    }
}

public class W4Day7 {
    public static void main(String[] args) {
        //一：
        //1.this是当前对象，this.name是成员变量
        //2.用private修饰，提供set/get方法，用set方法校验。private的目的是防止数据被随意改动
        //3.方法名=类名，没有返回值类型，不能return值。new 对象时由JVM自动调用
        Student s = new Student("小美", 18, 88.5);
        System.out.println(s.report());
        s.setAge(999);
        System.out.println(s.getAge());

        //二：
        int[][] a = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        System.out.println("这个数组有 " + a.length + " 行 " + a[0].length + " 列");
        printArr(a);
        System.out.println(sumArr(a));
        int[][] b = new int[2][3];
        System.out.println(b[0][0] + " " + b.length + " " + b[0].length);
        b[1][2] = 9;
        printArr(b);

        int[][] revenue = {
                {120, 135, 110},
                {90, 105, 130},
                {150, 140, 160},
                {80, 95, 100}
        };
        printArr1(revenue);
        for (int i = 0; i < revenue.length; i++) {
            System.out.println("第" + (i + 1) + "季度合计：" + sumArr(revenue[i]));
        }
        System.out.println("全年合计：" + sumArr(revenue));
        System.out.println(maxNumber(revenue));

        //1.a.length是二维数组的长度，也就是包含的一维数组的个数；a[0].length是二维数组里0索引对应数组的长度
        //2.因为二维数组有两层，所以需要两层循环。外层遍历每一行，内层遍历这一行的每个元素
        //3.int[][] b = new int[2][3];之后b[1][2] == 0;因为这是动态初始化，没有赋值就用整数默认值0
    }

    static void printArr(int[][] a) {
        for (int[] i : a) {
            for (int j : i) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }

    /*static int sumArr(int[][] a) {
        int sum = 0;
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[i].length; j++) {
                sum = sum + a[i][j];
            }
        }
        return sum;
    }*/

    static int sumArr(int[][] a) {
        int sum = 0;
        for(int[] i : a){
            for(int j : i){
                sum = sum + j;
            }
        }
        return sum;
    }

    static void printArr1(int[][] a) {
        for (int i = 0; i < a.length; i++) {
            System.out.print("第" + (i + 1) + "季度：");
            for (int j = 0; j < a[i].length; j++) {
                System.out.print(a[i][j] + " ");
            }
            System.out.println();
        }
    }

    static int sumArr(int[] a) {
        int sum = 0;
        for (int i = 0; i < a.length; i++) {
            sum = sum + a[i];
        }
        return sum;
    }

    static String maxNumber(int[][] a){
        int max = a[0][0];
        int count = 0;
        int count1 = 0;
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[i].length; j++) {
                if (max < a[i][j]){
                    max = a[i][j];
                    count = i;
                    count1 = j;
                }
            }
        }
        return "最高单月：" + max + "  位置：[" + count + "][" + count1 + "]";
    }
}
