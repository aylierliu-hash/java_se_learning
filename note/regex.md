[TOC]

# 基础语法

在此之前先说明一下，正则表达式，也就是是**Regular Expression**，简称**Regex**，本质上是一种用于描述**字符串匹配规则**的表达式。

它本身不负责生成字符串，也不负责修改字符串，而是**描述**什么样的字符串符合**要求**。

## 普通字符

最简单的正则表达式就是普通字符

> 对，一个字符串本身同样也可以表示符合自身的标准

例如

```java
String regex = "abc";
```

它可以匹配`abc`，除此之外什么都不行

注意：默认情况下英语大小写有区分

## 字符类`[]`

方括号表示字符**集合**

> 注意是一个集合，而且是**单个字符**，不过之后有方法让它变长

```java
[abc]
```

表示匹配 `a`、`b`、`c` 中的任意一个字符。

还可以使用连字符表示范围：

| 正则          | 含义               |
| ------------- | ------------------ |
| `[a-z]`       | 任意小写英文字母   |
| `[A-Z]`       | 任意大写英文字母   |
| `[0-9]`       | 任意数字           |
| `[a-zA-Z]`    | 任意大小写英文字母 |
| `[a-zA-Z0-9]` | 任意英文字母或数字 |

注意这里，由于表示的一定是单个字符，所以可以像最后两条一样，不同范围直接贴在一起放

> 想不明白就看看`[abc]`，这个在表达`a`、`b`、`c` 也没有粘上对吧

## 字符类取反`[^...]`

类似于逻辑中的“非”

> 这里特别注意，是在`[]`中，也就是字符集合中使用，才表示取反的意思，在外，`^`

```java
[^abc]
```

表示匹配一个不是 `a`、`b`、`c` 的字符。

```java
[^0-9]
```

表示一个非数字的字符

## 预定义字符类

简单来说就是常见的字符集合打包起来了，类似于数学里的`自然数N、整数Z`

| 正则 | 含义       | 大致等价于             |
| ---- | ---------- | ---------------------- |
| `\d` | 数字       | `[0-9]`                |
| `\D` | 非数字     | `[^0-9]`               |
| `\w` | 单词字符   | `[a-zA-Z_0-9]`         |
| `\W` | 非单词字符 | `[^a-zA-Z_0-9]`        |
| `\s` | 空白字符   | 空格、制表符、换行符等 |
| `\S` | 非空白字符 | `\s` 的反义            |

`.` 匹配任意一个字符（除换行外）



# 数量限定符`{number}`

之前说了，`[]`表示单个字符，如果想要匹配多个字符（字符串）呢？

这就要用到数量限定符。

| 符号    | 含义        | 示例     |
| ------- | ----------- | -------- |
| `*`     | 0 次或多次  | `a*`     |
| `+`     | 1 次或多次  | `a+`     |
| `?`     | 0 次或 1 次 | `a?`     |
| `{n}`   | 恰好 n 次   | `a{3}`   |
| `{n,}`  | 至少 n 次   | `a{3,}`  |
| `{n,m}` | n 到 m 次   | `a{3,5}` |

举例

```java
a{3}
```

可以匹配`aaa`

```java
a{3,5}
```

可以匹配

```
aaa
aaaa
aaaaa
```

## 数量限定符的规则

一般是左结合的

```java
[abc]{3}
```

表示连续匹配 3 个字符，每个字符都可以是 `a`、`b`、`c` 中的任意一个。

可以匹配

```
abc
aaa
cba
```

不能匹配

```
ab
abcd
```

# 边界匹配符：`^`和`$`

边界，也就是管首尾的

| 符号 | 含义       |
| ---- | ---------- |
| `^`  | 字符串开头 |
| `$`  | 字符串结尾 |

举例：

```java
^abc
```

可以匹配

```java
abcdef
abc123
```

类似的，

```
abc$
```

可以匹配

```
123abc
helloabc
```

## 注意1

如果是

```
^abc$
```

就表示整个字符串必须恰好是 `abc`。

> 相当于首尾都掐住了

## 注意2

如果没有起点和终点的标记，对于Java中的一些代码，可能会反复匹配

不过呢，对于`matches()`，它自带首尾符号`^$`

