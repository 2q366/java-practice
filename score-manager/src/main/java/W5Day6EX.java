class Book {
    private int id;
    private String title;
    private double price;

    public Book() {
    }

    public Book(int id, String title, double price) {
        this.id = id;
        this.title = title;
        this.price = price;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}

public class W5Day6EX {
    public static void main(String[] args) {
        //复习：1.Phone[] arr = new Phone[3]; 执行后：arr.length 是3，有0个 Phone 对象，1个数组对象，arr[0] 现在是null；
        //2.GirlFriend 统计年龄低于平均的循环，条件写成 arr.length 会少计算一个对象，用 arr1.length是因为刚好计算数组的所有元素；
        //3.for (int i = 0; i < arr1.length; i++) { GirlFriend gf = arr1[i]; ... } 里的 gf 能省，可以直接写 arr1[i].getAge()，写成 arr1[i].length不对，length是读取数组长度，不能用于这里。
        //自测：X[] arr = new X[3]; 执行后，arr.length 是3，有0个 X 对象，arr[0] 是null；
        //2.已有 2 个对象，要添加第 3 个应放到当前对象个数的下标，如果数组已满（3 个都非 null）还想添加，直接写 arr[3] = obj;运行会报错，数组越界异常；
        //3.遍历对象数组时，直接对可能为 null 的元素调用 getXxx() 会空指针报错，应该加个if判断是否为空指针。
        Book[] shelf = new Book[4];
        Book[] incoming = new Book[6];
        incoming[0] = new Book(101, "《Java从入门到精通》", 59.5);
        incoming[1] = new Book(102, "《操作系统导论》", 68.0);
        incoming[2] = new Book(102, "《数据库系统概论》", 45.8);
        incoming[3] = new Book(103, "《计算机网络》", 42.0);
        incoming[4] = new Book(104, "《算法图解》", 39.0);
        incoming[5] = new Book(105, "《深入理解计算机系统》", 99.0);

        int temp = 0;
        while (true) {
            int count = counts(shelf);
            if (count == shelf.length) {
                System.out.println("添加失败：书架已满——" + incoming[count + temp].getTitle());
                temp++;
                break;
            } else {
                if (ID(shelf, incoming[count + temp])) {
                    System.out.println("添加失败：编号 " + incoming[count + temp].getId() + " 已存在——" + incoming[count + temp].getTitle());
                    temp++;
                } else {
                    shelf[count] = incoming[count + temp];
                    System.out.println("添加成功：" + shelf[count].getId() + " " + shelf[count].getTitle() + "→ 第" + (count + 1) + "个位置");
                }
            }
        }
        System.out.println("本次尝试添加 " + incoming.length + " 本，成功 " + counts(shelf) + " 本，失败 " + temp + " 本");
        System.out.println("当前书架共 " + counts(shelf) + " 本书：");
        printArr(shelf);
        System.out.println(sumPrice(shelf));
    }

    static int counts(Book[] arr) {
        int count = 0;
        for (Book i : arr) {
            if (i != null) {
                count++;
            }
        }
        return count;
    }

    static String sumPrice(Book[] arr) {
        double sum = 0;
        for (Book i : arr) {
            if (i != null) {
                sum += i.getPrice();
            }
        }
        return "书架总价：" + sum + "元";
    }

    static void printArr(Book[] arr) {
        int count = 0;
        for (Book i : arr) {
            if (i != null) {
                count++;
                System.out.println("第" + count + "个位置：" + i.getId() + " " + i.getTitle() + " " + i.getPrice() + " 元");
            }
        }

    }

    static boolean ID(Book[] arr, Book b) {
        for (Book i : arr) {
            if (i != null) {
                if (b.getId() == i.getId()) {
                    return true;
                }
            }
        }
        return false;
    }
}