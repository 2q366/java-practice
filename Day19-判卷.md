# Day19 判卷 · W3 第 6 天（2026-12-12 周六）· 把方法写熟

> 编译：`javac -Xlint:all` **零错误零警告** ✅
> 运行：主数据全对；额外跑的边界数据也全对 ✅
> 结论：**六道题全对，而且这次是「写熟」了。唯一的问题是一个没用到的 import。**

---

## 一、总览

| 题 | 结果 | 说明 |
|---|---|---|
| 闭卷重写 `max`/`min`/`sum`/`avg` | ✅ **4 个全对** | 而且 `max`/`min` 改成了增强 for |
| 新题 1·`contains` | ✅ **满分** | `return true` 在循环里、`return false` 在循环外，位置全对 |
| 新题 2·`countOf` | ✅ **满分** | 计数器在循环外，没有提前 return |
| 新题 3·`passCount` | ✅ **满分** | 自己拆出来的，我没要求过 |
| 新题 3·`passRate` | ✅ **满分** | 复用 `passCount`，`(double)` 转换正确 |
| 边界测试（我补跑的） | ✅ **全对** | 单元素、全负数、全及格 |
| import | 🟡 **多了个没用的 `Stack`** | 见第三节 |

---

## 二、三个值得说的

### 1. `passCount` 是你自己拆出来的

任务卡里我写的是「要拆成两个方法」，但**没给 `passCount` 的名字和签名**。你自己定成了：

```java
static int passCount(int[] score, int passLine)
```

**这个拆分是对的，而且命名也对**——`passCount` 数人数，`passRate` 算比例，一个方法一个动词。

### 2. `max`/`min` 从普通 for 改成了增强 for

Day18 你写的是：

```java
for (int i = 1; i < a.length; i++) {
    if (max < a[i]) { max = a[i]; }
}
```

今天写的是：

```java
for (int i : a) {
    if (max < i) { max = i; }
}
```

**改对了。** 增强 for 从第一个元素开始遍历，`max` 初始化成 `a[0]` 后，第一个元素跟自己比一次——**多比一次，但结果不变**。

**这个选择比 Day18 的 `i=1` 更简单**：不用考虑下标，不会写错边界。**牺牲一次无用的比较，换掉一类潜在 bug，划算。**

### 3. 三处边界我都补跑了，全对

你没跑这些，我替你跑了：

| 数据 | max | min | sum | avg | 说明 |
|---|---|---|---|---|---|
| `{5}` | 5 ✅ | 5 ✅ | 5 ✅ | 5.0 ✅ | 单元素，循环跑一轮 |
| `{-3,-10,-1}` | -1 ✅ | -10 ✅ | -14 ✅ | -4.67 ✅ | 全负数，验证初始值取 `a[0]` |

`passRate` 也测了：

| 数据 | 结果 | 说明 |
|---|---|---|
| `{88,62,95,71,100,43}` 线 60 | 0.8333... ✅ | 5/6 |
| `{50,45,30}` 线 60 | 0.0 ✅ | 无人及格 |
| `{90,85}` 线 60 | 1.0 ✅ | 全及格 |

**三种边界都覆盖了：中间值、0、1。** 这是 `passRate` 最容易出错的地方（尤其是 1.0，如果写成 `>` 而不是 `>=`，60 分的人就不算了）。

---

## 三、回答你的问题：`import java.util.Stack` 是什么

### 它是什么

`import` 是「告诉编译器：我要用这个类，去哪个包里找」。

Java 的类分成很多「包」（package），比如：

- `java.lang` —— 自动导入，不用写（`String`、`System`、`Math` 都在这）
- `java.util` —— 工具类，**要写 import**（`Scanner`、`Random`、`Stack`、`ArrayList` 都在这）
- `java.io` —— 输入输出

**不写 import，编译器就不知道 `Stack` 是哪个 `Stack`**（可能有人自己写了一个叫 Stack 的类）。

### `Stack` 是干什么的

**栈**——后进先出（LIFO）的数据结构。

