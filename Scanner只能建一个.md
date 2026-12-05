# Scanner 只能建一个 —— 但「在 main 里建」不等于「方法里能直接用」

> 你的疑问：「这是在 main 里建 Scanner 吗，但是我刚刚试的时候 main 里的 Scanner 方法里用不了，必须在每个方法里再写一次」
>
> **你的观察是对的，但结论错了。** 方法里确实用不了 main 的 `sc`——但解法**不是**每个方法再 `new` 一次，而是**把它传进去**。

---

## 一、先解释你为什么「用不了」

你试的大概是这样：

```java
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);   // 在 main 里建了
    readName();                            // 但括号里是空的
}

static void readName() {
    String name = sc.nextLine();           // ← 报错
}
```

**报错原文**（我实机跑出来的）：

```
E1.java:9: 错误: 找不到符号
        String name = sc.nextLine();
                      ^
  符号:   变量 sc
  位置: 类 E1
1 个错误
```

**为什么找不到**：`main` 里那行 `Scanner sc = ...` 声明的是**局部变量**。局部变量的命只有它所在的那一对 `{}` 那么长——`main` 的 `}` 一闭合，`sc` 就死了。`readName()` 是另一个方法、另一对 `{}`，它压根看不见 `main` 里的 `sc`。

**这跟你之前学的「变量声明在 for 里面 vs 外面」是同一个道理**：

```java
for (int i = 0; i < 3; i++) { }
System.out.println(i);   // 报错：找不到符号 i —— i 只在 for 里活着
```

`main` 和 `readName` 是两个不同的 `{}`，同理。

---

## 二、解法一：当参数传进去（推荐，先学这个）

```java
public class P {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);   // ① 只建这一次
        readName(sc);                          // ② 把 sc 当参数传进去
        readAge(sc);
        sc.close();                            // ③ 全用完了才关
    }

    // ④ 方法签名括号里写「我要一个 Scanner，名字叫 sc」
    static void readName(Scanner sc) {
        System.out.print("名字：");
        String name = sc.nextLine();           // ⑤ 直接用参数 sc，不 new
        System.out.println("你好，" + name);
    }

    static void readAge(Scanner sc) {
        System.out.print("年龄：");
        int age = sc.nextInt();
        System.out.println("你 " + age + " 岁");
    }
}
```

**实机结果**：

```
名字：你好，陈喻涛
年龄：你 20 岁
```

**关键在 `static void readName(Scanner sc)` 这个括号**。你已经会传参数了——`Math.max(a, b)` 就是传两个 int 进去。这里只是把「int」换成「Scanner」而已：

| 你见过的 | 这里 |
|---|---|
| `static int add(int a, int b)` | `static void readName(Scanner sc)` |
| 调用 `add(3, 5)` | 调用 `readName(sc)` |
| 方法里用 `a`、`b` | 方法里用 `sc` |

**注意**：参数是**同一个对象**，不是复制。`main` 的 `sc` 和 `readName` 的 `sc` 指向内存里同一个 Scanner，所以缓冲区也是同一个——这才是它管用的原因。

---

## 三、解法二：把 Scanner 变成「全类共用」（也能跑，但先别用）

```java
public class F {
    static Scanner sc = new Scanner(System.in);   // 写在类里，不在任何方法里

    public static void main(String[] args) {
        readName();      // 不用传参
        readAge();
        sc.close();
    }
    static void readName() {
        System.out.println("你好，" + sc.nextLine());   // 直接能用
    }
    static void readAge() {
        System.out.println("你 " + sc.nextInt() + " 岁");
    }
}
```

这个也能跑（我实测两种输入方式都正常）。因为 `static` 字段属于**类**，不属于某个方法，全类都能看见。

**但我不建议你现在用**，两个原因：
1. 你还没学 `static` 到底什么意思，用它等于抄了个黑魔法
2. 以后学到面向对象，会知道「全局可变状态」是很多 bug 的来源

**先用解法一**，等 W4 学完 static 再回头看这个。

---

## 四、为什么「每个方法各 new 一次」不行

这是你原来的写法：

```java
static void guessNumber() { Scanner sc = new Scanner(System.in); ... }
static void scoreStat()   { Scanner sc = new Scanner(System.in); ... }
```

**每个 `new Scanner(System.in)` 都会把底层输入流整块读进自己的缓冲区。** 第一个把「42 + 后面 5 个成绩」全吞了，只用了 42，剩下 5 个跟着它一起丢弃。第二个再去读时流已经空了。

我实测的对比（同样 8 个数字）：

```
两个独立 Scanner，一次性灌入：
  first 读到 1 / 2 / 3
  first 只读了 3 个就返回了
  second 读到 0 个        ← 剩下 5 个凭空消失

共用一个 Scanner（传参）：
  first 读完 3 个
  second 读到 4 / 5 / 6 / 7 / 8   ← 全对
```

---

## 五、一句话总结

| 写法 | 能不能用 | 什么时候用 |
|---|---|---|
| main 建一个，**传参**下去 | ✅ 推荐 | 现在就学这个 |
| 类里写 `static Scanner sc` | ✅ 能跑 | W4 学完 static 再说 |
| 每个方法各 `new` 一次 | ❌ 会吞输入 | 永远不要 |
| main 建了但不传参 | ❌ 报「找不到符号」 | 这就是你刚才踩的 |

**核心一句话**：`System.in` 全程序只有一个，所以 `Scanner` 也只该有一个；而「只有一个」不等于「每个方法都能看见」，得靠**参数**把它递过去。
