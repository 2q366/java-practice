class Student2 {
    private int id;
    private String name;
    private double score;

    public Student2() {
    }

    public Student2(int id, String name, double score) {
        this.id = id;
        this.name = name;
        this.score = score;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }
}

public class W5Day7Ex {
    public static void main(String[] args) {
        //复习：1.Book[] shelf = new Book[4]; 执行后：shelf.length 是4，有0个 Book 对象，shelf[0] 是null；
        //2.往对象数组添加对象时，找null确定空位，如果 4 个位置都非 null 了还写 shelf[shelf.length] = b;这是运行报错，因为shelf中没有shelf.length索引，这属于越位；
        //3.遍历 Book[] 时，为什么先判断 != null？因为得判断是不是有值，有值才能输出，如果直接写 shelf[i].getTitle()，遇到空位编译不会报错，运行会空指针报错。
        Student2[] stu = new Student2[5];
        stu[0] = new Student2(1001, "张三", 76.5);
        stu[1] = new Student2(1002, "李四", 88.0);
        stu[2] = new Student2(1003, "王五", 92.5);
        stu[3] = new Student2(1004, "赵六", 60.0);
        changeScore(stu, 1002, 95.5);
        changeScore(stu, 1099, 99.0);
        deleteId(stu, 1003);
        deleteId(stu,1099);
        printArr(stu);
    }

    static void printArr(Student2[] arr) {
        int count = 0;
        System.out.println("当前学生：");
        for (Student2 i : arr) {
            if (i != null) {
                count++;
                System.out.println(i.getId() + " " + i.getName() + " " + i.getScore());
            }
        }
        System.out.println("当前人数：" + count);
        //自测：1.修改学号 1002 成功后，students[1] 的地址没变，是它指向的对象内部成绩变了；
        //2.删除学号 1003 后，students[2] 是null，此时 students.length 是5，当前真正学生人数是3；
        //3.如果删除后不判 null，直接 students[2].getId()，会在运行时空指针报错。
    }

    static void deleteId(Student2[] arr, int id) {
        boolean temp = true;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != null) {
                if (arr[i].getId() == id) {
                    temp = false;
                    System.out.println("删除成功：" + arr[i].getId() + " " + arr[i].getName());
                    arr[i] = null;
                    break;
                }
            }
        }
        if (temp) {
            System.out.println("未找到学号：" + id);
        }
    }

    static void changeScore(Student2[] arr, int id, double score) {
        boolean temp = true;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != null) {
                if (arr[i].getId() == id) {
                    temp = false;
                    System.out.print("修改成功：" + arr[i].getId() + " " + arr[i].getName() + " " + arr[i].getScore() + " → ");
                    arr[i].setScore(score);
                    System.out.println(arr[i].getScore());
                    break;
                }
            }
        }
        if (temp) {
            System.out.println("未找到学号：" + id);
        }
    }
}