```java
Stack<Integer> s = new Stack<>();
s.push(1);      // 压入
s.push(2);
s.pop();        // 弹出 → 2（最后进去的先出来）
```

**用途**：括号匹配、撤销功能、函数调用栈、表达式求值。

### 但你这个 import 是**没用的**

我验证了：**把 `import java.util.Stack;` 删掉，代码照样编译、照样跑，结果一模一样。**

```java
// 删掉这行后
public class NoStack {
    ... // 全部方法照常工作
}
// 编译通过，零错误
```

**因为你的代码里根本没用到 `Stack`。** 全文搜 `Stack` 只有第 1 行那个 import。

### 为什么 IDEA 会自己加

**大概率是这个流程：**

1. 你打字时可能敲了 `S`，IDEA 弹出了自动补全列表（`Scanner`、`Stack`、`String`…）
2. 你不小心按了 `Enter` 或 `Tab`，选中了 `Stack`
3. IDEA 发现「你用了 `Stack` 这个类，但没 import」，于是**自动帮你加了 import**
4. 但你其实没真正用 `Stack`，那行 import 就留下来了

**另一种可能**：你按了 `Ctrl+Alt+O`（优化导入），或者 IDEA 的「自动导入」设置开着，它在某些操作后自动补全了 import。

### 怎么处理

**删掉就行。** 具体做法：

1. 光标放在 `import java.util.Stack;` 这行
2. 按 `Ctrl + Alt + O`（Optimize Imports）——IDEA 会自动删掉所有没用到的 import
3. 或者手动删掉那一行

**IDEA 里没用的 import 会显示成灰色**（你看截图里那行是不是灰的？），这是 IDEA 在提示「这行没用到」。

### 一个值得知道的设置

**File → Settings → Editor → General → Auto Import**

- `Add unambiguous imports on the fly` —— 自动加 import（你现在这个大概率是开着的）
- `Optimize imports on the fly` —— 自动删没用的 import

**建议把「自动删」也打开**，这样你永远不会留下没用的 import。

**不过说实话，留着也不影响。** 它只是让文件多一行、让看代码的人多看一眼。**不影响编译、不影响运行、不影响性能**（编译器会忽略没用的 import）。

---

## 四、一个真正的隐患（不是这次的问题，但要知道）

```java
static int max(int[] a) {
    int max = a[0];      // ← 如果 a 是空数组，这里直接崩
    ...
}
```

**如果传进来的是 `new int[0]`（长度为 0 的数组），`a[0]` 会抛 `ArrayIndexOutOfBoundsException`。**

实测（我跑了）：

```
Exception in thread "main" java.lang.ArrayIndexOutOfBoundsException: Index 0 out of bounds for length 0
```

**这个不用现在修**，因为题目不会传空数组。但**要知道它存在**——以后写给别人用的方法，第一行该是：

```java
if (a == null || a.length == 0) {
    return 0;   // 或者抛异常，看业务需求
}
```

---

## 五、总结

**这次是真写熟了。**

- 4 个闭卷方法全对，没有翻 Day18
- 3 道新题全对，`passCount` 自己拆的
- 边界数据我补跑，全对
- 唯一的问题是多了个没用的 import，删掉即可

**对比 Day18**：那天 `add` 写成了读键盘、方法名首字母大写、边界数据没跑。今天这三类问题一个都没有。

**明天的闭卷测试，你可以放心了。**

---

## 六、小提醒

`main` 里的测试数据，你写的是：

```java
System.out.println(contains(a, 5));   // 只测了 false 的情况
System.out.println(countOf(b, 5));    // 只测了 0 的情况
```

**注释里写了「已试过其它值」，这个习惯好**——说明你确实跑了多组，只是把结果留了个代表。

**但下次建议：把关键的几个一起打出来，别只留一个。** 比如：

```java
System.out.println(contains(a, 9) + " " + contains(a, 5) + " " + contains(a, 3));
```

**这样看输出的时候一眼能看出对不对，不用回忆「刚才试的是哪个」。**
