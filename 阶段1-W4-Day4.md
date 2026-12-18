# 阶段 1 · W4 第 4 天（2026-12-17 周四）· 进入面向对象：类和对象

> **昨天「方法」这一章收尾了。今天开始不只在 `main` 里写工具方法——要写 `class`、`new` 对象。**
>
> 面向对象是封装/继承/多态/接口/Spring 的根，今天先把「类和对象」「成员变量/成员方法」「创建对象」这三件事写熟。W4 到周日（12-20）才结束。

---

## 一、先做 15 分钟复习（§5.9）

| 时间点 | 做什么 | 用时 |
|---|---|---|
| **开始前** | 闭卷在纸上写两行：①「Java 只有一种传参方式，是什么？基本类型、引用类型分别复制什么？」②「`copyOfRange(int[] a, int from, int to)` 新数组长度怎么算？新数组下标怎么写？」 | 5 分钟 |
| 学完后 | **闭卷重写 `copyOfRange`**：`static int[] copyOfRange(int[] a, int from, int to)`，返回新数组、含 `to < from` 空数组守卫；测 `(1,4)`、`(9,9)`、`(9,4)` 三组 | 10 分钟 |

> 第 ① 题昨天判卷纠正过：答案是「**只有一种**：值传递」——基本类型复制值，引用类型复制地址值。记不清就回 `W4D3-判卷.md` 看一眼再合上。

---

## 二、看什么（30.6 分钟）

| 分P | 标题 | 时长 | 重要度 |
|---|---|---|---|
| **P81** | 面向对象-01-面向对象介绍 | 4.9 分钟 | ⭐⭐ |
| **P82** | 面向对象-02-类和对象 | 25.7 分钟 | ⭐⭐⭐ |

**P82 有 25.7 分钟，拆成两三次看**（4.9 + 25.7 = 30.6 分钟，含暂停约 35 分钟）。今天不看 P83+（封装、this 放明天）。

---

## 三、看的时候盯住这 5 点

### 1. 类和对象：模板 vs 个体

- **类**：一类事物的统称、模板、图纸（比如「手机」）。
- **对象**：类 `new` 出来的具体个体（比如「我手里这部华为手机」）。
- **一个类可以创建很多对象**，每个对象存自己的数据。

### 2. 类里写两样东西：成员变量 + 成员方法

```java
public class Phone {
    // 成员变量（属性）：写在类里、方法外
    String brand;
    double price;
    String color;

    // 成员方法（行为）：这章先不写 static
    public void call() {
        System.out.println("打电话");
    }

    public void sendMessage(String text) {
        System.out.println("发消息：" + text);
    }
}
```

注意：
- 成员变量写在**类里、方法外**；
- 这章的成员方法**不写 `static`**（之前写 `static` 是因为方法在 `main` 里直接调；现在方法属于对象，要 `对象名.方法名()` 调）；
- 类名大驼峰（`Phone`、`Student`）；只有一个类能用 `public`，且要和文件名同名。

### 3. 创建对象 + 访问成员

```java
Phone p = new Phone();   // 建一个手机对象
p.brand = "华为";        // 访问成员变量：对象名.变量名
p.price = 3999;
p.call();                // 调用成员方法：对象名.方法名()
```

**格式记死：`对象名.成员变量` 赋值/读取，`对象名.方法名()` 调用。**

### 4. 多个对象，各存各的数据

```java
Phone p1 = new Phone();
Phone p2 = new Phone();
p1.brand = "华为";
p2.brand = "小米";
System.out.println(p1.brand);   // 华为
System.out.println(p2.brand);   // 小米
```

**改 p1 的属性不会影响 p2**——因为 `new` 出来的是两个不同的对象。

### 5. 成员方法里可以直接用成员变量

```java
public class Student {
    String name;
    int age;

    public void study() {
        System.out.println(name + " 今年 " + age + " 岁，正在学习");
    }
}
```

