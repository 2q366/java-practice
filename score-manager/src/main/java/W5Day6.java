class Student {
    private int id;
    private String name;
    private int age;

    public Student() {
    }

    public Student(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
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

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}

public class W5Day6 {
    public static void main(String[] args) {
        Student[] arr = new Student[3];
        Student s1 = new Student(1, "小明", 21);
        Student s2 = new Student(2, "小妹", 24);
        Student s3 = new Student(3, "张三", 25);
        arr[0] = s1;
        arr[1] = s2;
        //arr[2] = s3;
        Student s4 = new Student(1, "李四", 26);
        boolean flag = contains(arr, s4);
        if (flag) {
            System.out.println("当前ID重复，请修改ID添加");
        } else {
            int count = getCount(arr);
            if (count == arr.length) {
                Student[] newArr = creatNewArr(arr);
                newArr[count] = s4;
                printArr(newArr);
            } else {
                arr[count] = s4;
                printArr(arr);
            }
        }
    }

    static void printArr(Student[] arr) {
        for (Student i : arr) {
            if (i != null) {
                System.out.println(i.getId() + " " + i.getName() + " " + i.getAge());
            }
        }
    }

    static Student[] creatNewArr(Student[] arr) {
        Student[] newArr = new Student[arr.length + 1];
        for (int i = 0; i < arr.length; i++) {
            newArr[i] = arr[i];
        }
        return newArr;
    }

    static int getCount(Student[] arr) {
        int count = 0;
        for (Student i : arr) {
            if (i != null) {
                count++;
            }
        }
        return count;
    }

    static boolean contains(Student[] arr, Student s) {
        for (Student i : arr) {
            if (i != null) {
                if (s.getId() == i.getId()) {
                    return true;
                }
            }
        }
        return false;
    }
}