```java
package com.itheima.regexDemo;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class RegexDemo8 {
    static void main(String[] args) {
        String str = "abc123def";

        System.out.println(str.matches("\\d"));//false
        System.out.println(str.matches("^\\d$"));//false

        Pattern pattern = Pattern.compile("\\d");
        Matcher matcher = pattern.matcher(str);
        System.out.println(matcher.find());//true
    }
}

```



# 分组`()`

就是括号，不过呢比较容易和单个字符集合弄混，注意区分

例如

```java
(ab){3}
```

可以匹配`ababab`，其他都匹配不上

可以从下面这个例子感受为什么要有括号

如果是

```java
ab{3}
```

则匹配`abbb`，和前一个完全不一样

## *非捕获分组

> 这里的区分主要在代码上才能看出来

前面我们讲的是普通分组，还有一种分组，叫非捕获分组

```java
(?:ab)
```

区别在于：

- `(ab)`：普通分组，会保存匹配到的内容，方便后续引用。
- `(?:ab)`：非捕获分组，只负责组合，不保存匹配内容。

## 捕获

这里的捕获是什么意思呢？

其实就是正则表达式中的一个匹配条件，对被检测字符串进行匹配的时候，会返回被检测符号条件的部分，

> 比如对`abab`，用`(ab)+`去匹配，则会两次捕获到`ab`，
>
> 然后返回最后一次捕获到的`ab`，也就是字符串末尾的`ab`

如果有多个符合条件的部分，则返回最后一个符合条件的部分

> 比如对于`abcde`，用`([a-z])+`，则每个字母都会捕获到，最后返回的是`e`

### 捕获的顺序

按照左括号 `(` 在正则表达式中出现的先后顺序，从左到右编号。

#### 举例

`((ab)(cd))`，其捕获组分别为

```java
(       最外层：捕获组 1
  (ab)  内层：捕获组 2
  (cd)  内层：捕获组 3
)
```

`(a(b(c)))`，其捕获组为

![image-20261213164159168](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20261213164159168.png)

### 代码中的捕获

```java
public class RegexDemo2 {
    static void main(String[] args) {
        Pattern pattern = Pattern.compile("([a-z])+");
        Matcher matcher = pattern.matcher("abc");

        if (matcher.find()) {
            System.out.println(matcher.group(0)); //abc
            System.out.println(matcher.group(1)); //c
        }
    }
}
```

这里通过`matcher`对象的成员变量`groups`，获取捕获对象

`group(0)`：获取最近一次匹配成功的完整匹配内容

`group(n)`：`第n个捕获组`所捕获的最后一个符合条件的字符串，其顺序按照捕获组顺序排

> 这里的代码没看懂没关系，接下来就讲

## 正则表达式代码使用

> 虽然这个位置有点怪，但是顺延了以上的内容

Java中有两种使用正则表达式的方法

### 方法一：创建`pattern`对象

> 比较教科书规范的使用方法

`Pattern`是Java中专门用来表示正则表达式的类，在`java.util.regex.Pattern`中

该类有一个静态方法`compile()`，接收一个正则表达式的字符串编译成一个`Pattern`对象

```java
Pattern pattern = Pattern.compile("([a-z])+");
```

`Matcher`负责使用`Pattern`提供的规则，对指定字符串进行匹配操作，在`java.util.regex.Matcher`，

更具体一点，它保存了被检测字符和对应规则，至于想要使用什么匹配方式，获取什么结果，可以通过其对象来获取，

最经典的，`pattern`对象使用`matcher()`方法，`matcher`对象返回当前被检测字符串是否符合对应规则

![使用matches()方法检测是否匹配](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20261214153437501.png)

#### `Matcher`详解

不过呢，对于这个`matcher`还有很多不同的方法

##### 匹配方法：返回`boolean`

| 方法          | 作用                       | 匹配要求                     |
| ------------- | -------------------------- | ---------------------------- |
| `find()`      | 寻找下一段符合条件的内容   | 可以在字符串中间查找         |
| `matches()`   | 检查整个字符串是否符合规则 | 必须完全匹配                 |
| `lookingAt()` | 检查字符串开头是否符合规则 | 必须从开头匹配，不要求到结尾 |