`study()` 里的 `name`、`age` 不用当参数传进来，它属于对象自己。

---

## 四、动手（40 分钟）

### 新题 1：写一个 `Phone` 类（15 分钟）

成员变量：`String brand`、`double price`、`String color`
成员方法：
- `call()`：打印 `brand + " 正在打电话"`
- `sendMessage(String text)`：打印 `brand + " 发送：" + text`

在 `main` 里：
```java
Phone p1 = new Phone();
p1.brand = "华为"; p1.price = 3999; p1.color = "黑";
Phone p2 = new Phone();
p2.brand = "小米"; p2.price = 2999; p2.color = "白";
p1.call();
p1.sendMessage("你好");
System.out.println(p1.brand + " " + p1.price + " " + p1.color);
System.out.println(p2.brand + " " + p2.price + " " + p2.color);
// 验证两个对象互不影响：
p1.price = 1;
System.out.println(p1.price);   // 1.0
System.out.println(p2.price);   // 还是 2999.0
```

### 新题 2：写一个 `Student` 类（15 分钟）

成员变量：`String name`、`int age`、`double score`
成员方法：
- `study()`：打印 `name + " 今年 " + age + " 岁，正在学习"`
- `report()`：**返回 String**：`name + " 的成绩是 " + score`

在 `main` 里创建两个 `Student` 对象 `s1`、`s2`，分别赋值，调用 `study()`，用 `System.out.println(s1.report())` 打印结果；
再改 `s1.score = 100`，打印 `s1.score` 和 `s2.score`，确认 `s2` 没变。

### 新题 3：自测三问（10 分钟，闭卷，各一句话）

1. 类和对象是什么关系？
2. 成员变量写在哪？调用成员变量、成员方法分别要写什么格式？
3. 一个类创建了多个对象，它们的数据是共用的还是各存各的？

---

## 五、写完必查 4 件事

1. **成员变量、成员方法都没有 `static`**（只有 `public static void main` 有）；成员变量写在类里、方法外。
2. `main` 里访问对象成员必须 `对象名.成员变量` / `对象名.方法名()`，不能直接写 `brand` 或直接调 `call()`。
3. **两个对象分别赋值、互不影响**（改 `p1` 不改 `p2`）。
4. **文件命名**：`W4Day4.java` 里只放一个 `public` 类 `W4Day4`；`Phone`、`Student` 可以在同一文件里，但不能加 `public`（或者各自单独建 `Phone.java`、`Student.java`）。

---

## 六、时间安排（约 1.5 小时）

| 时段 | 做什么 | 时长 |
|---|---|---|
| 复习 | 5 分钟闭卷两问 + 10 分钟闭卷重写 `copyOfRange` | 15 分钟 |
| 视频 | P81 面向对象介绍 + P82 类和对象 | 30.6 分钟（含暂停） |
| 新题 1 | Phone 类 | 15 分钟 |
| 新题 2 | Student 类 | 15 分钟 |
| 新题 3 | 自测三问 | 10 分钟 |

**时间不够怎么砍**：先砍**新题 3** → 新题 2 的 `report()` 可先不写 → **P82 和 Phone 类不许砍**。

---

## 七、明天（12-18 周五）预告

**W4 Day5：封装 + this**——看 P83 面向对象-03-封装 + P84 面向对象-04-就近原则和 this 关键字。今天把成员变量和 `new` 写熟，明天才好学 `private`。

---

## 八、做完之后

1. 双击 `E:\DSH工作区\Java练习\一键推送.bat`，说明写：`W4第4天：类和对象`
2. 跟我说「做完了」
3. 日志填「隔天回忆」+「四级」（四级按新规定：睡前看看即可）

---

## 九、今天要带走的一句话

> **类是模板，对象是 `new` 出来的具体个体；成员变量和成员方法属于对象，要 `对象名.xxx` 才能访问。**
