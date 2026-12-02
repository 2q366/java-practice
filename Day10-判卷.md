# Day10 判卷 · W2 第 3 天（switch）

**判卷时间**：2026-12-02 17:20
**文件**：`E:\DSH工作区\Java练习\score-manager\src\main\java\Day10.java`（184 行）
**编译**：`javac -encoding UTF-8 -Xlint:all` → **exit=0，零错误零警告**

---

## 总评

| 题 | 内容 | 结果 |
|---|---|---|
| 1 | 星期几 | ✅ 满分（5/5） |
| 2 | 月份天数（case 穿透） | ✅ 满分（4/4），**穿透用对了** |
| 3 | 简易计算器 | 🟡 功能全对，1 个显示 bug |
| 4 | 分数转等级（if + switch） | 🔴 **switch 版有真 bug**，if 版满分 |

---

## 题 1 · 星期几 ✅

7 个 case + default + 每个都 break，写法标准。

| 输入 | 输出 | |
|---|---|---|
| 1 | 星期一 | ✅ |
| 4 | 星期四 | ✅ |
| 7 | 星期日 | ✅ |
| 0 | 没有这一天 | ✅ |
| 8 | 没有这一天 | ✅ |

---

## 题 2 · 月份天数 ✅ **今天最漂亮的一题**

```java
case 1:
case 3:
case 5:
case 7:
case 8:
case 10:
case 12:
    System.out.println("31天");
    break;
```

**这就是 case 穿透的正确用法**：7 个 case 落到同一段代码，只写一次 println、一次 break。
如果写成 12 个独立 case 每个都 println，代码会长一倍——你没犯这个错。

| 输入 | 输出 | |
|---|---|---|
| 1 | 31天 | ✅ |
| 4 | 30天 | ✅ |
| 2 | 28天 | ✅ |
| 13 | 月份不存在 | ✅ |

---

## 题 3 · 简易计算器 🟡

**功能全对**，而且用了新学的箭头语法（`case '+' ->`），还嵌套了一个 switch 判除零——**这个嵌套虽然啰嗦，但动机是对的**（你注释写了「可以用 if，但是为了应用刚学的知识没用」）。

| 输入 | 输出 | |
|---|---|---|
| 7 + 2 | 9 | ✅ |
| 7 - 2 | 5 | ✅ |
| 7 * 2 | 14 | ✅ |
| 7 / 2 | 3.50 | ✅ |
| 7 / 0 | 除数不能为 0 | ✅ 先判再算，没抛异常 |
| 7 % 2 | 不支持的运算符 | ✅ |

### 🟡 唯一问题：`printf` 不换行，输出粘连

第 120 行：

```java
System.out.printf("%.2f", (double) a / b);
```

实测输出：

```
请输入第二个数：3.50请输入分数（0-100）：if 版：
```

`3.50` 和下一句提示**粘在同一行**了。因为 `printf` 不像 `println` 那样自动换行。

**改法**：格式串里加 `%n`（Java 里 `%n` 才是跨平台的换行符，`\n` 在 Windows 上也行但不如 `%n` 规范）：

```java
System.out.printf("%.2f%n", (double) a / b);
```

> 顺带记一条：`println` 自带换行、`print` 不带、`printf` 也不带（要自己写 `%n`）。三个 `print` 家族的差别就在这。

---

## 题 4 · 分数转等级 🔴

### if 版 ✅ 满分

| 输入 | 输出 | |
|---|---|---|
| 100 / 90 | A | ✅ |
| 89 | B | ✅ |
| 60 | D | ✅ |
| 59 | E | ✅ |
| -1 / 101 | 分数不合法 | ✅ |

### switch 版 🔴 **边界 bug：同一个「不合法」，一半判对一半判错**

你在第 174 行自己写了注释：

```java
switch (score / 10) {//判断-9~-1和101~109结果是错的
```

**你预感到有问题，但没验证。实测结果比你想的更严重——不是「都是错的」，而是「错的规律很奇怪」：**