##### 获取匹配结果的方法：要求至少成功执行一次匹配操作才可以使用

> 否则抛异常

| 方法           | 作用                               |
| -------------- | ---------------------------------- |
| `group()`      | 获取整个匹配结果，部分匹配即可     |
| `group(0)`     | 获取整个匹配结果，等价于 `group()` |
| `group(n)`     | 获取第 n 个捕获组，超出范围抛异常  |
| `groupCount()` | 获取捕获组的数量                   |

捕获组会去反复匹配，通常只保留最后一次捕获的内容

```java
package com.itheima.regexDemo;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class RegexDemo2 {
    static void main(String[] args) {
        Pattern pattern = Pattern.compile("([a-z])+(\\d)+");
        Matcher matcher = pattern.matcher("abc123def456ghi789*****");

        while (matcher.find()) {
            System.out.println("整体：" + matcher.group(0));
            System.out.println("字母组：" + matcher.group(1));
            System.out.println("数字组：" + matcher.group(2));
        }
    }
}
```

```java
D:\Java\jdk-25.0.1\bin\java.exe "-javaagent:D:\idea\IntelliJ IDEA 2026.2.1\lib\idea_rt.jar=64104" -Dfile.encoding=UTF-8 -Dsun.stdout.encoding=UTF-8 -Dsun.stderr.encoding=UTF-8 -classpath D:\java_course\java_se_learning\code\out\production\day18-code com.itheima.regexDemo.RegexDemo2
整体：abc123
字母组：c
数字组：3
整体：def456
字母组：f
数字组：6
整体：ghi789
字母组：i
数字组：9
```

比如这里，可以看到指针的移动，捕获组为`([a-z])`和`(\\d)`

第一次循环匹配上了`abc123`，由于捕获组这里是单个字符捕获，而且又是重复捕获，所以分别获取了c和3

捕获组也可以是多个字符，看下方对比，我们将第一个捕获组指定长度为2

```java
Pattern pattern = Pattern.compile("([a-z]{2})+(\\d)+");
```

```java
D:\Java\jdk-25.0.1\bin\java.exe "-javaagent:D:\idea\IntelliJ IDEA 2026.2.1\lib\idea_rt.jar=55688" -Dfile.encoding=UTF-8 -Dsun.stdout.encoding=UTF-8 -Dsun.stderr.encoding=UTF-8 -classpath D:\java_course\java_se_learning\code\out\production\day18-code com.itheima.regexDemo.RegexDemo2
整体：bc123
字母组：bc
数字组：3
整体：ef456
字母组：ef
数字组：6
整体：hi789
字母组：hi
数字组：9
```

于是结果就发生了改变

##### 获取匹配位置的方法

| 方法       | 作用                                        |
| ---------- | ------------------------------------------- |
| `start()`  | 获取整个匹配结果的起始索引                  |
| `end()`    | 获取整个匹配结果的结束索引（不包含该位置）  |
| `start(n)` | 获取第 n 个捕获组的起始索引                 |
| `end(n)`   | 获取第 n 个捕获组的结束索引（不包含该位置） |

```java
Pattern pattern = Pattern.compile("([a-z]+)(\\d+)");
Matcher matcher = pattern.matcher("abc123");

if (matcher.find()) {
    System.out.println(matcher.start()); // 0
    System.out.println(matcher.end());   // 6

    System.out.println(matcher.start(1)); // 0
    System.out.println(matcher.end(1));   // 3

    System.out.println(matcher.start(2)); // 3
    System.out.println(matcher.end(2));   // 6
}
```

![image-20261214210048727](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20261214210048727.png)

##### 重置matcher状态的方法

| 方法            | 作用                                           |
| --------------- | ---------------------------------------------- |
| `reset()`       | 重置匹配状态和搜索位置，重新从输入区域开头开始 |
| `reset(String)` | 更换待匹配字符串，并重置匹配状态               |

非常重要，毕竟find()会改变匹配位置

##### 总结

了解图及代码内容即可

![regex举例.drawio](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/regex%E4%B8%BE%E4%BE%8B.drawio.png)

