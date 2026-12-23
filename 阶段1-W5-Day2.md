# 阶段 1 · W5 第 2 天（2026-12-22 周二）· 期末缓冲：this 的内存原理 + 成员和局部

> 期末缓冲期：每天 **Java 60 分钟 + 期末复习 60 分钟**，Java 不断、速度降下来。
>
> 昨天搞清了「对象在堆里、变量存地址」，今天看 P89/P90：`this` 到底是什么、成员变量和局部变量怎么区分。

---

## 一、今天总安排（约 2 小时）

| 时段 | 做什么 | 时长 |
|---|---|---|
| Java·复习 | 闭卷两问（s2=s1 / 传参） | 5 分钟 |
| Java·视频 | P89 + P90 | 15 分钟（含暂停约 18） |
| Java·新题 1 | `this` 的地址值：p1.show() 里 this 是谁 | 10 分钟 |
| Java·新题 2 | 成员变量 vs 局部变量（同名用 this 区分） | 15 分钟 |
| Java·自测 | 自测 3 问（闭卷） | 5 分钟 |
| 期末复习 | 按 9 天计划对调版（刷题驱动） | 约 100 分钟 |

**时间不够怎么砍**：先砍自测 → 再砍新题 2 的写打印 → **P89+P90、新题 1 不许砍**。

---

## 二、Java 部分（60 分钟）

### 1. 先复习 5 分钟（闭卷，写在注释里）

1. `Student s2 = s1;` 之后是一个对象还是两个对象？为什么？
2. Java 方法传参传的是什么？为什么 `changeArr2(c)` 改不了 `c[0]`？

### 2. 视频（15 分钟）

| 分P | 标题 | 时长 | 重要度 |
|---|---|---|---|
| **P89** | 面向对象-09-this的内存原理 | 10.5 分钟 | ⭐⭐⭐ |
| **P90** | 面向对象-10-成员和局部 | 4.7 分钟 | ⭐⭐⭐ |

- P89：https://www.bilibili.com/video/BV17F411T7Ao?p=89
- P90：https://www.bilibili.com/video/BV17F411T7Ao?p=90

### 3. 看的时候盯住这 4 点

1. `this` 里面存的是**调用这个方法那个对象的地址值**：`p1.show()` 里的 this 就是 p1。
2. 方法里 `System.out.println(this)` 打印的地址 == main 里 `p1` 的地址（形如 `Person@1b6d3586`）。
3. 成员变量 vs 局部变量的区别：位置（类里 vs 方法里/参数）、作用域、初始化（成员有默认值，局部必须赋值）、内存（堆 vs 栈）、生命周期。
4. 同名时：直接写名字 = **就近原则（局部）**；`this.名字` = 成员变量。

### 4. 新题 1：this 的地址值（10 分钟）

新文件：`E:\DSH工作区\Java练习\score-manager\src\main\java\W5Day2.java`
（`public class W5Day2`；`Person` 不加 `public`）

```java
class Person {
    String name;
    int age;

    public void show() {
        System.out.println(this.name + " " + this.age);
        System.out.println("show 里的 this = " + this);
    }
}
```

`main` 里：

```java
Person p1 = new Person();
p1.name = "张三";
p1.age = 18;
p1.show();
System.out.println("main 里的 p1 = " + p1);

Person p2 = new Person();
p2.name = "李四";
p2.age = 20;
p2.show();
System.out.println("main 里的 p2 = " + p2);
```

先猜：两次 `show()` 打印的 this 分别和哪个对象地址一样？运行后核对，并在注释写一句结论：**this 存储的是什么**。

### 5. 新题 2：成员变量 vs 局部变量（15 分钟）

在 `W5Day2.java` 里再加一个类（不加 public）：

```java
class Student {
    String name = "成员张三";
    int age = 18;

    public void study(String name) {
        int age = 99;
        System.out.println("局部 name = " + name);
        System.out.println("成员 name = " + this.name);
        System.out.println("局部 age = " + age);
        System.out.println("成员 age = " + this.age);
    }

    public void show() {
        System.out.println("成员：" + name + " " + age);
    }
}
```

`main` 里：

```java
Student s = new Student();
s.study("参数李四");
s.show();
```

先猜四行输出，再运行对照。在注释里回答：

1. 成员变量和局部变量同名时，直接写 `name` 访问的是谁？（就近原则）
2. 想访问成员变量要怎么写？

### 6. 自测 3 问（闭卷，写在注释里，各一句话）

1. `this` 的本质是什么？`p1.show()` 里的 this 是谁？
2. 成员变量和局部变量在「位置、作用域、初始化值、内存」上怎么区分？
3. 同名时为什么 `this.name` 能拿到成员变量？

### 7. 必查 4 条（做完打勾）

- [√] `W5Day2.java` 里只有 `public class W5Day2`（`Person`、`Student` 不加 `public`）
- [√] 新题 1：`show 里的 this` 和对应对象地址一样
- [√] 新题 2：知道直接写名字=局部、`this.名字`=成员
- [√] 自测 3 问都闭卷写了

### 8. 编译运行

```
cd E:\DSH工作区\Java练习\score-manager
javac -Xlint:all -encoding UTF-8 -d out\w5d2 src\main\java\W5Day2.java
java -Dstdout.encoding=UTF-8 -cp out\w5d2 W5Day2
```

### 9. 做完之后

1. 双击 `E:\DSH工作区\Java练习\一键推送.bat`，说明写：`W5第2天：this内存原理与成员局部变量`
2. 跟我说「做完了」
3. 日志填「隔天回忆」+「四级」

---

## 三、期末复习（12-22 按对调版 · 刷题驱动）

> 先做题 → 不会的只翻对应小节 → 做完对答案 → 错点记一行。
> 今日题单：`E:\DSH工作区\期末复习\题单\2026-12-22-题单.md`

1. **DB 70 分钟**：SQL① CREATE TABLE 约束（主键/非空/检查/外键）+ 单表 SELECT、WHERE、ORDER BY。做题单第 1-5 题。
2. **OS 20 分钟**：线程与进程的比较（2.5.2 画圈重点）——4 点比较，做题单第 6 题。（原 P/V 题按老师画圈重点作废；完整 OS 重点见 `E:\DSH工作区\期末复习\OS-老师画圈重点.md`）
3. **验收 10 分钟**（打勾）：☐ 自己写出 2 条单表 SQL ☐ 默写线程/进程 4 点比较。

**头晕保底**：只背速看纸 20 分钟 + 闭卷小测 10 分钟，不学新内容。

---

## 四、本周预告

- **12-28 数据库、12-29 操作系统**（考试日 Java 维持 30 分钟）。
- **明天 W5 Day3（12-23 周三）**：Java 面向对象综合练习（P91 起）；期末：DB SQL② 多表 JOIN / 聚合 / GROUP BY + HAVING / UPDATE / DELETE；OS **调度算法专练**（FCFS / SJF / HRRN / RR，计算必考）。