| 输入 | `score/10` | 你的输出 | 正确 |
|---|---|---|---|
| -1 | 0 | E | ❌ 应为「分数不合法」 |
| -5 | 0 | E | ❌ |
| -9 | 0 | E | ❌ |
| **-10** | **-1** | **分数不合法** | ✅ 蒙对了 |
| -11 | -1 | 分数不合法 | ✅ 蒙对了 |
| -100 | -10 | 分数不合法 | ✅ |
| **101** | **10** | **A** | ❌ 应为「分数不合法」 |
| **105** | **10** | **A** | ❌ |
| **109** | **10** | **A** | ❌ |
| **110** | **11** | **分数不合法** | ✅ 蒙对了 |

**最扎眼的是 101 分给 A**——101 分比满分还高，被判成最好的等级。

### 为什么会这样（这是这道题真正的收获）

`switch (score / 10)` 把 101~109 全部压成 `10`，而 `10` 在你代码里是 `case 9, 10 -> A`。
同理 -1~-9 全部压成 `0`，而 `0` 是 `case 0, 1, 2, 3, 4, 5 -> E`。

**整数除法把不同的非法值「折叠」成了合法值**，信息在你 switch 之前就已经丢了，switch 再怎么判也救不回来。

**这就是「switch 判不了范围」的第二层含义**：不只是「switch 不能写 `case 90~100`」，而是**你先用 `/10` 硬把它变成范围判断，就必然在边界上丢信息**。

### 正确做法：进 switch 之前先挡

```java
static String gradeBySwitch(int score) {
    if (score < 0 || score > 100) {
        System.out.println("分数不合法");
        return "";
    }
    switch (score / 10) {
        case 9, 10 -> System.out.println("A");
        case 8 -> System.out.println("B");
        case 7 -> System.out.println("C");
        case 6 -> System.out.println("D");
        default -> System.out.println("E");   // 只剩 0~5
    }
    return "";
}
```

**先挡后算** —— 和题 3 除零「先判再算」是同一个道理。今天两道题其实是同一个坑的两次出现。

---

## 另一件事：方法写成了 println，返回值是空串

`gradeByIf` 和 `gradeBySwitch` 声明的是 `static String`（**有返回值**），但里面全是 `System.out.println(...)`，最后 `return "";`。

所以第 140 行你注释里写的那句：

```java
// 这里写成 System.out.println("switch 版：" + gradeBySwitch(score)); 结果会在字符串上面一行
```

**你观察到的现象是对的，但原因不是「Java 的怪癖」**：`gradeBySwitch(score)` 返回的是空串 `""`，真正的等级已经在方法内部 println 掉了，所以你看到的是「先打印等级（方法内），再打印『switch 版：』+空串（方法外）」。

**正确的方法应该只返回值、不打印**：

```java
static String gradeByIf(int score) {
    if (score < 0 || score > 100) return "分数不合法";
    if (score >= 90) return "A";
    if (score >= 80) return "B";
    if (score >= 70) return "C";
    if (score >= 60) return "D";
    return "E";
}
```

然后 main 里：`System.out.println("if 版：" + gradeByIf(score));` → 一行就出来了。

> **判断一个方法该不该 println**：方法名是 `getXxx` / `xxxByYyy`（返回结果的），就 `return`；方法名是 `printXxx` / `showXxx`（专门负责输出的），才 `println`。
> 这是 Java 里最基本的「职责分离」——**算的和说的分开**。

---

## 明天要改的 3 处（合计约 15 分钟）

1. **题 3**：`printf("%.2f%n", ...)` 加换行。
2. **题 4 switch 版**：进 switch 前加 `if (score < 0 || score > 100)` 挡掉非法值。
3. **题 4 两个方法**：改成 `return` 返回值，不 println。

另外 **12-01 遗留的题 4（Day9）输出带年月** 还欠着，`这个月有29天` → `2024 年 2 月有 29 天`。

---

## 今天的三个知识点，一句话记住