```java
package com.itheima.regexDemo;

import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class RegexDemo6 {
    static void main(String[] args) {
        Pattern pattern = Pattern.compile("(\\d+)");
        Matcher matcherLetterNumber = pattern.matcher("abc123def");
        Matcher matcherNumberLetter = pattern.matcher("123abc456");
        Matcher matcherPureLetter = pattern.matcher("abc");
        Matcher matcherPureNumber = pattern.matcher("123");

        ArrayList<Matcher> list = new ArrayList<>();
        list.add(matcherLetterNumber);
        list.add(matcherNumberLetter);
        list.add(matcherPureLetter);
        list.add(matcherPureNumber);

        ArrayList<String> nameList = new ArrayList<>();
        nameList.add("abc123abc");
        nameList.add("123abc123");
        nameList.add("abc");
        nameList.add("123");


        for (Matcher matcher : list) {
            System.out.println("====== " + nameList.get(list.indexOf(matcher)) + " ======");

            System.out.println("====== find ======");
            System.out.println(matcher.find());
            System.out.println(matcher.find());
            System.out.println(matcher.find());

            matcher.reset();

            System.out.println("====== matches ======");
            System.out.println(matcher.matches());

            matcher.reset();

            System.out.println("====== lookingAt ======");
            System.out.println(matcher.lookingAt());
        }

        System.out.println("+++++++++++++++++++++++++++++++++");


        for (Matcher matcher : list){
            matcher.reset();
            if(matcher.find()){
                matcher.reset();
                while (matcher.find()) {
                    System.out.println("====== " + nameList.get(list.indexOf(matcher)) + " ======");
                    System.out.println("====== group ======");
                    System.out.println(matcher.group(0));
                    System.out.println(matcher.group(1));

                    System.out.println("====== start & end ======");
                    System.out.println(matcher.start());
                    System.out.println(matcher.end());
                    
                }
            }
        }

    }
}

```

```java
D:\Java\jdk-25.0.1\bin\java.exe "-javaagent:D:\idea\IntelliJ IDEA 2026.2.1\lib\idea_rt.jar=49735" -Dfile.encoding=UTF-8 -Dsun.stdout.encoding=UTF-8 -Dsun.stderr.encoding=UTF-8 -classpath D:\java_course\java_se_learning\code\out\production\day18-code com.itheima.regexDemo.RegexDemo6
====== abc123abc ======
====== find ======
true
false
false
====== matches ======
false
====== lookingAt ======
false
====== 123abc123 ======
====== find ======
true
true
false
====== matches ======
false
====== lookingAt ======
true
====== abc ======
====== find ======
false
false
false
====== matches ======
false
====== lookingAt ======
false
====== 123 ======
====== find ======
true
false
false
====== matches ======
true
====== lookingAt ======
true
+++++++++++++++++++++++++++++++++
====== abc123abc ======
====== group ======
123
123
====== start & end ======
3
6
====== 123abc123 ======
====== group ======
123
123
====== start & end ======
0
3
====== 123abc123 ======
====== group ======
456
456
====== start & end ======
6
9
====== 123 ======
====== group ======
123
123
====== start & end ======
0
3

进程已结束，退出代码为 0

```

### 方法二：通过`String`调用

如果我们只是偶尔希望判断以下某个字符串是否符合，可以直接使用`String`的`matches()`方法

```java
public class RegexDemo3 {
    static void main(String[] args) {
        String str = "helloworld";
        boolean result = str.matches("[a-z]+");
        System.out.println(result);//true
    }
}
```

底层还是创建`Pattern和Matcher对象`，不过Java自行做完了

![image-20261214211129030](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20261214211129030.png)

`String`每调用一次就会创建一次对象，所以如果是大量比较还是建议使用方法一

## 分组可以嵌套

和数学差不多

# 零宽断言

## 普通匹配和条件检查

假设我们现在希望有这样一条正则表达式，代表两个要求

1. 字符串中必须存在小写字母。
2. 字符串中必须存在数字。

如果使用之前学的，也就是普通匹配，只能写出类似于

```java
[a-z].*[0-9]
```

这样的式子，但是，它暗含一个要求，就是“小写字母出现在数字前面”

也就是说`123abc`却通过不了

------

