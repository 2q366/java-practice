# 阶段 1 · W4 第 6 天（2026-12-19 周六）· 构造方法 + 标准 JavaBean

> 昨天学会了封装（`private` + `get/set`）和 `this`。今天学「`new` 对象时自动跑的那个方法」（构造方法），再把封装、构造、`get/set` 合成一个标准写法。
>
> W4 明天（12-20 周日）收尾；今天学完，明天就剩 W4 复盘 + 补 P80 二维数组。

---

## 一、先做 15 分钟复习（§5.9）

| 时间点 | 做什么 | 用时 |
|---|---|---|
| **开始前** | 闭卷在纸上写两问（不翻昨天的卡片）：① 封装三步是什么？成员变量为什么要 `private`？② `this` 代表谁？`setAge` 里为什么必须写 `this.age = age;`？ | 5 分钟 |
| 学完后 | **闭卷重写昨天的封装版 `Student`**：`private String name; private int age; private double score;`，提供 `get/set`，`setAge` 只收 0~150（不合法打印「年龄不合法」）；`main` 里设置 18，再调 `setAge(-5)`、`setAge(999)`，确认仍是 18 | 10 分钟 |

> 写完自己对昨天的判卷（`W4D5-判卷.md`）。昨天的要点：`this` 是**当前对象**；`this.name` 才是成员变量。

---

## 二、看什么（25.4 分钟）

| 分P | 标题 | 时长 | 重要度 |
|---|---|---|---|
| **P85** | 面向对象-05-构造方法 | 13.8 分钟 | ⭐⭐⭐ |
| **P86** | 面向对象-06-标准 JavaBean | 11.6 分钟 | ⭐⭐⭐ |

两集都不长，可以一口气看完（含暂停约 30~35 分钟）。

---

## 三、看的时候盯住这 4 点

### 1. 构造方法长什么样（三条硬规则）

```java
public class Student {
    public Student() {          // 无参构造方法
    }

    public Student(String name, int age) {   // 带参构造方法
        this.name = name;
        this.age = age;
    }
}
```

1. **方法名必须和类名一模一样**（大小写也要一样）；
2. **没有返回值类型**——`void` 也不写，写 `void Student()` 就不是构造方法了；
3. **没有具体返回值**，方法体里不能 `return 值;`。

### 2. 什么时候执行

- 构造方法不用手动调用，**`new 对象` 的时候由 JVM 自动执行**；
- `Student s = new Student();` → 跑无参构造；`Student s = new Student("小美", 18);` → 跑带参构造；
- 作用：创建对象时给成员变量做初始化（或者干点别的准备工作）。
- 构造方法也可以**重载**（参数个数/类型不同就能共存）。

### 3. 最容易踩的坑：写了带参就丢了无参

- 如果一个构造方法都不写，JVM 会自动送你一个**默认无参构造**；
- **一旦自己写了带参构造，默认无参会消失**——这时 `new Student()` 会编译不过；
- 所以标准做法是：**无参构造要手写一份**（`public Student() {}`）。

### 4. 标准 JavaBean 的写法

一个类同时满足这几条，就叫「标准 JavaBean」（以后框架里天天见）：

1. 类名 `public`；
2. 成员变量全部 `private`；
3. 提供 **无参构造 + 带参构造**；
4. 每个成员变量都有 `getXxx / setXxx`。

```java
public class Book {
    private String title;
    private double price;

    public Book() {}
    public Book(String title, double price) {
        this.title = title;
        this.price = price;
    }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
}
```

---

## 四、动手（50 分钟）

### 新题 1：给 `Student` 加构造方法（20 分钟）

在复习重写的 `Student` 上改：

- 加一个**无参构造**：`public Student() { }`
- 加一个**带参构造**：`public Student(String name, int age)`，用 `this.name = name; this.age = age;` 赋值
- `main` 里：
  - `Student s1 = new Student();` → 用 `setName`、`setAge` 设置 `"小美"`、`18`，打印属性
  - `Student s2 = new Student("小明", 20);` → 直接用 get 打印 `name`、`age`
  - 再对 `s2` 调 `setAge(999)`，打印 `age`，确认仍是 20（`setAge` 的校验没被构造方法绕过）
- 想一想：如果删掉无参构造，`new Student()` 还能编译吗？（看完报错再注释回去）

### 新题 2：标准 JavaBean `Book`（20 分钟）

写一个 `Book` 类：

- `private String title;`、`private double price;`
- **无参构造 + 带参构造（title, price）**
- 每个属性都有 `get/set`
- `main` 里：`Book b1 = new Book();`（用 set 设 `"Java入门"`、`59.0`）；`Book b2 = new Book("算法", 88.0);`；分别打印两个对象的 title、price

### 新题 3：自测三问（10 分钟，闭卷，各一句话）

1. 构造方法的三条硬规则是什么？什么时候执行？
2. 为什么写了带参构造之后，还要手写一个无参构造？
3. 标准 JavaBean 要满足哪几条？

---

## 五、写完必查 4 件事

1. 构造方法名 = 类名，**没写返回值类型**（没有 `void`）。
2. 写了带参构造，**也写了无参构造**。
3. 构造方法里赋值用 `this.name = name;`，不是 `name = name;`。
4. `W4Day6.java` 里只有 `public class W4Day6`；`Student`、`Book` 不加 `public`。

---

## 六、时间安排（约 1.5 小时）

| 时段 | 做什么 | 时长 |
|---|---|---|
| 复习 | 5 分钟闭卷两问 + 10 分钟重写封装版 `Student` | 15 分钟 |
| 视频 | P85 构造方法 + P86 标准 JavaBean | 25.4 分钟（含暂停约 35 分钟） |
| 新题 1 | 给 `Student` 加构造方法 | 20 分钟 |
| 新题 2 | 标准 JavaBean `Book` | 20 分钟 |
| 新题 3 | 自测三问 | 10 分钟 |

**时间不够怎么砍**：先砍新题 3 → 新题 2 的 `Book` 可只保留一个对象测试 → **P85、无参构造、新题 1 不许砍**。

---

## 七、明天（12-20 周日）预告

**W4 收尾日**：W4 复盘 + 补 **P80 二维数组**（38.8 分钟）+ 二维数组小练习。上午 12:00 左右开始，还是你定时间。

---

## 八、做完之后

1. 双击 `E:\DSH工作区\Java练习\一键推送.bat`，说明写：`W4第6天：构造方法和标准JavaBean`
2. 跟我说「做完了」
3. 日志填「隔天回忆」+「四级」

---

## 九、今天要带走的一句话

> **构造方法 = `new` 时自动跑的初始化方法：名字=类名、不写返回值；写了带参，记得把无参补回来；private + 无参/带参 + get/set = 标准 JavaBean。**