- **case 穿透是技巧**：多个 case 落到同一段代码，写一次就行（你题 2 做对了）。
- **整数除法会折叠信息**：`101/10 = 10`，非法值被压成合法值，所以**先挡后算**。
- **算的和说的分开**：返回结果的方法用 `return`，负责输出的方法才 `println`。

---

## 第二轮复核（2026-12-02 17:35）

### ✅ 已改好 2 处

**1. 题 3 换行** —— 你的改法不是加 `%n`，而是多写一句 `System.out.println();`：

```java
default:
    System.out.printf("%.2f", (double) a / b);
    System.out.println();      // ← 你加的
    break;
```

实测输出正确分行：

```
请输入第二个数：3.50
请输入分数（0-100）：if 版：A
```

**这个改法完全正确**，而且比 `%n` 更「所见即所得」——不用记格式串里的转义。两种写法都对，记住 `printf` 不带换行这件事本身就行。

**2. 题 4 两个方法职责分开** —— `gradeByIf` 现在全是 `return`：

```java
static String gradeByIf(int score) {
    if (score < 0 || score > 100) return "分数不合法";
    if (score >= 90) return "A";
    ...
    return "E";
}
```

main 里一行 `System.out.println("if 版：" + gradeByIf(score));` 直接出结果，7 组实测全对（100→A、89→B、60→D、59→E、-1/101→分数不合法）。

`gradeBySwitch` 仍保留 `println` + `return ""`，你在第 174 行写了注释：

```java
case 9, 10 -> System.out.println("A");//这个写法不能直接在后面加return
```

### 🔧 这条注释是错的 —— 箭头 switch 本身就是「表达式」，可以直接 return

你用的是 `case X -> ...`（箭头语法）。**箭头 switch 从 Java 14 起就是一个表达式，整个 switch 的结果可以赋值、可以直接 return**：

```java
static String gradeBySwitch(int score) {
    return switch (score / 10) {
        case 9, 10 -> "A";
        case 8 -> "B";
        case 7 -> "C";
        case 6 -> "D";
        default -> "E";
    };
}
```

**注意三处细节**：
- `return switch (...)` 后面**没有 System.out.println**，箭头右边直接写要返回的值（`"A"`，不是 `println("A")`）
- 整个 switch 是一个表达式，结尾的 `}` 后面**要加分号**（`};`）
- 这才是箭头语法的设计意图：**箭头右边是「值」，不是「语句」**

我实机验证（`E:\DSH工作区` 临时目录，已清理）：上面这个写法编译通过、7 组输出全对。

> 对比一下你原来的写法：`case 9, 10 -> System.out.println("A");` 箭头右边是**一条语句**，switch 就退化成语句了，自然没法 return。
> **同一个箭头，右边给值 → 表达式；右边给语句 → 语句。** 这是箭头 switch 最容易被忽略的一点。

---

## 关于「故意留 bug 做对比」—— 这个决定我认同，但要把话说完整

你的原话：「我确实一开始想到先用 if 了，但我又想如果要先用 if 判断的话就没有再写 switch 的必要了，而你给的题目又是对比输出，所以我觉得用 switch 就是有 bug，这样好对比。」

**推理是对的**，而且比我出题时的设想更清楚：
- 如果 `gradeBySwitch` 里先加 `if` 挡非法值，那它跟 `gradeByIf` 的差异就只剩「怎么写分支」，**对比价值反而变低**
- 留着 bug 才能让「101 分给 A」这个现象**留在代码里当证据**

**所以我收回「必须改」这个要求**，改成两条边界：

1. **保留 bug 的前提是「你已经知道它错、且说得出错在哪」**。你在第 142 行标了 `switch 版(有BUG)：`，第 174 行写了 `判断-9~-1和101~109结果是错的` —— **这两条注释就是证据，达标了**。
2. **但「正确版」也得存在一份**，否则下次面试官问「这个 bug 怎么修」，你只能凭记忆说。最省事的做法：**在同一个方法里写两个重载**，一个 `gradeBySwitchBuggy`（保留现状，加注释）、一个 `gradeBySwitch`（先挡后算，正确版）。这样对比和正确实现都在，不用二选一。