问题在于什么呢？普通匹配是有顺序的，对于这种没有顺序的，难以符合要求

这时我们就可以使用正向先行断言

## 正向先行断言的规则

```java
(?=条件)
```

正向先行断言，或者说先行断言怎么理解呢？

之前我们说普通匹配是有顺序，现在我们换一种角度去理解

来假想一下，正则表达式开始匹配的地方是由一个指针决定的

在普通匹配中，表达式匹配一个部分，指针就移动对应的部分

例如如下，匹配`abc`

![普通匹配](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20261213112510792.png)

这样匹配完了，被检测的字符串只剩下`def`

在（正向）先行断言中，断言匹配一个部分，指针不动

![（正向）先行断言](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20261213112603172.png)

判断完了`abc`，被检测是字符串不变，还是原来的`abcdef`

------

这种指针位置不变，没有消耗被检测的字符串，

或者说，只检查，不进行匹配，不占据字符串中任何字符位置，就是所谓的“零宽”

## 正向先行断言举例

```java
(?=.*[a-z])
```

这是一个常见的正向先行断言，拆开来看

| 部分      | 含义                    |
| --------- | ----------------------- |
| `(?=...)` | 正向先行断言            |
| `.*`      | 任意字符出现 0 次或多次 |
| `[a-z]`   | 任意一个小写英文字母    |

也就是说“从前向后，后面的字符串至少存在一个小写英文字母”

重点在于`.*`，这样就没有限制后面出现的英文字母必须在什么位置

## 正向先行断言可以多个使用

例如

```java
(?=.*[a-z])(?=.*[0-9])
```

这就是检查这个字符串中至少一个小写英语字母，至少一个数字

这就满足了这章开头想实现的效果

## 注意区分

注意区分正向断言和普通的捕获组以及非捕获组

| 表达式    | 作用                               |
| --------- | ---------------------------------- |
| `(abc)`   | 真正匹配并捕获 `abc`               |
| `(?:abc)` | 真正匹配 `abc`，但不捕获           |
| `(?=abc)` | 只检查后面是否是 `abc`，不消耗字符 |

## 负向先行断言

基本是就是加了个非

**检查后面的内容是否不满足指定条件。**

`(?!abc)`表示当前位置后面不能是 `abc`。

# 特殊字符和转义

转义，转换意思，**让某些字符获得特殊含义，或者让我们能够表示一些不方便直接书写的字符。**

在正则表达式中，有自己的转义规则，即预定义字符类，例如`\d`。实际上就是一个字母`d`，而`\`代表这个`d`不是普通的字符串`d`，而是需要特殊翻译的，也就是数字字符

在Java中，也有自己的转义规则，比如`\n`。表示不是一个普通的字母`n`，是需要翻译的，也就是换行符

那么，如果在Java中直接写`\d`，那么Java使用自己的转义规则，就无法正确理解这个正则表达式。Java会以为其中的`\`是表示接下来的字符需要转义，于是只能获取`d`。所以我们需要给`\`加上一个**`\`用来保留我们的`\`**

![image-20261215100759777](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20261215100759777.png)

![image-20261215101009615](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20261215101009615.png)

# 拆解例子

```java
String regex = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[^a-zA-Z\\d\\s])\\S{8,16}$";
```

去掉Java转义的部分

```java
^(?=.*[a-z])(?=.*[A-Z])(?=.*\d)(?=.*[^a-zA-Z\d\s])\S{8,16}$
```

## 第一部分

`^`表示从开头匹配

## 第二部分

一堆正向先行断言

`(?=.*[a-z])(?=.*[A-Z])(?=.*\d)`

表示只少一个小写字母、一个大写字母和一个数字

`(?=.*[^a-zA-Z\d\s])`

表示匹配一个字符，其非字母或数字或空白字符

## 第三部分

`\S{8,16}$`

`\S`表示一个非空白的字符。`{8, 16}`连续匹配8-16次，`$`并结束（后面不能再有别的东西了，匹配完这个部分就到结尾了）

这个部分不是先行断言，所以是消耗字符的匹配，

也就是说，以上要求实际上就是说“**整个字符串由 8～16 个非空白字符组成，并且在字符串结尾结束**”

