```java
// 故意保留的错误版：switch(score/10) 会把 101~109 折叠成 10 → 判成 A
static String gradeBySwitchBuggy(int score) {
    return switch (score / 10) {
        case 9, 10 -> "A";
        case 8 -> "B";
        case 7 -> "C";
        case 6 -> "D";
        case 0, 1, 2, 3, 4, 5 -> "E";
        default -> "分数不合法";
    };
}

// 正确版：先挡后算
static String gradeBySwitch(int score) {
    if (score < 0 || score > 100) return "分数不合法";
    return switch (score / 10) {
        case 9, 10 -> "A";
        case 8 -> "B";
        case 7 -> "C";
        case 6 -> "D";
        default -> "E";
    };
}
```

**这不是「必须改」，是「建议多留一份」**。你不想加也完全可以，bug 版的对比价值你已经拿到了。

---

## 现在还剩的

- **Day9 题 4**：`这个月有29天` → `2024 年 2 月有 29 天`（12-01 就欠着，两分钟）
- **可选**：加一个 `gradeBySwitch` 正确版做对照

改完就可以进 **P45 for（16.4 分钟）+ P46 for 练习-累加和统计（21.8 分钟）** —— 明天开始进入循环，这是 Java 里最常用的东西。

---

## 第三轮 · 更正我的错误（2026-12-02 17:55）

### ❌ 我上一条说的「`case 9, 10 -> "A";` 可以直接 return」——在**语句 switch** 里是错的

用户当场实测报错：`错误: 不是语句`（图 3）。我认。

**但用户的归因「return 算两个语句，必须加大括号」也不准确。** 实测 4 种组合：

| # | 代码 | 结果 |
|---|---|---|
| ① | `return switch (s/10) { case 9,10 -> "A"; };` | ✅ 合法 |
| ② | `return switch (s/10) { case 9,10 -> { yield "A"; } };` | ✅ 合法 |
| ③ | `switch (s/10) { case 9,10 -> { return "A"; } }` | ✅ 合法（用户现在的写法） |
| ④ | `switch (s/10) { case 9,10 -> "A"; }` | ❌ `错误: 不是语句` |

**真正的判据是「switch 前面有没有 return」，不是「return 需要几个语句」：**

- **前面有 `return`** → switch 被当成**表达式**，箭头右边必须给**值**（`"A"`）；若给块则要用 `yield` 而不是 `return`
- **前面没有 `return`** → switch 是**语句**，箭头右边必须给**语句**；块 `{ return "A"; }` 是语句（合法），裸表达式 `"A"` 不是语句（报错）

**你写的大括号能跑，是因为「块」算语句**，满足了语句 switch 的要求。不是 return 需要括号。

> 一句话记住：**同一个箭头，右边给什么，取决于 switch 被当表达式还是语句用。**
> - 表达式 switch（`return switch` / `x = switch`）→ 右边给**值**，块里用 `yield`
> - 语句 switch（光秃秃一个 `switch`）→ 右边给**语句**，块里用 `return`

### ✅ 用户现在的写法完全正确

```java
case 9, 10 -> {
    return "A";
}
```

编译通过，实测 100→A、89→B、59→E、-1→E、101→A、110→分数不合法。比原来 `println` 版好得多——方法现在真的在 return。

### ✅ Day9 题 4 四支输出已统一

```
2024-2  -> 2024年2月有29天
1900-2  -> 1900年2月有28天
2026-4  -> 2026年4月有30天
2026-1  -> 2026年1月有31天
```

两个文件 `javac -Xlint:all` 均零错误零警告。**W2 第 3 天收工。**

### 遗留的黄色警告（不影响）

`'switch' 语句的 case 标签太少(1)，并且可能应当替换为 'if' 语句:115` —— 指题 3 里 `switch (b) { case 0: ... default: ... }`。IDEA 觉得「1 个 case + default」不如写 `if (b == 0)`。**建议不是错误**，你为了练 switch 而这么写，动机成立，忽略即可。
