![学习路线参考](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260527131324086.png)

![课程目录](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260527131427455.png)

![课程时长](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260527131500065.png)



# Day01-Java 入门

## Java 学习介绍

1. OOP
2. Java 核心知识点
   1. API
   2. 集合
   3. BIO
   4. NIO
   5. 多线程
   6. 网络编程
3. 斯坦福大学真题练习
4. 阿里巴巴的编码规范
5. 手写 Tomcat 服务器，虚拟机，算法，数据结构
6. 老师多年经验心得

## 人机交互

### 人机交互小故事

只有命令行

MS-DOS

XEROX--> 图形化界面

但是图形化界面

- 消耗内存
- 运行速度慢

### 打开 CMD

`win+r`

`cmd`

### 常用 CMD 命令

#### 盘符名称+冒号



# day09-面向对象综合训练

## 文字版格斗游戏



![image-20260524225317839](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260524225317839.png)

### 自行作答

```java
package com.itheima.test1;

public class Role {
    private String name;
    private int blood;

    public Role() {
    }

    public Role(String name, int blood) {
        this.name = name;
        this.blood = blood;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getBlood() {
        return blood;
    }

    public void setBlood(int blood) {
        this.blood = blood;
    }

    public void attack(Role attacker, Role target, int damage) {
        target.setBlood(target.getBlood()-damage);
        if(target.getBlood()<=0){
            System.out.println(attacker.getName()+"KO了"+target.getName());
        }else{
            System.out.println(attacker.getName() + "攻击了" + target.getName()+"造成了"+damage+"点伤害，"+target.getName()+"还剩下"+target.getBlood()+"点血");
        }
    }
}
```

### 参考答案

对象调用方法，在该方法内需要使用该对象调用别的方法，可以直接使用 this 关键字，**不用再将对象作为参数传入**

> - 具体体现为方法 `public void attack(Role1 target)` 仅有一个参数
> - 另外注意，血量不能低于 100，`remainBlood = remainBlood < 0 ?0 : remainBlood;`

```java
//参考答案：attack()方法改进
package com.itheima.test1;

import java.util.Random;

public class Role1 {
    private String name;
    private int blood;

    public Role1() {
    }

    public Role1(String name, int blood) {
        this.name = name;
        this.blood = blood;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getBlood() {
        return blood;
    }

    public void setBlood(int blood) {
        this.blood = blood;
    }

    public void attack(Role1 target){
        //计算造成的伤害
        Random random = new Random();
        int damage = random.nextInt(20)+1;

        //剩余血量
        int remainBlood = target.getBlood()-damage;
        remainBlood = remainBlood < 0 ?0 : remainBlood;
        target.setBlood(remainBlood);

        //使用this关键字
        System.out.println(this.getName() + "攻击了" + target.getName()+"造成了"+damage+"点伤害，"+target.getName()+"还剩下"+target.getBlood()+"点血");
    }
}
```

```Java
package com.itheima.test1;

public class RoleTest1 {
    static void main(String[] args) {
        Role1 r1 = new Role1("乔峰", 100);
        Role1 r2 = new Role1("鸠摩智", 100);

        while(true){
            r1.attack(r2);
            if(r2.getBlood()<=0){
                System.out.println(r1.getName()+"KO了"+r2.getName());
                break;
            }
            r2.attack(r1);
            if(r1.getBlood()<=0){
                System.out.println(r2.getName()+"KO了"+r1.getName());
                break;
            }
        }

    }
}
```

### 题目改进

![题目要求](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260525145311043.png)

在此之间，先来讲讲另一种输出语句：`souf`

```java
System.out.printf("");
使用方法和C中的差不多
没有换行效果
```



| 格式符  | 类型           | 示例           |
| ------- | -------------- | -------------- |
| %d      | 十进制整数     | int            |
| %f      | 浮点数         | float / double |
| %s      | 字符串         | String         |
| %c      | 字符           | char           |
| %b      | 布尔值         | boolean        |
| %x / %X | 十六进制整数   | int            |
| %o      | 八进制整数     | int            |
| %e / %E | 科学计数法     | double         |
| %n      | 平台独立换行符 | 无参数         |

------

```java
package com.itheima.test1_1;

import java.util.Random;

public class Role {
    private String name;
    private int blood;
    private char gender;
    private String face;//题目要求，长相随机

    //容颜：

    String[] boyfaces= {"风流俊雅","气宇轩昂","相貌英俊","五官端正","相貌平平","一塌糊涂","面目狰狞"};
    String[] girlfaces ={"美奂绝伦","沉鱼落雁","婷婷玉立","身材娇好","相貌平平","相貌简陋","惨不忍睹"};

    public Role() {
    }

    public Role(String name, int blood, char gender) {
        this.name = name;
        this.blood = blood;
        this.gender = gender;
        this.setFace();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getBlood() {
        return blood;
    }

    public void setBlood(int blood) {
        this.blood = blood;
    }

    public char getGender() {
        return gender;
    }

    public void setGender(char gender) {
        this.gender = gender;
    }

    public String getFace() {
        return face;
    }

    public void setFace() {
        Random random = new Random();
        int index = random.nextInt(girlfaces.length);
        if(gender == '女'){
            this.face = girlfaces[index];
        }else if(gender == '男'){
            this.face = boyfaces[index];
        }else{
            this.face = "默认面孔";
        }

    }

    //attack 攻击描述：
    String[] attacks_desc={
            "%s使出了一招【背心钉】，转到对方的身后，一掌向%s背心的灵台穴拍去。",
            "%s使出了一招【游空探爪】，飞起身形自半空中变掌为抓锁向%s。",
            "%s大喝一声，身形下伏，一招【劈雷坠地】，捶向%s双腿。",
            "%s运气于掌，一瞬间掌心变得血红，一式【掌心雷】，推向%s。",
            "%s阴手翻起阳手跟进，一招【没遮拦】，结结实实的捶向%s。",
            "%s上步抢身，招中套招，一招【劈挂连环】，连环攻向%s。"
    };

    //injured 受伤描述：
    String[] injureds_desc={
            "结果%s退了半步，毫发无损",
            "结果给%s造成一处瘀伤",
            "结果一击命中，%s痛得弯下腰",
            "结果%s痛苦地闷哼了一声，显然受了点内伤",
            "结果%s摇摇晃晃，一跤摔倒在地",
            "结果%s脸色一下变得惨白，连退了好几步",
            "结果『轰』的一声，%s口中鲜血狂喷而出",
            "结果%s一声惨叫，像滩软泥般塌了下去"
    };

    public void attack(Role target) {
        Random random = new Random();
        //随机获得攻击
        int indexAttack = random.nextInt(attacks_desc.length);
        System.out.printf(attacks_desc[indexAttack], this.name, target.name);

        //随机获得攻击值
        int damage = random.nextInt(20) + 1;
        target.setBlood((target.getBlood() - damage) < 0 ? 0 : target.getBlood() - damage);

        //受伤描述和血量对应
        int indexIngured = 0;
        int targetBlood = target.getBlood();
        if (targetBlood > 90) {
            indexIngured = 0;
        } else if (targetBlood > 80) {
            indexIngured = 1;
        } else if (targetBlood > 70) {
            indexIngured = 2;
        } else if (targetBlood > 60) {
            indexIngured = 3;
        } else if (targetBlood > 40) {
            indexIngured = 4;
        } else if (targetBlood > 20) {
            indexIngured = 5;
        } else if (targetBlood > 10) {
            indexIngured = 6;
        } else {
            indexIngured = 7;
        }
        System.out.printf(injureds_desc[indexIngured], target.name);
        System.out.println();
    }

    public void showInfo() {
        System.out.printf("姓名：%s，血量：%d，性别：%s， appearance：%s\n",getName(),getBlood(),getGender(),getFace());
    }

}
```

```java
package com.itheima.test1_1;

public class RoleTest {
    static void main(String[] args) {
        Role role1 = new Role("乔峰", 100, '男');
        Role role2 = new Role("鸠摩智", 100, '男');

        role1.showInfo();
        role2.showInfo();

        while(true){
            role1.attack(role2);
            if(role2.getBlood()<=0){
                System.out.println(role1.getName()+"KO了"+role2.getName());
                break;
            }
            role2.attack(role1);
            if(role1.getBlood()<=0){
                System.out.println(role2.getName()+"KO了"+role1.getName());
                break;
            }
        }
    }
}
```

## 两个对象的数组

![题目要求](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260525151003839.png)

### 自行作答

ptg 插件真好用 👍

```java
package com.itheima.test2;

public class Goods {
    private String id;
    private String name;
    private double price;
    private int store;

    public Goods() {
    }

    public Goods(String id, String name, double price, int store) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.store = store;
    }

    /**
     * 获取
     *
     * @return id
     */
    public String getId() {
        return id;
    }

    /**
     * 设置
     *
     * @param id
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * 获取
     *
     * @return name
     */
    public String getName() {
        return name;
    }

    /**
     * 设置
     *
     * @param name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * 获取
     *
     * @return price
     */
    public double getPrice() {
        return price;
    }

    /**
     * 设置
     *
     * @param price
     */
    public void setPrice(double price) {
        this.price = price;
    }

    /**
     * 获取
     *
     * @return store
     */
    public int getStore() {
        return store;
    }

    /**
     * 设置
     *
     * @param store
     */
    public void setStore(int store) {
        this.store = store;
    }


}
```

```java
package com.itheima.test2;

public class GoodsTest {
    static void main(String[] args) {
        Goods[] goods = new Goods[3];

        goods[0] = new Goods("001", "电脑", 5000, 10);
        goods[1] = new Goods("002", "鼠标", 10, 20);
        goods[2] = new Goods("003", "游艇", 500, 5);


        for (int i = 0; i < goods.length; i++){
            System.out.println(goods[i].getId() + " " + goods[i].getName() + " " + goods[i].getPrice() + " " + goods[i].getStore());
        }
    }
}
```



### 题目改进 1

![题目要求](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260525151519323.png)



```java
package com.itheima.test2_2;

public class Car {
    private String brand ;
    private double price;
    private String color;


    public Car() {
    }

    public Car(String brand, double price, String color) {
        this.brand = brand;
        this.price = price;
        this.color = color;
    }

    /**
     * 获取
     * @return brand
     */
    public String getBrand() {
        return brand;
    }

    /**
     * 设置
     * @param brand
     */
    public void setBrand(String brand) {
        this.brand = brand;
    }

    /**
     * 获取
     * @return price
     */
    public double getPrice() {
        return price;
    }

    /**
     * 设置
     * @param price
     */
    public void setPrice(double price) {
        this.price = price;
    }

    /**
     * 获取
     * @return color
     */
    public String getColor() {
        return color;
    }

    /**
     * 设置
     * @param color
     */
    public void setColor(String color) {
        this.color = color;
    }


}
```



```java
package com.itheima.test2_2;

import java.util.Scanner;
/*
丰田
200000
白色
本田
150000
黑色
特斯拉
350000
红色
 */

public class CarTest {
    static void main(String[] args) {
        Car[] cars = new Car[3];

        Scanner scanner = new Scanner(System.in);

        for(int i = 0; i < cars.length; i++) {
            System.out.println("请输入第" + (i + 1) + "辆车的牌：");
            String brand = scanner.next();
            System.out.println("请输入第" + (i + 1) + "辆车的价格：");
            double price = scanner.nextDouble();
            System.out.println("请输入第" + (i + 1) + "辆车的颜色：");
            String color = scanner.next();
            cars[i] = new Car(brand, price, color);
        }

        for(int i = 0; i < cars.length; i++) {
            System.out.println(cars[i].getBrand() + " " + cars[i].getPrice() + " " + cars[i].getColor());
        }
    }
}
```



#### 补充：关于输入方法 ✍

大致分为两种：对于换行符 `\n` 的处理

1. 读取之后不消费换行符的：`next()`、`nextInt()`、`nextDouble()`、`nextBoolean()`、`nextLong()`、`nextFloat()`、`nextByte()`、`nextShort()`）
2. 读取后消费换行符的：`nextLine()`

------

不建议两种输入方法混用

在 next()之后使用 `nextLine()`，如果 `next()` 读取到 `\n` 之后停止，`nextLine()` 就会直接读取这个 `\n`，导致 `nextLine()` 没有读到 `\n` 以外的任何信息

------

另外，关于输入还需要知道



1. 所有输入的内容都会进入一个缓存区，输入方法优先从这里读取内容

   > 也就是只要是键盘录入的东西都会被读到，当然除非读取的数据类型数量不匹配

   ![从缓存区中读取数据](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260525152654660.png)

2. Scanner 维护一个指针，用来标记缓存区内目前读取的位置

### 题目改进 2：判断与统计

![题目要求](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260525152918924.png)

~~~java
package com.itheima.test2_3;

public class Phone {
    private String brand;
    private double price;
    private String color;


    public Phone() {
    }

    public Phone(String brand, double price, String color) {
        this.brand = brand;
        this.price = price;
        this.color = color;
    }

    /**
     * 获取
     * @return brand
     */
    public String getBrand() {
        return brand;
    }

    /**
     * 设置
     * @param brand
     */
    public void setBrand(String brand) {
        this.brand = brand;
    }

    /**
     * 获取
     * @return price
     */
    public double getPrice() {
        return price;
    }

    /**
     * 设置
     * @param price
     */
    public void setPrice(double price) {
        this.price = price;
    }

    /**
     * 获取
     * @return color
     */
    public String getColor() {
        return color;
    }

    /**
     * 设置
     * @param color
     */
    public void setColor(String color) {
        this.color = color;
    }


}
~~~

~~~java
package com.itheima.test2_3;

public class PhoneTest {
    static void main(String [] args) {
        Phone [] phones = new Phone [3];
        phones [0] = new Phone("华为", 5000, "黑色");
        phones [1] = new Phone("小米", 3000, "蓝色");
        phones [2] = new Phone("苹果", 8000, "白色");

        double sum = 0;
        for (int i = 0; i < phones.length; i++) {
            sum += phones [i].getPrice();
        }
        double avg = sum / phones.length;
        System.out.println("平均价格：" + avg);
    }
}
~~~

### 题目改进 3：判断与统计

![题目要求](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260525153057233.png)

~~~java
package com.itheima.test2_4;

public class Person {
    private String name;
    private int age;
    private char gender;
    private String [] hobbies;


    public Person() {
    }

    public Person(String name, int age, char gender, String [] hobbies) {
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.hobbies = hobbies;
    }

    /**
     * 获取
     * @return name
     */
    public String getName() {
        return name;
    }

    /**
     * 设置
     * @param name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * 获取
     * @return age
     */
    public int getAge() {
        return age;
    }

    /**
     * 设置
     * @param age
     */
    public void setAge(int age) {
        this.age = age;
    }

    /**
     * 获取
     * @return gender
     */
    public char getGender() {
        return gender;
    }

    /**
     * 设置
     * @param gender
     */
    public void setGender(char gender) {
        this.gender = gender;
    }

    /**
     * 获取
     * @return hobbies
     */
    public void getHobbies() {
        for (int i = 0; i < hobbies.length; i++){
            System.out.print(hobbies [i] + " ");
        }
        System.out.println();
    }

    /**
     * 设置
     * @param hobbies
     */
    public void setHobbies(String [] hobbies) {
        this.hobbies = hobbies;
    }

//    public String toString() {
//        return "Person{name = " + name + ", age = " + age + ", gender = " + gender + ", hobbies = " + hobbies + "}";
//    }

    public void showInfo() {
        System.out.println("姓名：" + getName());
        System.out.println("年龄：" + getAge());
        System.out.println("性别：" + getGender());
        System.out.print("爱好：");
        getHobbies();

    }
}
~~~

~~~java
package com.itheima.test2_4;

public class PersonTest {
    static void main(String [] args) {
        Person [] persons = new Person [4];

        persons [0] = new Person("张三", 18, '男', new String []{"看电影", "听歌"});
        persons [1] = new Person("李四", 19, '女', new String []{"看电影", "听歌", "打篮球"});
        persons [2] = new Person("王五", 20, '男', new String []{"看电影", "听歌", "看电影", "看电影"});
        persons [3] = new Person("赵六", 21, '女', new String []{"看电影", "听歌", "编织"});

        int sumAge = 0;
        for (int i = 0; i < persons.length; i++) {
            sumAge += persons [i].getAge();
        }

        double avgAge = sumAge / persons.length;
        System.out.println("平均年龄：" + avgAge);

        for (int i = 0; i < persons.length; i++){
            if(persons [i].getAge() < avgAge){
                persons [i].showInfo();
            }
        }
    }
}
~~~

#### 补充 1：关于 `main()` 方法的 `public` `static` `void` 修饰符

> 笔者在写代码时，偶然发现 psvma 指令生成出来的 main()方法没有 public 了，故查阅资料

<a id="关于main()"></a>

先说结论，

1. `main()` 方法也是一个方法
2. ==可以不写，但是写全比较好==

---

在 Java21 之前，`main()` 函数每个修饰符都是必须的：

- `public`：必须公开，以便 JVM 调用
- `static` ：必须静态，因为 JVM 没法创造包含 `main()` 方法的类的实例，所以必须是静态的，以便 JVM 直接调用
- `void`：无返回值

Java 21 引入了 未命名的类与实例 main 方法 预览特性（Java 23 正式落地，Java 25 已稳定）。新规则下：

- `public`：可以忽略，也就是可以是 `public` 也可以是默认的 `protected`，但是不能是 `private` 的
- `static` ：可以非静态，在非静态情况下，JVM 会先创建包含 `main()` 方法的类的实例对象，然后通过这个实例对象调用 `main()` 方法；如果是静态的，就按原来的方法运行
- `void`：无返回值，这个不变

#### 补充 2：关于 `main()` 方法的参数 `String[] args`

`main()` 方法理论上也是方法，所以也是可以传入参数的

由于 `main()` 方法是程序的入口，由 JVM 直接调用，参数也由 JVM 传入

不过算是一种已经过时的键盘输入方式，现在普遍使用`Scanner`进行键盘输入

------

参数 `String[] args`

- 参数名可以改为其他的

- 能传入多个 `String` 类型的参数

  > 举例实际应用，比如把配置文件的文件路径传入
  >
  > ~~~java
  > public class ConfigLoader {
  >     public static void main(String [] args) {
  >         String configPath = "application.properties"; // 默认路径
  >         if (args.length >= 1) {
  >             configPath = args [0];
  >         }
  >         System.out.println("加载配置: " + configPath);
  >         // 读取配置文件...
  >     }
  > }
  > ~~~
  >
  > ~~~bash
  > # 在命令行中传参
  > java ConfigLoader /etc/myapp/dev.properties
  > ~~~
  >
  > 程序里就可以用 `args[0]` 拿到这个路径，然后加载配置。这样，同一个程序可以在不同环境（开发、测试、生产）使用不同的配置文件，无需重新编译。

#### 补充 3：一个 Java 程序的运行

本质上，`main()` 方法的参数是由 JVM 启动时在命令行读取并传递的

也就是说，**所有 Java 程序运行本质上都是通过命令行的**

IDEA 等 IDE 集成环境给出了一个图形化操作界面，帮用户自动构建完整命令行命令

命令行本身是用户和操作系统交互的一个文本化界面

![一个 Java 程序的运行.drawio](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/%E4%B8%80%E4%B8%AAJava%E7%A8%8B%E5%BA%8F%E7%9A%84%E8%BF%90%E8%A1%8C.drawio.svg)

其实还有，可以给 JVM 在命令行设置参数、JVM 在运行中和 OS 交流，在此不过多拓展

#### 补充 4：关于 `main()` 方法必须在类中

Java21 之后，就不需要如此了，“类的声明可以省略”，直接写 `main()` 也能跑

~~~java
void main() {
    System.out.println("Hello");
}
~~~

不过本质上是引入了一个未命名类，实质上还是有类

这是为了降低初学者门槛而设计的

#### 补充5：`main()`方法的特殊和普通

**特殊性**

`main()`方法的特殊性在于，它是**程序的入口**，这体现在：

JVM启动的时候会去程序员指定的类中去寻找这个**特定的main()**：`public static void main(String[])`

找到就调用，找不到就报错 `Main method not found`。

------

**普通性**

`main()`方法的普通性体现在它遵循所有普通静态方法的规律：

- 不能直接调用实例成员：需要new对象之后再调用该实例对象的非静态方法

- 可以类名调用：可以在其他类里写 `HelloWorld.main(new String[0])`

  不过在这里，`main()`不再是程序的入口，只是一个普通的被调用的静态方法

- 可以重载（但是JVM启动找的main()不变）：

  ```java
  //该类能编译
  public class Test {
      //JVM只会找到这个main()方法
      public static void main(String[] args) {
          System.out.println("Hello");
          Test.main(1); 
      }
  
      public static void main(int x) {
          System.out.println("int main");
      }
  }
  ```

  

### 题目改进 4：添加和遍历

![题目要求](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260526143808360.png)

```java
package com.itheima.test2_5;

public class Student {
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

    /**
     * 获取
     * @return id
     */
    public int getId() {
        return id;
    }

    /**
     * 设置
     * @param id
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * 获取
     * @return name
     */
    public String getName() {
        return name;
    }

    /**
     * 设置
     * @param name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * 获取
     * @return age
     */
    public int getAge() {
        return age;
    }

    /**
     * 设置
     * @param age
     */
    public void setAge(int age) {
        this.age = age;
    }

    public void show() {
        System.out.println("id: "+getId()+" name: "+getName()+" age: "+getAge());
    }
}

```

```java
package com.itheima.test2_5;

/**
 * 定义一个长度为3的数组，数组存储1~3名学生对象作为初始数据，学生对象的学号，姓名各不相同。
 *
 * 学生的属性：学号、姓名、年龄。
 *
 * 要求1：再次添加一个学生对象，并在添加的时候进行学号的唯一性判断。
 * 注意若数组大小不够，创建新的数组载入新的数据
 *
 * 要求2：添加完毕之后，遍历所有学生信息。
 *
 * 要求3：通过id删除学生信息
 *
 * 如果存在，则删除，如果不存在，则提示删除失败。
 *
 * 要求4：删除完毕之后，遍历所有学生信息。
 *
 * 要求5：查询数组id为“heima002”的学生，如果存在，则将他的年龄+1岁
 * 这个id目前做不了，胡换成别的随便什么id
 */

public class StudentTest {
    static void main(String[] args) {
        Student[] students = new Student[3];


        Student s1 = new Student(1001, "张三", 18);
        Student s2 = new Student(1002, "李四", 19);
        Student s3 = new Student(1003, "王五",19);
        Student s4 = new Student(1004, "赵六",20);

        students[0] = s1;
        students[1] = s2;

        System.out.println("----------------添加学生3----------------");
        students = insertStudent(students, s3);
        printArr(students);

        System.out.println("----------------添加学生4----------------");
        students = insertStudent(students, s4);
        printArr(students);

        System.out.println("----------------删除学生3----------------");
        students = deleteStudent(students, 1003);
        printArr(students);
        System.out.println("----------------删除不存在的学生----------------");
        students = deleteStudent(students, 1003);
        printArr(students);

        System.out.println("----------------查询学生----------------");
        students = queryStudentAndUpdateAgeBy1(students, 1004);
        printArr(students);

    }
    public static void printArr(Student[] students){
        for (Student s: students){
            if(s!=null){
                s.show();
            }
        }
    }

    public static Student[] insertStudent(Student[] students, Student s){
        //判断数组是否已满
        for (int i = 0; i < students.length; i++) {
            if(students[i]==null){
                //数组未满，直接添加
                students[i]=s;
                return students;
            }
        }
        //数组已满，创建新的数组载入新的数据
        Student[] newStudents = new Student[students.length+1];
        for (int i = 0; i < students.length; i++) {
            newStudents[i]=students[i];
        }
        newStudents[students.length]=s;
        return newStudents;
    }

    public static Student[] deleteStudent(Student[] students, int id){
        //＿φ(．．*)1.增强for循环是局部变量，不能直接修改数组元素的值
//        for (Student s: students) {
//            if(s.getId()==id){
//                s = null;
//                System.out.println("删除成功");
//                return students;
//            }
//        }
        for (int i = 0; i < students.length; i++) {

            //＿φ(．．*)2.注意这里的非空检查，避免空指针异常
            //＿φ(．．*)3.另外注意这里使用短路与，在空指针时直接短路，不再继续判断后续条件（id是否等于id）
            if(students[i] != null && students[i].getId()==id){
                students[i]=null;
                System.out.println("删除成功");
                return students;
            }
        }
        System.out.println("未找到该学生");
        return students;
    }

    public static Student[] queryStudentAndUpdateAgeBy1(Student[] students, int id){
        for (int i = 0; i < students.length; i++) {
            if(students[i]!=null && students[i].getId()==id){
                students[i].setAge(students[i].getAge()+1);
                System.out.println("年龄更新成功");
                return students;
            }
        }
        System.out.println("未找到该学生");
        return students;
    }
}

```

＿φ(．．*)

1. 增强 for 循环中，每个遍历对象是局部变量，不影响原数据
2. 时刻注意 ==空指针异常==，也就是时刻注意使用 **非空检查**
   1. 出现异常给整个程序卡住
   2. 很容易出现的异常
3. 非空检查的 if 语句可以和业务查询语句条件 **短路与**

#### 补充 1：如何批量修改变量属性

##### 修改访问控制修饰符

![如何修改访问控制修饰符](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260530120328339.png)

![image-20260530120617127](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260530120617127.png)

##### 如何修改变量名

![image-20260530120810752](C:\Users\Aylier\AppData\Roaming\Typora\typora-user-images\image-20260530120810752.png)

![image-20260530120917478](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260530120917478.png)

##### 如何修改变量类型

![image-20260530120944038](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260530120944038.png)

![image-20260530121029761](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260530121029761.png)

![image-20260530121140096](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260530121140096.png)

p.s.这一章没有作业

# Day10-字符串

## API 和 API 帮助文档

### API

- API(Application Programming Interface)：应用程序接口
- Java API：指 JDK 中提供的各种功能的 Java 类

前面使用的 `Scanner` `Random` 就是 API 的一种

### API 帮助文档

[Overview (Java SE 26 & JDK 26)](https://docs.oracle.com/en/java/javase/26/docs/api/index.html)

如何使用帮助文档

1. 找到对应的 API
2. 类的描述
3. 构造方法
4. 成员方法

## 字符串概述

![常见字符串操作](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260705203703338.png)

开发中的常见应用

- 用户密码：字符串比较
- 游戏脏话屏蔽：字符串查找和替换
- 银行 app 金额转为大写：字符串转换

![学习内容](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260705204013750.png)

## String

- Java.lang.String，是 Java 的核心包，使用时不用导包

- 代表所有 Java 程序中的字符串文字

- 字符串的内容不可改变，其对象在创建后不能被更改

  - > 比如将两个字符串拼接起来，返回的结果不会覆盖到任意一个组成其的字符串，而是会创建一个新的字符串；当然，至于在这个拼接过程中，字符串和变量名之间的联系就另说了

  - ![字符串不可变](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260706003806030.png)



### 创建 String 对象的方式

#### 直接创建赋值

```java
String name = "AylerLiu";
```

```java
sb.append("abc")
```

注意这里字符串`“abc”`创建的方法也属于直接赋值创建的方法

#### `new`（显示调用构造方法）

| 构造方法                         |              说明              |
| :------------------------------- | :----------------------------: |
| `public String()`                | 创建空白字符串，不包含任何内容 |
| `public String(String original)` |  根据传入字符串创建字符串对象  |
| `public String (char[] chs)`     | 根据*字符数组*，创建字符串对象 |
| `public String(byte[] chs)`      | 根据*字节数组*，创建字符串对象 |

重点记忆最后两种：分别在修改字符串和网络信息转换中有应用

```java
package com.itheima.stringDemo;

public class StringDemo1 {
    public static void main(String[] args) {
        //方法1
        String str1 = "hello";
        System.out.println(str1);

        //方法2
        //2.1空参构造
        String str2 = new String();
        System.out.println("@" + str2+"@");

        //2.2有参构造
        //字符串创建字符串
        String str3 = new String("hello");
        System.out.println(str3);

        //字符数组创建字符串
        //应用：便于修改字符串的内容
        //因为字符串是不可变的，所以不能直接修改字符串的内容
        //但是可以将字符串转换为字符数组，修改字符数组的内容，再将字符数组转换为字符串
        char[] chars = {'h','e','l','l','o'};
        String str4 = new String(chars);
        System.out.println(str4);

        //字节数组创建字符串
        //应用：网络中传输的数据一般都是字节信息
        //将字节数组转换为人能读的字符串，就要用到这个构造方法了
        byte[] bytes = {104,101,108,108,111};
        String str5 = new String(bytes);
        System.out.println(str5);
    }
}

```

##### 补充说明1：最后一种字节数组转字符串的实现相关

首先`byte`存的是整数数字，范围`-127~128`

由于字符`char`本质上也是整数，所以可以用字符来给`byte`赋值，但是有条件：

1. 字符对应的编码在`byte`的范围内
2. 给`byte`赋值的是编译期常量或者经过强制类型转换的变量
   1. 编译期常量包括：字面量`‘A’`，已赋值的`final`常量
      1. 未赋值的final常量叫空白final,，不属于编译期常量
   2. 普通的变量是无法赋值给`char`的，因为变量的值在运行期才能知道，也就是说，即使用来赋值的变量也是整型（比如`int`），但是由于不知道该变量的值是不是在`byte`取值范围内，所以编译器不放行；加了强制转化`(byte)`就允许放行

字节数组转换为字符串的过程：

1. 根据指定的字符集（比如UTF-8），将字节数组解码成`Unicode码点`
   1. `Unicode码点`：就是字符在字符集中的唯一编码
      1. 大写字母 A 的码点是 U+0041（十进制是 65）。
      2. 汉字 中 的码点是 U+4E2D（十进制是 20013）。
      3. 笑脸符号 😀 的码点是 U+1F600（十进制是 128512）。
2. 将码点填充到`char[]`中
3. 再用`char[]`构造`String`

##### 补充说明2：如何输出笑脸

码点超过 `U+FFFF` 的字符（如 Emoji）在 Java 中需要用 **代理对（Surrogate Pair）** 表示，即两个 `char` 的组合。

| Emoji | Unicode 码点（十六进制） | Java 写法（代理对）      |
| :---- | :----------------------- | :----------------------- |
| 😊     | U+1F60A                  | `"\uD83D\uDE0A"`         |
| 😂     | U+1F602                  | `"\uD83D\uDE02"`         |
| 🥳     | U+1F973                  | `"\uD83E\uDD73"`         |
| ❤️     | U+2764 (U+FE0F)          | `"\u2764\uFE0F"`（可选） |

```java
public class Test {
    public static void main(String[] args) {
        System.out.println("\uD83D\uDE0A");   // 😊
        System.out.println("\uD83D\uDE02");   // 😂
        System.out.println("\uD83E\uDD73");   // 🥳
    }
}
```



### 字符串的内存

#### 直接赋值的字符串的内存

直接赋值方式创建的字符串，会放在`StringTable(串池)`中![直接赋值的字符串的内存](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260708162102925.png)

在创建的时候，会先检查串池中是否已存在该字符串，不存在则创建新的，存在则==复用==，节约内存

这种直接赋值创建的方法，也涵盖如下在方法中作为参数传入的字符串的情况

```java
sb.append("abc")
```

由于这种创建方法在创建时会先去字符串常量池（串池）中查看是否存在，不一定是重新创建的，所以也被称为`常量池分配`

这个名字比较全面

#### new创建的字符串

![new创建的字符串的内存](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260709111501100.png)

不存在复用，相对浪费内存，建议使用第一种方法

### `String`的常用方法

#### `String`的比较

##### 不能用`==`进行比较

`==`号比较的是变量的中具体存的东西

- 基本数据类型：比较的就是数据值
- 引用数据类型：比较的就是地址值

```java
package com.itheima.stringDemo;

public class StringCompareDemo1 {
    static void main(String[] args) {
        //直接赋值创建的字符串
        String str1 = "abc";
        String str2 = "abc";
        System.out.println(str1 == str2);//true

        //通过new关键字创建的字符串
        String str3 = new String("abc");
        String str4 = new String("abc");
        System.out.println(str3 == str4);//false

        //同理，不同创建方法创建的字符串，其地址值也不相等
        System.out.println(str3 == str4);//false
    }
}

```

但是要注意，**判断非空时应该用==**，即使是引用数据

##### `String`的比较方法

| 字符串的比较方法                   |            |
| ---------------------------------- | ---------- |
| `boolean equals(String)`           | 完全一样   |
| `boolean equalsIgnoreCase(String)` | 忽略大小写 |

```java
package com.itheima.stringDemo;

public class StringDemo2 {
    static void main(String[] args) {
        String str1 = "abc";
        String str2 = new String("abc");
        String str3 = "ABC";

        //equals方法比较字符串的内容是否相等
        System.out.println(str1.equals(str2));//true
        System.out.println(str1.equals(str3));//false

        //equalsIgnoreCase方法比较字符串的内容是否相等，不区分大小写
        System.out.println(str1.equalsIgnoreCase(str2));//true
        System.out.println(str2.equalsIgnoreCase(str3));//true
    }
}

```



补充一点：键盘录入`Scanner`的字符串是`new`出来的，所以比较字符串还是建议使用`equals()`方法

```java
package com.itheima.stringDemo;

import java.util.Scanner;

public class StringDemo3 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str1 = sc.next();//键盘录入abc

        String str2 = "abc";

        System.out.println(str1 == str2);//false
    }
}

```

------

##### 小练习

![字符串的比较练习1](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260709162949502.png)

```java
package com.itheima.stringDemo;

import java.util.Scanner;

/**
用户登录
需求:已知正确的用户名和密码，请用程序实现模拟用户登录。总共给三次机会，登录之后，给出相应的提示
**/
public class StringDemo4 {
    public static void main(String[] args) {
        String rightUsername = "admin";
        String rightPassword = "123";

        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < 3; i++) {
            System.out.println("请输入用户名:");
            String username = sc.nextLine();
            System.out.println("请输入密码:");
            String password = sc.nextLine();
            if (username.equals(rightUsername) && password.equals(rightPassword)) {
                System.out.println("登录成功");
                return;
            }else {
                if (i == 2) {
                    System.out.println("账号“" + username + "”已被锁定，请联系管理员解锁");
                } else {
                    System.out.println("用户名或密码错误");
                    System.out.println("还有 " + (2 - i) + "次机会");
                }
            }
        }

    }
}

```

------

![字符串的比较练习2](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260709164844625.png)

| 字符串的索引和长度方法          |                  |
| ------------------------------- | ---------------- |
| `public char charAt(int index)` | 根据索引返回字符 |
| `public int length()`           | 返回字符串长度   |

注意这个`length()`是方法，通过`String`对象调用，而数组的`length`是数组对象的属性

```java
package com.itheima.stringDemo;

import java.util.Scanner;

/**
 键盘录入，遍历字符串
**/
public class StringDemo5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str1 = sc.nextLine();

        for (int i = 0; i < str1.length(); i++) {
            System.out.println(i+":"+str1.charAt(i));
        }
    }
}

```



------

![练习3](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260709165510938.png)

```java
package com.itheima.stringDemo;

import java.util.Scanner;

/**
 * 统计字符次数
 * 键盘录入一个字符串，统计该字符串中大写字母字符，小写字母字符，数字字符出现的次数(不考虑其他字符)
 */
public class StringDemo6 {
    static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String str=sc.nextLine();

        int countUp=0;
        int countDown=0;
        int countNum=0;

//        char[] upper = {'A','B','C','D','E','F','G','H','I','J','K','L','M','N','O','P','Q','R','S','T','U','V','W','X','Y','Z'};
//        char[] down = {'a','b','c','d','e','f','g','h','i','j','k','l','m','n','o','p','q','r','s','t','u','v','w','x','y','z'};
//        char[] num = {'0','1','2','3','6','7','8','9'};
        
        //可以直接比较字符的ASCII码值
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if (c >= 'A' && c <= 'Z') {
                countUp++;
            } else if (c >= 'a' && c <= 'z') {
                countDown++;
            } else if (c >= '0' && c <= '9') {
                countNum++;
            }
        }
        System.out.println("大写字母字符出现的次数为："+countUp);
        System.out.println("小写字母字符出现的次数为："+countDown);
        System.out.println("数字字符出现的次数为："+countNum);
    }
}

```

注意`char`能直接通过ASCII码值比较

------

![练习4](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260709170358368.png)

  

```java
package com.itheima.stringDemo;

import java.util.Arrays;

/**
 * 拼接字符串
 * 定义一个方法，把int数组中的数据按照指定的格式拼接成一个字符串返回，调用该方法，并在控制台输出结果。例如:
 * 数组为int[]arr={1,2,3);
 * 执行方法后的输出结果为:[1,2,3]
 */
public class StringDemo7 {

    static void main(String[] args) {
        int[] arr={1,2,3};
        System.out.println(intArrToStr(arr));
    }

    public static String intArrToStr(int[] arr){
        if(arr==null){
            return "";
        }
        if(arr.length==0){
            return "[]";
        }

        String result="[";
        for(int i=0;i<arr.length;i++){
            result+=arr[i];
            if (i!=arr.length-1) {
                result+=", ";
            }
        }
        result+="]";
        return result;
    }
}

```

＿φ(．．*)：

这个地方的方法记得要写为`static`

因为如果不是静态的，就需要创建对应的实例对象才可以使用该方法，也就是如下

```java
StringDemo7 demo = new StringDemo7(); // 创建对象
System.out.println(demo.intArrToStr(arr));
```

------

![练习5](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260709182815567.png)

```java
package com.itheima.stringDemo;

import java.util.Scanner;

/**
 * 字符串反转
 * 定义一个方法，实现字符串反转。键盘录入一个字符串，调用该方法后，在控制台输出结果例如，键盘录入abc，输出结果cba
 */
public class StringDemo8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str1 = sc.nextLine();
        System.out.println(reverse(str1));

    }
    public static String reverse(String str1){
        String str2="";
        for(int i=str1.length()-1;i>=0;i--){
            str2+=str1.charAt(i);
        }
        return str2;
    }
}

```

------

![练习6](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260709183322346.png)

自行作答：运行成功

```java
package com.itheima.stringDemo;

/**
 * 数字转成中文，一共有7位，例如1234567，转成中文为壹佰贰拾叁万肆仟伍佰陆拾柒元
 * 如果位数不够，则用零补全，比如123456，转成中文为壹拾贰万叁仟肆佰伍拾陆元
 */
public class StringDemo9 {
    public static void main(String[] args) {
//        int num=1234567;
//        if(num<0||num>9999999){
//            System.out.println("输入错误");
//            return;
//        }
        System.out.println(numToChinese(1234567));
        System.out.println(numToChinese(123456));
        System.out.println(numToChinese(1234));
    }
    public static String numToChinese(int num){
        String result="";
        String chineseStr="";
        //将数字转为字符串
        String numStr=num+"";
        //用0补全到7位
        while(numStr.length()<7){
            numStr="0"+numStr;
        }
        //将数字字符串转换为中文数字
        for(int i=0;i<7;i++){
            chineseStr+=findChineseNum(numStr.charAt(i));
        }

        //将中文数字转换为中文金额格式
        result=chineseStr.charAt(0)+"佰"+chineseStr.charAt(1)+"拾"+chineseStr.charAt(2)+"万"+chineseStr.charAt(3)+"仟"+chineseStr.charAt(4)+"佰"+chineseStr.charAt(5)+"拾"+chineseStr.charAt(6)+"元";

//        char[] chs = {'佰','拾','万','仟','佰','拾','元'};
//        for(int i=0;i<chs.length;i++){
//            result+=chineseStr.charAt(i);
//            result+=chs[i];
//        }

        return  result;
    }

    public static String findChineseNum(char num){
        String result = switch (num) {
            case '0' -> "零";
            case '1' -> "壹";
            case '2' -> "贰";
            case '3' -> "叁";
            case '4' -> "肆";
            case '5' -> "伍";
            case '6' -> "陆";
            case '7' -> "柒";
            case '8' -> "捌";
            case '9' -> "玖";
            default -> "";
        };
        return result;
    }

//    public static char toUpperNum(char num){
//        char[] chs = {'零','壹','贰','叁','肆','伍','陆','柒','捌','玖'};
//        return chs[num-'0'];
//    }


}

```

可以改进部分：

1. 增加格式检查部分

   ```java
   if(num<0||num>9999999){
               System.out.println("输入错误");
               return;
           }
   ```

2. 简化把数字转为中文大写的函数

   ```
   public static char toUpperNum(char num){
           char[] chs = {'零','壹','贰','叁','肆','伍','陆','柒','捌','玖'};
           return chs[num-'0'];
       }
   ```

3. 简化转为中文金额的格式

   ```java
   char[] chs = {'佰','拾','万','仟','佰','拾','元'};
           for(int i=0;i<chs.length;i++){
               result+=chineseStr.charAt(i);
               result+=chs[i];
           }
   ```

4. 对于数字字符串转中文数字字符串，可以采取除10的方法获取每位数字

------

![练习7](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260709220406756.png)

| 字符串获取子串方法                               |                                            |
| ------------------------------------------------ | ------------------------------------------ |
| `String substring(int beginIndex, int endIndex)` | 左闭右开，返回被截取的，不影响原来的字符串 |
| `String substring(int beginIndex)`               | 重载方法，一直截取到末尾                   |

```java
package com.itheima.stringDemo;

/**
 * 手机号屏蔽
 * 例如13800000000，屏蔽为138****0000
 */
public class StringDemo10 {
    static void main(String[] args) {
        String str="13800000000";
        System.out.println(maskPhone(str));
    }

    public static String maskPhone(String phone){
        if(phone==null){
            return "";
        }
        if(phone.length()!=11) {
            System.out.println("手机号格式错误");
            return phone;
        }

        return phone.substring(0,4)+"****"+phone.substring(7);

    }
}

```

------

![练习8](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260709235015011.png)

```java
package com.itheima.stringDemo;

/**
 * 身份证信息查看。
 * 7-14位:出生年、月、日
 * 17位:性别(奇数男性，偶数女性)
 * 人物信息为:出生年月日:XXXX年X月X日
 * 性别为:男/女
 */
public class StringDemo11 {
    static void main(String[] args) {
        String idCard="440304199001010011";
        System.out.println("人物信息为：");
        System.out.println("出生年月日:"+idCard.substring(6,10)+"年"+idCard.substring(10,12)+"月"+idCard.substring(12,14)+"日");
        System.out.println("性别为:"+(Integer.parseInt(idCard.charAt(16)+"")%2==1?"男":"女"));

//        char gender=idCard.charAt(16);
        //ASCII码表中，0-9的ASCII码值为48-57
        //'0'-->48
        //'1'-->49
        //'2'-->50
        //'3'-->51
        //'4'-->52
        //'5'-->53
        //'6'-->54
        //'7'-->55
        //'8'-->56
        //'9'-->57

//        int genderNum=gender-48;
//        int genderNum=gender-'0';
//        System.out.println("性别为:"+(genderNum%2==1?"男":"女"));

        
    }

}

```

注意这里可以使用一些技巧将`String`类型的数据，保持数据值不变的情况下转为`int`类型：

```java
int genderNum=gender-48;
int genderNum=gender-'0';
```

------

![image-20260710175236489](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260710175236489.png)

| 字符串部分替换方法                           |                                              |
| -------------------------------------------- | -------------------------------------------- |
| `String replace(char oldChar, char newChar)` | 替换单个字符`‘c’`                            |
| `String replace(CharSequence, CharSequence)` | 这个`CharSequence`这个接口被很多字符串实现了 |

注意`replace()`方法会替换所有匹配的部分

```java
package com.itheima.stringDemo;

/**
 * 敏感词替换
 */
public class StringDemo12 {
    static void main(String[] args) {
        //获取说的话
        String talk = "这是一句脏话，TMD，TNND，MLGB";
        //定义敏感词库
        String[] sensitiveWords = {"TMD","TNND","MLGB"};
        //替换脏话
        for (String sensitiveWord : sensitiveWords) {
            talk = talk.replace(sensitiveWord,"***");
        }
        //打印结果
        System.out.println(talk);
    }

}

```

###### 快捷键：如何快速使用`if for switch`语句包裹指定代码块

`ctrl+alt+t`

![语句包裹快捷键](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260709164241668.png)

## StringBuilder

`StringBuiler`的内容是可变的，如此可以提高字符串操作的效率

> 内容可变，所以字符串操作时不用反复重新创建新的字符串，减少了中间结果的数量

### `StringBuilder`的构造方法

| 方法名                             |                              |
| ---------------------------------- | ---------------------------- |
| `public StringBuilder()`           | 创建一个空白的可变字符串对象 |
| `public SrtingBuilder(String str)` | 根据str创建可变字符串对象    |

### `StringBuilder`的常用方法

| 方法名                                  | 说明                          |
| --------------------------------------- | ----------------------------- |
| `public StringBuilder append(任意类型)` | 添加数据返回对象本身          |
| `public StringBuilder reverse()`        | 反转容器中的内容              |
| `public int length()`                   | 返回长度（字符串出现的个数）  |
| `public String toString()`              | 把`StringBuilder`变为`String` |

`append()`和`reverse()`会直接改变`StringBuilder`

`length()`和`toString()`不会改变，只进行读取并返回新创建的结果

```java
package com.itheima.stringBuilderDemo;

public class StringBuilderDemo3 {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("");

        //StringBuider打印对象是属性值而不是地址值
        System.out.println(sb);

        //append方法在末尾添加字符串
        // 直接改变sb的内容
        sb.append("hello");
        System.out.println(sb);

        //reverse方法将sb的内容反转
        // 直接改变sb的内容
        sb.reverse();
        System.out.println(sb);

        //length方法返回sb的内容的长度，不改变sb的内容
        System.out.println(sb.length());

        //toString不会改变sb的内容，会读取sb的内容并返回一个字符串对象
        String str=sb.toString();
        System.out.println(str);

    }
}

```

#### 关于`toString()`在输出中的应用

对于`sout`，其方法体中，第一步就是调用要打印对象的`toString()`方法

```java
// 这是 PrintStream 类中的真实逻辑（简化）
public void println(Object x) {
    String s = String.valueOf(x); // 核心：将对象转为字符串
    // ... 然后打印 s
}
```

所以打印`StringBuilder`时，隐式地调用了`toString()`方法，不用再手工显式地调用

#### 链式调用

对于**直接改变内容且有返回值**的方法，再进行多个这样的方法操作时，可以一次性调用多个需要的方法

```java
sb.append("hello").append(", ").append("world")
```



#### 练习

![练习1](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260711163212570.png)

```java
package com.itheima.stringBuilderDemo;

import java.util.Scanner;

/**
 * 对称字符串
 * 需求:键盘接受一个字符串，程序判断出该字符串是否是对称字符串，并在控制台打印是或不是
 * 对称字符串:123321、111
 * 非对称字符串:123123
 */
public class StringBuilderDemo5 {
    public static void main(String[] args) {
        //获取键盘输入的字符串
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一个字符串:");
        String str=sc.nextLine();

        //判断是否是对称字符串
        boolean isPalindrome=isPalindrome(str);

        System.out.println("该字符串"+(isPalindrome?"是":"不是")+"对称字符串");
    }

    public static boolean isPalindrome(String str){
        StringBuilder sb=new StringBuilder(str);
        sb.reverse();
        //判断sb的内容是否等于str
        return sb.toString().equals(str);
    }
}

```



＿φ(．．*)

1. `String`和`SrtingBuilder`比较：使用`toString()`方法返回`StringBuilder`的`String`形式的值，再使用String的比较方法比较两者

   ```java
   sb.toString().equals(str)
   ```



2. `boolean`的返回值可以使用`三元不等式`实现输出语句的优化

   ```java
    //判断是否是对称字符串
           boolean isPalindrome=isPalindrome(str);
   
           System.out.println("该字符串"+(isPalindrome?"是":"不是")+"对称字符串");
   ```

3. 该程序也可以不写方法，纯用链式调用完成

   ```java
   String result = new StringBuilder().append(str).reverse.toString().equals(str);
   ```



------

![练习2](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260711170033828.png)

```java
package com.itheima.stringBuilderDemo;

import java.util.Scanner;

/**
 *拼接字符串
 * 需求:定义一个方法，把int数组中的数据按照指定的格式拼接成一个字符串返回。
 * 调用该方法，并在控制台输出结果。
 * 例如:数组为int[]arr={1,2,3);
 * 执行方法后的输出结果为:[1,2,3]
 */
public class StringBuilderDemo6 {
    static void main(String[] args) {
        int[] arr={1,2,3,4,5};
        String str=concatArray(arr);
        System.out.println(str);

        int[] arr2={};
        str=concatArray(arr2);
        System.out.println(str);
        
        int[] arr3=null;
        str=concatArray(arr3);
        System.out.println(str);
    }
    public static String concatArray(int[] arr){
        //判断数组是否为空
        if(arr==null||arr.length==0){
            return "[]";
        }
        StringBuilder sb=new StringBuilder("[");
        for (int i = 0; i < arr.length; i++) {
            if(i==arr.length-1){
                sb.append(arr[i]);
                sb.append("]");
            }else {
                sb.append(arr[i]);
                sb.append(",");
            }

        }
        return sb.toString();
    }
}

```

＿φ(．．*)

还是要注意空指针，也就是引用数据类型对象的非空判断

## StringJoiner

和`SrtingBuilder`一样，是可变的字符串

专门用于按指定分隔符分割字符串，同时可以添加前缀和后缀

JDK8出现

### `SrtingJoiner`的构造方法

| 方法名                                              | 说明                                     |
| --------------------------------------------------- | ---------------------------------------- |
| `public StringJoiner(间隔符号)`                     | 创建对象，指定分隔符                     |
| `public StringJoiner(间隔符号, 开始符号, 结束符号)` | 创建对象，指定分割符，开始符号，结束符号 |

注意没有空参构造

### `StringJoiner`的成员方法

| 方法名                              | 说明                         |
| ----------------------------------- | ---------------------------- |
| `public StringJoiner add(任意类型)` | 添加数据，返回对象本身       |
| `public int length()`               | 返回长度（字符出现的个数）   |
| `public String toString()`          | 把`StringJoiner`变为`String` |

`add()`是像数组一样，一个元素一个元素添加

`length()`返回的长度是字符的个数，而不是被分割的字符串的个数

`toString()`和StringBuilder一样

```java
package com.itheima.stringJoinerDemo;

import java.util.StringJoiner;

public class StringJoinerDemo1 {
    static void main(String[] args) {
        StringJoiner sj=new StringJoiner("---");
        sj.add("aaa").add("bbb").add("ccc");
        System.out.println(sj);

        StringJoiner sj2=new StringJoiner(", ", "[", "]");
        sj2.add("aaa").add("bbb").add("ccc");

        //length方法返回sj2的内容的长度，不改变sj2的内容
        //长度是字符的个数，而不是其中被分割的字符串的个数
        //例如：[aaa,bbb,ccc]的长度是15，而不是3
        System.out.println(sj2);
        System.out.println(sj2.length());//15


    }
}
```



## 字符串原理

#### 字符串存储的内存原理

- 直接赋值的会复用，在字符串常量池中
- new出来的不会复用，而是开辟一个新空间

#### ==号比较的是什么

比较的是变量里具体存的数值：

- 基本数据类型就是其数据值
- 引用数据类型比较地址值

但是要注意，**判断非空时应该用==**，即使是引用数据

#### 字符串拼接的底层原理

##### 情况一：拼接的时候没有变量参与

如果拼接的时候没有变量参与，都是字符串

```java
public class test {
    public static void main(String[] args) {
        String str1 = "a" + "b" + "c";
        System.out.println(str1);
    }    
}
```

则会触发字符串的优化机制，在编译的时候已经是最终结果了

意思是，在编译之后的`.class`文件中，第三行直接变为

```java
 String str1 = "abc";
```

###### 补充：关于Java的优化机制

**编译期优化（`javac` 干的活）**

- **数值常量折叠（Constant Folding）**
  和字符串一样，纯数字的加减乘除在编译期就算好了。

  Java

  ```java
  int a = 10 + 20 + 30; 
  // 编译后直接变成：int a = 60; 运行时不再计算
  ```

  

- **常量变量折叠**
  如果变量被 `final` 修饰且初始化为字面量，也会被视为常量进行折叠。

  Java

  ```java
  final int X = 10;
  final int Y = 20;
  int z = X + Y; // 编译后直接变成 int z = 30;
  ```

  

- **条件编译（死代码消除）**
  如果 `if` 语句的条件在编译期就能确定为 `true` 或 `false`，编译器会直接去掉不执行的代码块。

  Java

  ```java
  if (true) {
      System.out.println("执行A");
  } else {
      System.out.println("执行B"); // 这行字节码在 .class 文件中直接被删掉了
  }
  ```

  

  这也是为什么日志框架中经常用 `if (log.isDebugEnabled())`，就是为了让编译器在条件不满足时直接忽略里面的内容。

------

**运行期优化（JIT 即时编译器干的活）**—— 这才是 Java 性能强大的核心

运行期优化比编译期优化强大得多，因为 JIT 能收集运行数据（热点代码）进行动态优化。

- **逃逸分析（Escape Analysis）+ 锁消除**
  这是最经典的优化。如果你在方法内部 `new` 了一个 `StringBuffer` 或 `StringBuilder`，并且**这个对象没有逃离该方法**（即没有被返回或传到外部），JVM 会判断：既然这个对象只在这一处使用，那么**加锁（synchronized）是多余的**。JIT 会直接把 `StringBuffer` 方法上的同步锁优化掉，大幅提升性能。
- **标量替换（Scalar Replacement）**
  接上一条，如果对象没有逃逸，JIT 可能**不创建这个对象**，而是直接把这个对象的成员变量拆解成普通的局部变量（比如 `int x`、`String y`）在栈上分配，从而减少堆内存的分配和垃圾回收压力。
- **方法内联（Method Inlining）**
  这是 JIT 最基础的优化。当 JVM 检测到某个方法被频繁调用（热点方法）且方法体足够小时，它会直接把目标方法的代码“拷贝”到调用处，省去栈帧创建、入栈出栈的开销。
- **空值检查消除（Null Check Elimination）**
  如果 JIT 通过数据分析发现某个引用在上下文中一定不为 `null`，它会自动去掉代码里的空值检查指令。

##### 情况二：拼接的时候有变量参与

JDK8以前

有变量参与则在运行时才实现拼接，也就是不触发优化机制

具体来说，字符串拼接时，会先创建一个`StringBuilder`对象，进行拼接之后再使用`toString()`方法，把结果变回字符串返回

![有变量参与的字符串拼接](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260712180514462.png)

所以一次拼接，堆中至少会产生两个对象，一个String一个StringBuilder的对象

比较浪费性能，速度相对慢

同时，经过拼接之后获得的字符串是`new`创建的，也就是途中的`s2`,`s3`是new创建的，和由直接赋值（常量池分配）的方法创建的`s1`不同

------

JDK8以后，仍然不触发优化机制，但是有新的多个方案，默认为以下的方案：

先预估出字符串的长度，然后再填充

![JDK8之后的默认方案](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260712181243316.png)

不过在有多行拼接代码的情况下，仍然很慢

###### 补充：搜索源代码

`ctrl+n`

![image-20260712175123681](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260712175123681.png)

选中所有位置

![image-20260712175210357](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260712175210357.png)

![image-20260712175550303](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260712175550303.png)

#### `StringBuilder`提高效率原理图

![image-20260712182217569](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260712182217569.png)

没啥好说的，就是直接放不创建新空间

##### 常见面试题

![题目1](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260712183943241.png)

![题目2](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260712184009352.png)

#### `StringBuilder`的源码分析

默认创建一个容量为16的字节数组

- 容量：最多装多少，可以使用`capacity()`方法获取
- 长度：已经装了多少，使用`length()`方法获取



添加的内容长度小于16，则直接添加

如果添加的内容长度大于16，则需扩容：

- 如果添加的内容长度小于容量*2+2（34），则扩充到34
- 如果添加的内容长度大于容量*2+2（34），则扩充到添加的内容的长度，也就是所需的最小容量
- 如果超过最大限制，则作溢出处理

```java
package com.itheima;

public class Test4 {
    public static void main(String[] args) {
        StringBuilder sb1 = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();

        System.out.println(sb1.capacity()); //16
        System.out.println(sb1.length()); //0

        sb1.append("abc");
        System.out.println(sb1.capacity()); //16
        System.out.println(sb1.length()); //3

        sb1.append("defghijklmnopqrstuvwxyz");
        System.out.println(sb1.capacity()); //34
        System.out.println(sb1.length()); //26

        sb2.append("abcdefghijklmnopqrstuvwxyz0123456789");
        System.out.println(sb2.capacity()); //36
        System.out.println(sb2.length()); //36

    }
}

```

注意扩容是创建了一个新的字符数组`char[]`，再使用`Arrays.copyOf()`复制原来的数据到新的字符数组中

> 注意，这里的**字符数组**就是`StringBuilder`的底层实现
>
> JDK9之后，底层变为`byte[]+coder(编码标识)`，扩容是计算逻辑不变
>
> p.s.这里的变化可以仔细说说
>
> 原先的方法使用`UTF-16`，其每个字符都占两个字节，这是为了容纳如中文或者emoji等符号，但是对于英文、数字和大部分标点的`Latin-1`来说，其理论上只需占一个字节，这样为了规范编码就会产生许多空间浪费
>
> 所以在JDK9+中，同时引入了两套编码标准，每个`StringBuilder`对象，也就是每个字符数组都带有一个`coder`，用来指示其使用的是什么编码标准，这样对于例如全英文的字符串，就能节省下和原来相比一半 的空间。同时，扩容行为也会参照`coder`来扩容
>
> 当然，如果字符数组中出现了一个两个字节的字符（比如中文字符），则`coder`就会永久设置为`1`，表示`UTF-16`编码。

## 综合练习

### 罗马数字

![练习一：罗马数字](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260713171722913.png)

```java
package com.itheima.test;

import java.util.Scanner;

/**
 * 转换罗马数字
 * 键盘录入一个字符串，
 * 要求1:长度为小于等于9
 * 要求2:只能是数字
 * 将内容变成罗马数字
 * 下面是阿拉伯数字跟罗马数字的对比关系:
 * I-1,II -2,III -3,IV-4,V-5,VI-6,VII -7,VIII -8,IX-9
 * 注意点:
 * 罗马数字里面是没有0的
 * 如果键盘录入的数字包含0，可以变成""(长度为0的字符串)
 */
public class Test1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str;
        while (true) {
            str = sc.nextLine();
            if (check(str)) {
                break;
            }
            System.out.println("输入格式错误，请重新输入");
        }
        System.out.println(convertToRoman(str));

    }

    public static boolean check(String str) {
        if(str==null||str.length()==0){
            return false;
        }
        if(str.length()>9){
            System.out.println("长度不能大于9");
            return false;
        }
        if(!str.matches("[0-9]+")){
            System.out.println("只能是数字");
            return false;
        }
        //判断是否是数字的另一种方法
//        for (int i = 0; i < str.length(); i++) {
//            char c = str.charAt(i);
//            if(c<='0'||c>='9'){
//                return false;
//            }
//        }
        return true;
    }

    public static String convertToRoman(String str) {
        String[] romans = {"","I","II","III","IV","V","VI","VII","VIII","IX"};
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            result.append(romans[str.charAt(i)-'0']);
            if (i!=str.length()-1) {
                result.append("-");
            }
        }
        return result.toString();
    }

    //可以使用switch实现，对每个字符进行判断
    public static String convertToRoman2(char number) {
        String result = "";
        switch (number) {
            case '0'->result="";
            case '1'->result="I";
            case '2'->result="II";
            case '3'->result="III";
            case '4'->result="IV";
            case '5'->result="V";
            case '6'->result="VI";
            case '7'->result="VII";
            case '8'->result="VIII";
            case '9'->result="IX";
            default->result="";
        }
        return result;
    }
}

```



#### ＿φ(．．*)1：关于判断非数字

1. 通过`char`的ASCII码值判断

   ```java
           for (int i = 0; i < str.length(); i++) {
               char c = str.charAt(i);
               if(c<='0'||c>='9'){
                   return false;
               }
           }
   ```

2. 通过`正则表达式(reg ex)`

   ```java
   if(!str.matches("[0-9]+"))
   ```



##### 正则表达式

> 编译原理学过

**正则表达式（Regular Expression，简称 regex）**，本质上是一套 **“超级字符串匹配规则”**。

正则表达式的基本构成，就像字母和单词：

- **普通字符**：直接匹配自己。比如正则 `abc` 只能匹配字符串 `"abc"`。
- **元字符（特殊符号）**：有特殊含义的符号，用来表示“某一类”字符。
  - `\d` 匹配任意数字（等价于 `[0-9]`）。
  - `\w` 匹配单词字符（字母、数字、下划线）。
  - `.` 匹配任意一个字符（除换行外）。
- **字符类（用 `[]` 括起来）**：表示“或”关系。
  - `[0-9]` 表示 0 到 9 的任意一个数字。
  - `[a-zA-Z]` 表示任意一个字母。
- **量词（限定次数）**：表示前面的字符出现多少次。
  - `+`：至少出现 1 次。
  - `*`：可以出现 0 次或多次。
  - `?`：出现 0 次或 1 次。
  - `{5}`：必须出现 5 次。
  - `{2,5}`：出现 2 到 5 次。

所以，上面使用的`[0-9]+`表示的就是有0到9的字符组成、且每个字符至少出现一次的情况，即必须是数字组成

[正则表达式详解](#正则表达式详解)

#### ＿φ(．．*)2：关于输入语句

使用`while(true)`循环判断直到输入达成条件

#### ＿φ(．．*)3：关于字符对应替换的方法

1. 使用字符数组`char[]`，将各个字符一一匹配，注意要把char换成int才能作为**索引**输入

   ```java
    String[] romans = {"","I","II","III","IV","V","VI","VII","VIII","IX"};
   
   romans[str.charAt(i)-'0']
   ```

2. 使用`switch`语句

   ```java
    public static String convertToRoman2(char number) {
           String result = "";
           switch (number) {
               case '0'->result="";
               case '1'->result="I";
               case '2'->result="II";
               case '3'->result="III";
               case '4'->result="IV";
               case '5'->result="V";
               case '6'->result="VI";
               case '7'->result="VII";
               case '8'->result="VIII";
               case '9'->result="IX";
               default->result="";
           }
           return result;
       }
   ```



##### 关于`switch`语句

JDK12+对`switch`语句进行了优化，对于赋值操作，可以按如下的方式书写

```java
public static String convertToRoman2(char number) {
        String result = switch (number) {
            case '0'->"";
            case '1'->"I";
            case '2'->"II";
            case '3'->"III";
            case '4'->"IV";
            case '5'->"V";
            case '6'->"VI";
            case '7'->"VII";
            case '8'->"VIII";
            case '9'->"IX";
            default->"";
        };
        return result;
    }
```



相当于把`switch`当作一整句赋值表达式了，所以注意末尾加上分号`;`

##### 如何竖向选中代码

鼠标滚轮中键

or

alt+左键

![竖向选中代码](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260713180448796.png)

### 调整字符串

![练习二：调整字符串](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260713230028625.png)

```java
package com.itheima.test;

/**
 * 调整字符串
 * 给定两个字符串，A和B。
 * A的旋转操作就是将A最左边的字符移动到最右边。
 * 例如，若A='abcde'，在移动一次之后结果就是'bcdea'。
 * 如果不能匹配成功，则返回false
 * 如果在若干次调整操作之后，A能变成B，那么返回True。
 */
public class Test2 {
    static void main(String[] args) {
        String A = "abcde";
        String B = "cdeab";
        String C = "abcdf";

        System.out.println(ifEqualAfterRotate(A, B));//true
        System.out.println(ifEqualAfterRotate(B, C));//false


    }

    public static String rotate(String str) {
        if (str == null || str.isEmpty()) {
            return str;
        }

        StringBuilder sb = new StringBuilder();

        for (int i = 1; i < str.length(); i++) {
            sb.append(str.charAt(i));
        }
        sb.append(str.charAt(0));

        return sb.toString();
    }

    public static boolean ifEqualAfterRotate(String A, String B) {
        if (A == null || A.isEmpty() || B == null || B.isEmpty()) {
            System.out.println("A或B为空");
            return false;
        }
        if (A.length() != B.length()) {
            return false;
        }

        //外层循环用于遍历A移动的所有结果和B进行比较
        for (int i = 0; i < A.length(); i++) {
            //count用于记录A和B的每个字符是否相等的次数
            int count = 0;
            //内层循环用于比较A和B的每个字符是否相等
            for (int j = 0; j < B.length(); j++) {
                if (A.charAt(j) != B.charAt(j)) {
                    //如果A和B的字符不相等，重置count为0
                    count = 0;
                    break;
                }
                count++;
            }
            //如果count等于A的长度，说明A和B的所有字符都相等
            if (count == A.length()) {
                return true;
            }
            //如果count不等于A的长度，说明A和B的字符不相等，移动A一次后继续比较
            A = rotate(A);
        }
        return false;

    }
}

```



＿φ(．．*)：还是对字符串常见方法不熟悉：

1. 获取“旋转”后的串，使用字串获取方法`subString()`

   ```java
   sb = str.subString(1);
   sb.append(str.charAt(0));
   ```

2. 比较两个字符串是否相等，直接用`equals()`方法就行

3. 补充一点：“旋转”还可以通过使用字符数组实现，具体思路类似于队列排序



### 打乱字符串

键盘输入任意字符，打乱其内容

```java
package com.itheima.test;

import java.util.Random;
import java.util.Scanner;

/**
 * 作业2
 * 键盘输入任意字符串，打乱其内容
 */
public class Test3 {
    static void main(String[] args) {
        System.out.println("请输入任意字符字符串：");
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();

        System.out.println(shuffle(str));

    }

    public static String shuffle(String str) {
        char[] chars = new char[str.length()];
        Random random = new Random();
        for (int i = 0; i < str.length(); i++) {
            //注意这里不要直接给index赋值为0，否则字符串的第一个字符还是在第一个位置
            int index = random.nextInt(chars.length);
            //注意字符数组在初始化的时候，会自动填充'\0'，所以这里需要判断是否为'\0'，如果是，说明该位置已经被使用了
            while (chars[index] != '\0') {
                //左闭右开取到0
                index = random.nextInt(chars.length);
            }
            chars[index] = str.charAt(i);
        }
        return new String(chars);
    }
}

```

＿φ(．．*)

[参考答案的打乱方法见](#shuffle)

这个ctrl+左键点击跳转

### 生成验证码

```java
package com.itheima.test;

import java.util.Random;

/**
 * 作业3
 * 生成验证码
 * 内容：可以是小写字母，也可以是大写字母，还可以是数字
 * 规则：
 * 长度为5
 * 内容中是四位字母，1位数字。
 * 其中数字只有1位，但是可以出现在任意的位置。
 */
public class Test4 {
    static void main(String[] args) {
        System.out.println(generateCode());
        System.out.println(generateCode());
        System.out.println(generateCode());
    }

    public static String generateCode() {
        char[] chars = new char[5];
        char[] alpha = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();
        Random random = new Random();

        chars[random.nextInt(5)] = (char) (random.nextInt(10) + '0');
        //注意只剩下四个位置，所以这里需要循环4次，而不是5次
        //否则while循环会无限循环
        for (int i = 0; i < 4; i++) {
            int index = random.nextInt(5);
            while (chars[index] != '\0') {
                index = random.nextInt(5);
            }
            chars[index] = alpha[random.nextInt(alpha.length)];
        }

        return new String(chars);
    }
}

```

也可以先按顺序生成4个随机字母和一个数字，然后再通过以下方法打乱

<a id="shuffle"></a>

```java
//将数组里面的内容打乱
        for (int i = 0; i < arr.length; i++) {
            int index = r.nextInt(arr.length);
            char temp = arr[i];
            arr[i] = arr[index];
            arr[index] = temp;
        }
```

＿φ(．．*)：

1. temp中间变量的打乱方式

2. int转char的方法

   ```java
   (char) (random.nextInt(10) + '0')
   ```



### 统计英文和数字个数

```java
package com.itheima.test;

import java.util.Scanner;

import static java.lang.System.in;

/**
 * 作业4
 * 请编写程序，由键盘录入一个字符串，统计字符串中英文字母和数字分别有多少个。比如：Hello12345World中字母：10个，数字：5个。
 */
public class Test5 {
    public static void main(String[] args) {
        System.out.println("请输入任意字符字符串：");
        Scanner sc = new Scanner(in);
        String str = sc.nextLine();
        count(str);
    }

    public static void count(String str) {
        int alphaCount = 0;
        int digitCount = 0;
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) >= 'a' && str.charAt(i) <= 'z') {
                alphaCount++;
            } else if (str.charAt(i) >= 'A' && str.charAt(i) <= 'Z') {
                alphaCount++;
            } else if (str.charAt(i) >= '0' && str.charAt(i) <= '9') {
                digitCount++;
            }
        }
        System.out.println(str+"中字母：" + alphaCount + "个，数字：" + digitCount + "个");
    }
}

```

＿φ(．．*)

统计英文字母可以先用`toLowerCase()`把大写都转为小写，减少条件分支



### 判断对称

```java
package com.itheima.test;

/**
 * 作业5
 * 请定义一个方法用于判断一个字符串是否是对称的字符串，
 * 并在主方法中测试方法。例如：“abcba”、"上海自来水来自海上"均为对称字符串。
 */
public class Test6 {
    public static void main(String[] args) {
        System.out.println(isSymmetric("abcba"));
        System.out.println(isSymmetric("上海自来水来自海上"));
        System.out.println(isSymmetric("abc"));

    }

    public static boolean isSymmetric(String str) {
        StringBuilder sb = new StringBuilder();
        for (int i = str.length() - 1; i >= 0; i--) {
            sb.append(str.charAt(i));
        }

//        if (sb.toString().equals(str)) return true;
//        return false;
        return sb.toString().equals(str);

    }
}

```

＿φ(．．*)

反转直接用`reverse()`方法

```java
String reStr = sb.reverse().toString();
```



### 判断身份证号码格式

```java
package com.itheima.test;

/**
 * 作业6
 * 我国的居民身份证号码，由由十七位数字本体码和一位数字校验码组成。
 * 请定义方法判断用户输入的身份证号码是否合法，并在主方法中调用方法测试结果。
 * 规则为：号码为18位，不能以数字0开头，前17位只可以是数字，最后一位可以是数字或者大写字母X。
 */
public class Test7 {
    public static void main(String[] args) {
        System.out.println(isIdCardValid("44030419900101001X"));
        System.out.println(isIdCardValid("440304199001010011"));
        System.out.println(isIdCardValid("4403041990a1010011"));
        System.out.println(isIdCardValid("040304199001010011"));
    }

    public static boolean isIdCardValid(String idCard) {
        //先非空判断
        if (idCard == null) return false;
        if (idCard.length() != 18) return false;
        if (idCard.charAt(0) == '0') return false;
        for (int i = 1; i < idCard.length()-1; i++) {
            if (idCard.charAt(i) < '0' || idCard.charAt(i) > '9') return false;
        }
        if ((idCard.charAt(idCard.length()-1) < '0' || idCard.charAt(idCard.length()-1) > '9') && idCard.charAt(idCard.length()-1) != 'X') return false;
        return true;
    }
}

```

＿φ(．．*)：

反复出现的`(idCard.charAt(i)`还是赋值给一个变量去判断更好

- 不赋值就会反复调用同一个方法，效率低
- 而且可读性比较差

### 统计词语出现个数

> 作业题目8
>
> 在String类的API中，有如下两个方法：
>
> ```java
> // 查找参数字符串str在调用方法的字符串中第一次出现的索引，如果不存在，返回-1
> public int indexOf(String str)
> 
> // 截取字符串，从索引beginIndex（包含）开始到字符串的结尾
> public String substring(int beginIndex)
> ```
>
> 请仔细阅读API中这两个方法的解释，完成如下需求。
>
> 现有如下文本：“Java语言是面向对象的，Java语言是健壮的，Java语言是安全的，Java是高性能的，Java语言是跨平台的”。请编写程序，统计该文本中"Java"一词出现的次数。

自行作答：√

```java
package com.itheima.test;

/**
 * 在String类的API中，有如下两个方法：
 *
 * // 查找参数字符串str在调用方法的字符串中第一次出现的索引，如果不存在，返回-1
 * public int indexOf(String str)
 *
 * // 截取字符串，从索引beginIndex（包含）开始到字符串的结尾
 * public String substring(int beginIndex)
 * 请仔细阅读API中这两个方法的解释，完成如下需求。
 *
 * 现有如下文本：“Java语言是面向对象的，Java语言是健壮的，Java语言是安全的，Java是高性能的，Java语言是跨平台的”。请编写程序，统计该文本中"Java"一词出现的次数。
 */
public class Test9 {
    public static void main(String[] args) {
        String str = "Java语言是面向对象的，Java语言是健壮的，Java语言是安全的，Java是高性能的，Java语言是跨平台的";
        System.out.println(count(str, "Java"));
        String str2 = "四是四，十是十，十四是十四，四十是四十。莫把四字说成十，休将十字说成四。若要分清四十和十四，经常练说十和四。";
        System.out.println(count(str2, "四"));
        System.out.println(count(str2, "十"));
        System.out.println(count(str2, "十四"));
        System.out.println(count(str2, "四十"));

    }

    public static int count(String str, String target) {
        //非空判断
        if (str == null || str.length() == 0 || target == null || target.length() == 0) return 0;

        int count = 0;
        while (str.indexOf(target) != -1) {
            count++;
            str = str.substring(str.indexOf(target) + target.length()+1);
        }
        return count;
    }
}

```

＿φ(．．*)：

判断一个**容器（字符串，数组，集合等）**内容为空，可以用`isEmpty()`方法

```java
str.length() == 0
|
str.isEmpty()
```

另一种解法：来自参考答案2

使用`replace()`方法替换，再计算长度差除以被查字符串长度，即可得目标个数

```java
// 替换之后求长度差
    public static int search(String str, String tar) {
        String newStr = str.replace(tar, "");
        int count = (str.length() - newStr.length()) / tar.length();
        return count;

    }
```



# Day11-集合（基础）

为什么要有集合？

集合

综合练习

## 为什么要有集合

- 用数组存储，在数组满的情况下，扩容比较麻烦，而集合能**自动扩容**

- 数组可以存基本数据类型和引用数据类型，**集合只能存引用数据类型**

  > 如果要在集合里存基本数据类型，则要存该基本数据类型对应的*包装类*

## 集合（ArrayList）

### ArrayList的定义

```java
public class ArrayList<E> extends AbstractList<E>
        implements List<E>, RandomAccess, Cloneable, java.io.Serializable
{...}
```

其中`E`代表泛型

```java
package com.heima.arraryListDemo;

import java.util.ArrayList;

public class ArrayListDemo1 {
    public static void main(String[] args) {
        //尖括号内为泛型，这里的泛型为Integer，所以list只能存储Integer类型的对象
        //如果这里尖括号内为String，那么list只能存储String类型的对象
        //泛型可以类比方法的参数，传入这个“类型”，只能存储这个类型的对象
        //JDK7之前是这么写
        ArrayList<Integer> list = new ArrayList<Integer>();
        //JDK7之后可以这么写，后面可以省略泛型但是要保留尖括号
        ArrayList<Integer> list2 = new ArrayList<>();
        System.out.println(list);//[]
        System.out.println(list2);//[]
    }
}

```

注意即使是空的集合，在打印的时候也会有左右方括号`[]`

### ArrayList的成员方法

增删改查

| 方法名                  |      | 说明                                   |
| ----------------------- | ---- | -------------------------------------- |
| `boolean add(E e)`      |      | 添加元素，并返回是否成功               |
| `boolean remove(E e)`   |      | 删除指定元素，并返回是否成功           |
| `E remove(int index)`   |      | 删除指定索引元素，并返回被删除的元素   |
| `E set(int index, E e)` |      | 修改指定索引下的元素，并返回原来的元素 |
| `E get(int index)`      |      | 获取指定索引的元素，返回的是引用       |
| `int size()`            |      | 集合的长度，也就是集合中元素的个数     |

<a id="get()"></a>

#### `add()`方法

能添加：

- 任意与集合泛型类型匹配的任何对象
- 任意与集合泛型类型匹配的自动装箱后的基本类型
- null（通常允许）

```java
package com.heima.arraryListDemo;

import java.util.ArrayList;

public class ArrayListDemo2 {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();
		
        //匹配的对象
        boolean isSuccess = list.add("hello");
        System.out.println(isSuccess);//true
		//null
        boolean isSuccess2 = list.add(null);
        System.out.println(isSuccess2);//true

        System.out.println(list);//[hello, null]


    }
}

```

接下来这里用`ArrayList<Intrger>`补充演示一下能添加自动装箱的基本数据类型

```java
package com.heima.arraryListDemo;

import java.util.ArrayList;

public class ArrayListDemo2_1 {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();

        Integer i = 100;
        boolean isSuccess = list.add(i);
        System.out.println(isSuccess);//true

        isSuccess = list.add(100);
        System.out.println(isSuccess);//true

        isSuccess = list.add(null);
        System.out.println(isSuccess);//true

        System.out.println(list);//[100, 100, null]
        
    }
}

```



#### `remove()`方法

```java
package com.heima.arraryListDemo;

import java.util.ArrayList;

public class ArrayListDemo2_2 {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();

        list.add("aaa");
        list.add("bbb");
        list.add("bbb");
        list.add("ccc");

        System.out.println(list);
        //删除指定元素
        boolean isSuccess = list.remove("bbb");
        System.out.println(isSuccess);
        System.out.println(list);
        //删除不存在的元素，返回false
        isSuccess = list.remove("ddd");
        System.out.println(isSuccess);
        System.out.println(list);
        //删除指定索引的元素，返回被删除的元素
        String removeElement = list.remove(0);
        System.out.println(removeElement);
        System.out.println(list);

    }
}

```



#### `set()`方法

```java
package com.heima.arraryListDemo;

import java.util.ArrayList;

public class ArrayListDemo2_3 {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();

        list.add("aaa");
        list.add("bbb");
        list.add("bbb");
        list.add("ccc");

        System.out.println(list);
        //修改元素
        String oldElement = list.set(0, "AAA");
        System.out.println(oldElement);
        System.out.println(list);

    }
}

```



#### `get()`方法

```java
package com.heima.arraryListDemo;

import java.util.ArrayList;

public class ArrayListDemo2_4 {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();

        list.add("aaa");
        list.add("bbb");
        list.add("bbb");
        list.add("ccc");

        System.out.println(list.get(1));
    }
}

```



JDK21+中，补充了`getFirst()`和`getLast()`方法，分别获取第一个和最后一个元素

#### `size()`方法

```java
package com.heima.arraryListDemo;

import java.util.ArrayList;

public class ArrayListDemo2_5 {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();

        list.add("aaa");
        list.add("bbb");
        list.add("bbb");
        list.add("ccc");

        System.out.println(list.size());
    }
}

```



## 综合练习

### 集合的遍历

基础练习，就是看看怎么遍历

![image-20260714195010057](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260714195010057.png)

```java
package com.heima.test;

import java.util.ArrayList;

/**
 * 集合的遍历方式
 * 需求:定义一个集合，添加字符串，并进行遍历遍历格式参照:[元素1元素2，元素3]。
 */
public class Test1 {
    static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();

        list.add("aaa");
        list.add("bbb");
        list.add("ccc");

        System.out.print("[");
        for (int i = 0; i < list.size(); i++) {
            if(i==list.size()-1){
                System.out.print(list.get(i)+"]");
            }else{
                System.out.print(list.get(i)+",");
            }
        }
    }
}

```



### 集合中添加数字和字符

主要是讲包装类

```java
package com.heima.test;

import java.util.ArrayList;

public class Test2 {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();

        list.add(100);
        list.add(200);
        list.add(300);

        System.out.print("[");
        for (int i = 0; i < list.size(); i++) {
            if(i==list.size()-1){
                System.out.print(list.get(i)+"]");
            }else{
                System.out.print(list.get(i)+",");
            }
        }
    }
}

```

```java
package com.heima.test;

import java.util.ArrayList;

public class Test3 {
    public static void main(String[] args) {
        ArrayList<Character> list = new ArrayList<>();

        list.add('a');
        list.add('b');
        list.add('c');

        System.out.print("[");
        for (int i = 0; i < list.size(); i++) {
            if(i==list.size()-1){
                System.out.print(list.get(i)+"]");
            }else{
                System.out.print(list.get(i)+",");
            }
        }
    }
}

```



#### 基本数据类型及其对应的包装类

| 基本类型      | 包装类          | 默认值（基本/包装） |
| :------------ | :-------------- | :------------------ |
| **`byte`**    | **`Byte`**      | `0` / `null`        |
| **`short`**   | **`Short`**     | `0` / `null`        |
| **`int`**     | **`Integer`**   | `0` / `null`        |
| **`long`**    | **`Long`**      | `0L` / `null`       |
| **`float`**   | **`Float`**     | `0.0f` / `null`     |
| **`double`**  | **`Double`**    | `0.0d` / `null`     |
| **`char`**    | **`Character`** | `'\u0000'` / `null` |
| **`boolean`** | **`Boolean`**   | `false` / `null`    |



### 添加学生对象并遍历

![image-20260714200536455](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260714200536455.png)

```java
package com.heima.test;

public class Student {
    private String name;
    private int age;

    public Student() {
    }

    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    /**
     * 获取
     * @return name
     */
    public String getName() {
        return name;
    }

    /**
     * 设置
     * @param name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * 获取
     * @return age
     */
    public int getAge() {
        return age;
    }

    /**
     * 设置
     * @param age
     */
    public void setAge(int age) {
        this.age = age;
    }

    public String toString() {
        return "Student{name = " + name + ", age = " + age + "}";
    }
}

```

**这里在`Student`类中重写了`Object`（所有类的父类）的`toString()`方法**

```java
package com.heima.test;

import java.util.ArrayList;

public class Test4 {
    public static void main(String[] args) {
        ArrayList<Student> list = new ArrayList<>();

        list.add(new Student("张三", 18));
        list.add(new Student("李四", 19));
        list.add(new Student("王五", 20));

        System.out.print("[");
        for (int i = 0; i < list.size(); i++) {
            if(i==list.size()-1){
                System.out.print(list.get(i)+"]");
            }else{
                System.out.print(list.get(i)+",");
            }
        }
    }
}

```

------

进一步，把对象信息改成键盘录入

```java
package com.heima.test;

import java.util.ArrayList;
import java.util.Scanner;

public class Test5 {
    public static void main(String[] args) {
        ArrayList<Student> list = new ArrayList<>();

        Scanner sc = new Scanner(System.in);


        for (int i = 0; i < 3; i++) {
            System.out.println("请输入第"+(i+1)+"个学生的姓名和年龄");
            String name = sc.next();
            int age = sc.nextInt();
            list.add(new Student(name, age));
        }

        System.out.print("[");
        for (int i = 0; i < list.size(); i++) {
            if(i==list.size()-1){
                System.out.print(list.get(i)+"]");
            }else{
                System.out.print(list.get(i)+",");
            }
        }
    }
}

```



### 添加用户对象并判断是否存在

![image-20260714201748554](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260714201748554.png)

```java
package com.heima.test;

import java.util.ArrayList;

/**
 * 添加用户对象并判断是否存在
 * 需求:
 * 1，main方法中定义一个集合，存入三个用户对象。
 * 用户属性为:id,username,password
 * 2，要求:定义一个方法，根据id查找对应的用户信息。
 * 如果存在，返回true
 * 如果不存在，返回false
 */
public class Test6 {
    static void main(String[] args) {
        ArrayList<User> list = new ArrayList<>();
        list.add(new User("1", "张三", "123456"));
        list.add(new User("2", "李四", "654321"));
        list.add(new User("3", "王五", "123456"));

        System.out.println(findUserById(list, "1"));
        System.out.println(findUserById(list, "2"));
        System.out.println(findUserById(list, "3"));
        System.out.println(findUserById(list, "4"));
    }

    public static boolean findUserById(ArrayList<User> list, String id){
        for (int i = 0; i < list.size(); i++) {
            String uid = list.get(i).getId();
            if(uid.equals(id)){
                System.out.println("用户存在");
                System.out.println(list.get(i));
                return true;
            }
        }
        System.out.println("用户不存在");
        return false;
    }
}

```

＿φ(．．*)：

1. 过长的调用不便于阅读，还是定义一个变量更好

   ```java
   String uid = list.get(i).getId();
               if(uid.equals(id)){...}
   ```

2. `id`还是用`String`比较好



------

进一步查找：找到返回其索引值，未找到返回-1

```java
package com.heima.test;

import java.util.ArrayList;

/**
 * 添加用户对象并判断是否存在
 * 需求:
 * 1，main方法中定义一个集合，存入三个用户对象。
 * 用户属性为:id,username,password
 * 2，要求:定义一个方法，根据id查找对应的用户信息。
 * 进一步查找：找到返回其索引值，未找到返回-1
 */
public class Test7 {
    static void main(String[] args) {
        ArrayList<User> list = new ArrayList<>();
        list.add(new User("001", "张三", "123456"));
        list.add(new User("002", "李四", "654321"));
        list.add(new User("003", "王五", "123456"));

        System.out.println(getIndex(list, "001"));
        System.out.println(getIndex(list, "002"));
        System.out.println(getIndex(list, "003"));
        System.out.println(getIndex(list, "004"));
    }

    public static int getIndex(ArrayList<User> list, String id){
        for (int i = 0; i < list.size(); i++) {
            String uid = list.get(i).getId();
            if(uid.equals(id)){
                System.out.println("用户存在");
                System.out.println(list.get(i));
//                return i;
                return list.indexOf(list.get(i));
            }
        }
        System.out.println("用户不存在");
        return -1;
    }
}

```

＿φ(．．*)：

这两题的逻辑重复，可以实行代码复用，

```java
public static boolean findUserById(ArrayList<User> list, String id){
        return getIndex(list, id) != -1;
    }
```



### 添加手机对象并返回要求的数据

![image-20260714203548596](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260714203548596.png)

```java
package com.heima.test;

import java.util.ArrayList;

/**
 * 添加手机对象并返回要求的数据
 * 需求:
 * 定义Javabean类:Phone
 * Phone属性:品牌，价格。
 * main方法中定义一个集合，存入三个手机对象。
 * 分别为:小米，1000。苹果，8000。锤子2999。
 * 定义一个方法，将价格低于3000的手机信息返回。
 */
public class Test8 {
    static void main(String[] args) {
        ArrayList<Phone> list = new ArrayList<>();
        list.add(new Phone("小米", 1000));
        list.add(new Phone("苹果", 8000));
        list.add(new Phone("锤子", 2999));

        ArrayList<Phone> resultList = getPriceBelow3000(list);
        System.out.println(resultList);
    }

    public static ArrayList<Phone> getPriceBelow3000(ArrayList<Phone> list){
        if(list.isEmpty()){
            System.out.println("集合为空");
            return null;
        }

        ArrayList<Phone> resultList = new ArrayList<>();

        for (int i = 0; i < list.size(); i++) {
            Phone phone = list.get(i);
            if(phone.getPrice() < 3000){
                resultList.add(phone);
            }
        }
        return resultList;
    }

}

```



# Day11-学生管理系统

## 需求分析

[学生管理系统的需求文档](./学生管理系统的需求文档.md)

## 具体代码

```java
package com.heima.studentSystem;

import java.util.ArrayList;
import java.util.Scanner;

public class StudentSystem {
    static void main(String[] args) {
        ArrayList<Student> list = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        // 选择这里建议使用String类型接收用户输入，因为用户输入的可能是数字也可能是字母，甚至其他符号空格
        //使用int的话直接报错
        String choice = "";
        loop:
        while (!choice.equals("5")) {
            System.out.println("-------------欢迎来到黑马学生管理系统----------------");
            System.out.println("1：添加学生");
            System.out.println("2：删除学生");
            System.out.println("3：修改学生");
            System.out.println("4：查询学生");
            System.out.println("5：退出");
            System.out.println("请输入您的选择:");
            choice = sc.next();

            switch (choice) {
                case "1" -> addStudent(list);
                case "2" -> deleteStudent(list);
                case "3" -> setStudent(list);
                case "4" -> getStudent(list);
                case "5" ->{
                    System.out.println("退出系统");
                    break loop;
//                    System.exit(0);//停止虚拟机
                }
                default ->System.out.println("输入有误，请重新输入");
            }
        }
    }

    public static void addStudent(ArrayList<Student> list) {
        Scanner sc = new Scanner(System.in);
        System.out.println("添加学生");
        System.out.println("请输入学生信息:");

        String id;
        while (true) {
            System.out.println("请输入学生ID:");
            id = sc.next();
            if(!checkIdValid(list,id)){
                System.out.println("id已存在，请重新输入");
                continue;
            }
            break;
        }
        System.out.println("请输入学生姓名:");
        String name = sc.next();
        System.out.println("请输入学生年龄:");
        String age = sc.next();
        System.out.println("请输入学生地址:");
        String address = sc.next();
        Student student = new Student(id, name, age, address);
        list.add(student);
        System.out.println("添加学生成功");
        System.out.println(student);
    }

    public static void deleteStudent(ArrayList<Student> list) {
        Scanner sc = new Scanner(System.in);
        System.out.println("删除学生");
        System.out.println("请输入要删除的学生ID:");
        String deleteId = sc.next();
//        for (int i = 0; i < list.size(); i++) {
//            if (list.get(i).getId().equals(deleteId)) {
//                list.remove(i);
//                System.out.println("删除成功");
//                return;
//            }
//        }
        int index = getIndex(list,deleteId);
        if(index != -1){
            list.remove(index);
            System.out.println("id为："+deleteId+"的学生删除成功");
            return;
        }
        System.out.println("未找到id为："+deleteId+"的学生");
        System.out.println("删除失败");
    }

    public static  void setStudent(ArrayList<Student> list) {
        Scanner sc = new Scanner(System.in);
        System.out.println("修改学生");
        System.out.println("请输入要修改的学生id：");
        String id = sc.next();
//        for (int i = 0; i < list.size(); i++) {
//            Student modifyStudent = list.get(i);
//            if (modifyStudent.getId().equals(modifyId)) {
//                System.out.println("请输入修改后的学生信息：");
//                String modifyId2;
//                while (true) {
//                    System.out.println("请输入学生id：");
//                    modifyId2 = sc.next();
//                    if(!checkIdValid(list,modifyId2)){
//                        System.out.println("id已存在，请重新输入");
//                        continue;
//                    }
//                    break;
//                }
//                System.out.println("请输入学生姓名：");
//                String modifyName = sc.next();
//                System.out.println("请输入学生年龄：");
//                String modifyAge = sc.next();
//                System.out.println("请输入学生地址：");
//                String modifyAddress = sc.next();
//
//                Student modifyStudent2 = new Student(modifyId2, modifyName, modifyAge, modifyAddress);
//                int index = getIndex(list,modifyId2);
//                list.set(index, modifyStudent2);
//                System.out.println("修改成功");
//                System.out.println(modifyStudent2);
//                return;
//            }
//        }
        int index = getIndex(list, id);
        if(index == -1){
            System.out.println("未找到id为："+id+"的学生");
            System.out.println("修改失败");
            return;
        }
        System.out.println("请输入修改后的学生信息：");
        String modifyId;
        while (true) {
            System.out.println("请输入修改后的学生id：");
            modifyId = sc.next();
            if(!checkIdValid(list,modifyId)){
                System.out.println("id已存在，请重新输入");
                continue;
            }
            break;
        }

        System.out.println("请输入修改后的学生姓名：");
        String modifyName = sc.next();
        System.out.println("请输入修改后的学生年龄：");
        String modifyAge = sc.next();
        System.out.println("请输入修改后的学生地址：");
        String modifyAddress = sc.next();

        Student modifyStudent = new Student(modifyId, modifyName, modifyAge, modifyAddress);

        list.set(index, modifyStudent);
        System.out.println("修改成功");
        System.out.println(modifyStudent);

    }

    public static void getStudent(ArrayList<Student> list) {
        if(list.isEmpty()) {
            System.out.println("当前无学生信息，请添加后再查询");
            return;
        }
        System.out.println("查询学生");
        System.out.println("id--------姓名-------年龄--------家庭地址");
        for (int i = 0; i < list.size(); i++) {
            Student studentShow = list.get(i);
            if(studentShow == null){
                continue;
            }
            System.out.println(studentShow.getId()+"\t"+studentShow.getName()+"\t"+studentShow.getAge()+"\t"+studentShow.getAddress());
        }
    }

    //id唯一判断
    public static boolean checkIdValid(ArrayList<Student> list,String id) {
        //提高代码复用性
//        if(list.isEmpty()) {
//            return true;
//        }
//        for (int i = 0; i < list.size(); i++) {
//            if (list.get(i).getId().equals(id)) {
//                return false;
//            }
//        }
//        return true;
        int result = getIndex(list,id);
        return result == -1;
    }

    //通过id获取index
    public static int getIndex(ArrayList<Student> list,String id) {
        for (int i = 0; i < list.size(); i++) {
            Student student = list.get(i);
            if (student.getId().equals(id)) {
                return i;
            }
        }
        return -1;
    }
}

```



＿φ(．．*)

1. 接收键盘输入时，建议使用`String`，因为如果使用`int`，在用户输入非数字（英语字母、标点符号、空格等）情况下，代码容易报错

   ```java
   String choice = "";
   ```

2. `main()`方法中的`switch`，不要直接在`case`中写业务逻辑，包装在方法中再进行调用

   ```java
    switch (choice) {
                   case "1" -> addStudent(list);
                   case "2" -> deleteStudent(list);
                   case "3" -> setStudent(list);
                   case "4" -> getStudent(list);
                   case "5" ->{
                       System.out.println("退出系统");
                       break loop;
   //                    System.exit(0);//停止虚拟机
                   }
                   default ->System.out.println("输入有误，请重新输入");
               }
   ```



   1. 停止虚拟机只在严重错误或者图形界面程序需要退出的地方才设置

3. 给代码块（通常是多层循环）打标签；便于一次性跳出多层循环/判断

   > 这里在`main`的`while`循环中有使用

   ```java
   outer:  // 标签放在最外层
   for (int i = 0; i < 10; i++) {
       for (int j = 0; j < 10; j++) {
           for (int k = 0; k < 10; k++) {
               if (k == 5) {
                   break outer; // 这一句会瞬间跳出最外层的 for 循环，程序直接跑到 System.out.println("结束")；
               }
           }
       }
   }
   System.out.println("结束");
   ```

4. 在书写方法时，要注意有没有逻辑复用，有则可以抽离出来写一个新方法再调用，提高代码复用

   > 此处方法内注释的部分就是原先没有复用时的冗长反复的代码

5. 一般使用`if`分支先分出代码量小的分支

   ```
   if(index == -1)
   ```



## 作业

没啥好说的，和练习差不多



# Day12-学生管理系统升级

## 需求文档

[需求文档升级版](./学生管理系统升级版的需求文档.md)

## 代码

```java
package com.heima.studentSystem;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class App {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<User> list = new ArrayList<>();
        list.add(new User("user1", "123456", "123456200101011111", "13800000001"));
        list.add(new User("user2", "123456", "123456200202022222", "13800000002"));
        list.add(new User("user3", "123456", "123456200303033333", "13800000003"));

        String choice = "";
        while (!choice.equals("exit")) {
            System.out.println("欢迎来到学生管理系统");
            System.out.println("请选择操作1登录 2注册 3忘记密码");
            choice = sc.nextLine();
            switch (choice) {
                case "1" -> login(list);
                case "2" -> register(list);
                case "3" -> forgetPassword(list);
                case "exit" -> System.out.println("谢谢使用，再见！");
                default -> System.out.println("输入错误，请重新输入！");
            }
        }
    }

    // 登录
    private static void login(ArrayList<User> list) {
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < 3; i++) {
            // 1. 输入用户名
            System.out.println("请输入用户名");
            String name = sc.nextLine();
            int index = findUser(list, name);
            if (index == -1) {
                System.out.println("用户名不存在，请先注册！");
                return;
            }
            // 2. 输入密码
            System.out.println("请输入密码");
            String password = sc.nextLine();
            // 3. 输入验证码
            String code = generateCode();
            while (true) {
                System.out.println("验证码为：" + code);
                System.out.println("请输入验证码");
                String inputCode = sc.nextLine();
                if (!inputCode.equals(code)) {
                    System.out.println("验证码错误");
                    continue;
                }
                System.out.println("验证码正确");
                break;
            }

            if (!list.get(index).getPassword().equals(password)) {

                System.out.println("密码错误");
                System.out.println("还有" + (2 - i) + "次机会");
                continue;
            }
            System.out.println("登录成功");
            System.out.println("欢迎用户：" + list.get(index).getName());
            // 4. 启动学生管理系统
            StudentSystem ss = new StudentSystem();
            ss.startStudentSystem();
            return;
        }
        System.out.println("3次密码均错误，登录失败");
    }

    // 注册
    private static void register(ArrayList<User> list) {
        Scanner sc = new Scanner(System.in);
        String name = "";
        String password = "";
        String id = "";
        String phone = "";
        int index;
        while (true) {
            System.out.println("请输入用户名");
            name = sc.nextLine();
            index = findUser(list, name);
            if (index != -1) {
                System.out.println("用户名已存在，请重新输入！");
                continue;
            }

            if (!validateName(name)) {
                System.out.println("用户名格式错误，请重新输入！");
                continue;
            }
            break;
        }
        System.out.println("用户名：" + name+"可用");
        while (true) {
            System.out.println("请输入密码");
            String password1 = sc.nextLine();
            System.out.println("请确认密码");
            String password2 = sc.nextLine();
            if (!password1.equals(password2)) {
                System.out.println("两次密码不一致，请重新输入！");
                continue;
            }
            password = password1;
            break;
        }


        while (true) {
            System.out.println("请输入身份证号");
            id = sc.nextLine();
            if (!validateIdCard(id)) {
                System.out.println("身份证号格式错误，请重新输入！");
                continue;
            }
            break;
        }

        while (true) {
            System.out.println("请输入手机号");
            phone = sc.nextLine();
            if (!validatePhone(phone)) {
                System.out.println("手机号格式错误，请重新输入！");
                continue;
            }
            break;
        }
        User user = new User(name, password, id, phone);
        list.add(user);
        System.out.println("注册成功");
        System.out.println(user);


    }

    // 忘记密码
    private static void forgetPassword(ArrayList<User> list) {
        Scanner sc = new Scanner(System.in);
        String name;
        String id;
        String phone;
        int index;
        while (true) {
            System.out.println("请输入用户名");
            name = sc.nextLine();
            index = findUser(list, name);
            if (index == -1) {
                System.out.println("用户名不存在，请先注册！");
                continue;
            }
            break;
        }
        User user = list.get(index);
        while (true) {
            System.out.println("请输入身份证号");
            id = sc.nextLine();
            System.out.println("请输入手机号");
            phone = sc.nextLine();
            if (!validateIdCard(id) || !validatePhone(phone)) {
                System.out.println("身份证号或手机号格式错误，请重新输入！");
                continue;
            }

            //注意身份证最后一位不区分大小写
            if (!user.getId().equalsIgnoreCase(id) || !user.getPhone().equals(phone)) {
                System.out.println("身份证号或手机号错误，账号信息不匹配，请重新输入！");
                continue;
            }
            break;
        }

        //新密码也要两次确认一致才能重置
        String password;
        while (true) {
            System.out.println("请输入新密码");
            password = sc.nextLine();
            System.out.println("请确认新密码");
            String password2 = sc.nextLine();
            if (!password.equals(password2)) {
                System.out.println("两次密码不一致，请重新输入！");
                continue;
            }
            break;
        }
        user.setPassword(password);
        System.out.println("用户" + user.getName() + "密码重置成功");

    }


    //打印集合
//    private static void printList(ArrayList<User> list) {
//        for (User user : list) {
//            System.out.println(user);
//        }
//    }

    //查找用户
    private static int findUser(ArrayList<User> list, String name) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getName().equals(name)) {
                return i;
            }
        }
        return -1;
    }

    //生成验证码
    private static String generateCode() {
        Random random = new Random();
        char[] code = new char[5];
        char[] alphabet = {'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z'};

        code[0] = (char) (random.nextInt(10) + '0');
        for (int i = 1; i < 5; i++) {
            code[i] = alphabet[random.nextInt(alphabet.length)];
        }

        for (int i = 0; i < 5; i++) {
            int index = random.nextInt(5);
            char temp = code[i];
            code[i] = code[index];
            code[index] = temp;
        }
        return new String(code);

    }

    //生成验证码的另一种方法
    private static String generateCode1() {
        //创建字母表集合
        ArrayList<Character> list = new ArrayList<>();
        for (int i = 0; i < 26; i++) {
            list.add((char) (i + 'a'));
            list.add((char) (i + 'A'));
        }
        Random random = new Random();
        char[] code = new char[5];
        code[0] = (char) (random.nextInt(10) + '0');
        for (int i = 1; i < 5; i++) {
            code[i] = list.get(random.nextInt(list.size()));
        }

        //由于字母也是随机的，所以要打乱验证码，只需要打乱数字的位置就可以了
        char temp = code[0];
        int index = random.nextInt(5);
        code[0] = code[index];
        code[index] = temp;


        return new String(code);
    }

    //验证手机号
    private static boolean validatePhone(String phone) {
        return phone.matches("[1-9]+[0-9]{10}");
    }
    private static boolean validateIdCard(String id) {
        return id.matches("[1-9]+[0-9]{16}[0-9Xx]");
    }
    public static boolean validateName(String name) {
        return name.matches("(?=.*[a-zA-Z])[a-zA-Z0-9]{3,15}");
    }

}

```

＿φ(．．*)

### 正则表达式

1. [a-zA-Z0-9#]：表是英文字母，数字，或者井号
2. [0-9]+：至少出现一次
3. [0-9]{3,15}出现3到15次

### 关于`get()`方法的赋值

**`Student s = list.get(index)` 这里的s就是列表中的元素的引用**

> 方法返回的都是堆中的数据
>
> - 基本数据类型由于其内存储的值就是本身，所以在返回（给新变量）的时候，是相当于新创建（复制）了一个相同值的变量
>
> - 引用数据类型由于其内存储的值是其引用，也就是地址值，所以在返回（给新变量）的时候，没有发生新创建一个对象的过程
>
>   ```java
>   Student s = list.get(index)
>   ```
>
>   这里的s虽然*看似创建了一个新的对象*，但是其内部存储的是get()方法返回的、list中原先就有的元素，所有对s进行setter操作也会改变原始数据

[点击查看get()方法](#get())

用s改变其属性，比如

```java
s.setName("zhangsan")
```

其列表中的数据也会该改变

如果想要一个全新的元素，就得使用`new`关键字或者复制函数例如`copyOf()`等

### 简化随机数打乱

```java
private static String generateCode1() {
        //创建字母表集合
        ArrayList<Character> list = new ArrayList<>();
        for (int i = 0; i < 26; i++) {
            list.add((char) (i + 'a'));
            list.add((char) (i + 'A'));
        }
        Random random = new Random();
        char[] code = new char[5];
        code[0] = (char) (random.nextInt(10) + '0');
        for (int i = 1; i < 5; i++) {
            code[i] = list.get(random.nextInt(list.size()));
        }

        //由于字母也是随机的，所以要打乱验证码，只需要打乱数字的位置就可以了
        char temp = code[0];
        int index = random.nextInt(5);
        code[0] = code[index];
        code[index] = temp;


        return new String(code);
    }
```

＿φ(．．*)

1. 生成字母表的方法

   ```java
   ArrayList<Character> list = new ArrayList<>();
           for (int i = 0; i < 26; i++) {
               list.add((char) (i + 'a'));
               list.add((char) (i + 'A'));
           }
   ```

2. 关于随机打乱！

   没必要再次全部打乱，由于字母和数字都是随机抽取的，那么只需要随机调整数字的文职就可以了

### 跨文件调用

![修改学生管理系统main()方法作为启动方法](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260716201833758.png)

![在登录系统中调用学生管理系统](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260716202030931.png)

# Day-13 面向对象进阶（static和继承）

## static

表示静态，是Java中的一个修饰符，可以修饰成员方法成员变量

- 静态成员变量
  - 特点：被该类的所有对象共享
  - 调用方式：类名调用（推荐）or 对象名调用（语法上可以但是不合理）
- 静态成员方法
  - 特点
    - 多用于**测试类和工具类**中
    - JavaBean中很少使用

  - 调用方法：同样推荐通过类名调用，也可以通过对象名调用但是不合理



### static的内存图



静态变量（static）逻辑上属于方法区

> 物理上是和类对象一起放在堆里了

**静态变量是随着类的加载而加载的**，优先于对象出现的

#### JVM的内存

```mermaid
graph TB
    subgraph ThreadPrivate [线程私有区域<br>（每个线程独立）]
        PC[程序计数器<br>PC Register]
        Stack[Java虚拟机栈<br>存放栈帧/局部变量]
        Native[本地方法栈<br>Native Method Stack]
    end

    subgraph ThreadShared [线程共享区域<br>（所有线程共用）]
        Heap[堆内存<br>存放对象实例/数组]
        MethodArea[方法区/元空间<br>存放类元数据/静态变量/常量池]
    end

    PC -- 指向当前执行地址 --> Stack
    Stack -- 持有对象引用（地址）--> Heap
    Stack -- 调用方法时指向类信息 --> MethodArea
    Native -- 底层C/C++方法也能访问 --> Heap
    Native -- 底层C/C++方法也能访问 --> MethodArea
    Heap -- 对象头中记录所属类 --> MethodArea
    MethodArea -- 类加载时建立对象结构 --> Heap
```



所谓内存，主要说的是JVM的内存

内存的逻辑构造和物理实现并不是完全对应的（名字不一样）

逻辑结构上，JVM包括：

- **栈（Stack）**：存放方方法调用的状态（局部变量，参数，返回的地址值）
  - 类比于施工队，用来干活，干完的任务用完就扔
- **堆（Heap）**：存放对象实例，所有`new`出来的东西都放在这里，也就是对象的实际数据，每个存放在这里的数据都会分配到一个地址值
  - 类似于施工队的成果，例如房子，可以放需要相对长期保存而不是用完就丢的东西
- **方法区（Method Area）**：存放类名、方法字节码、静态变量、常量池
  - 类似于建筑的设计图，规定了房子怎么盖（对象通过什么方法创建、具体构成是什么）怎么修改
- **程序计数器（PC Register）**：记录当前执行到了哪一行字节码
  - 计数器小且不出错，不用关注
- **本地方法栈（Native Method Stack）**：为JVM调用的*Naitve方法（例如使用C/C++写的代码）*提供服务
  - 由JVM底层管理，开发者无权管理

##### 本地方法栈

这里补充说明一下

首先，JVM是由C/C++编写的，用来解释执行经过Java编译器也就是javac编译之后的字节码文件的

那么本地方法栈该怎么理解呢？可以和JVM的栈进行类比

我们把要执行的Java代码和JVM一起打包当成一个要执行的程序，在执行这个程序的时候所依赖的栈就是本地方法栈

|            |                                |                                                 |
| ---------- | ------------------------------ | ----------------------------------------------- |
| JVM栈      | 执行“Java字节码”这个虚拟指令集 | 是JVM内部运行Java程序使用的栈                   |
| 本地方法栈 | 执行物理机机器码（CPU指令）    | 是执行“JVM和要执行的Java程序”这个整体所依赖的栈 |

#### 方法区

在物理实现层面，方法区之前是有永久代实现，后来改成原空间实现

> 这个改变具体是是在JDK8+之后
>
> 原先永久代（PermGen）实际上是堆是一部分，也就是使用JVM的堆内存，当其内容过多时，容易OOM（Out Of Memory内存溢出，不够用了）
>
> 而元空间（Metaspace）则不再使用JVM的堆内存，通过JVM向操作系统申请，直接使用本地内存，大幅提高了可用内存量

那么方法区中具体装着什么呢？

1. 类的元数据：类名、字节码
2. 运行时常量池
3. 静态变量
4. 类对象：注意不是某个类的实例对象，而是一个类的`java.lang.Class`

另外感兴趣的话可以去看一下类的元数据和类对象的区别（类似于蓝图和指向蓝图的指示牌）



### 工具类

类可以分为三种：

- `JavaBean类`：用于描述一类事物的
- `测试类`：用来检查其他类是否正确的类，带有`main()`方法，是程序的入口
- `工具类`：不是用来描述一类事物的，而是帮助我们做事的一类类

#### 工具类的要求

1. **类见名知意**：便于理解使用
2. **私有化构造方法**：因为工具类并不用来描述任何事物，不需要也不应该有实例对象
3. **方法定义为静态**：便于通过类名直接调用，毕竟没有实例对象

#### 练习

还挺新奇，以前都没写过工具类

##### 定义数组工具类

![练习-定义数组工具类](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260717172919280.png)

```java
package com.heima.a02staticDemo2;

import java.util.Scanner;

/**
 * 定义数组工具类
 * 需求:在实际开发中，经常会遇到一些数组使用的工具类。请按照如下要求编写一个数组的工具类:ArrayUtil
 * 提供一个工具类方法printArr，用于返回整数数组的内容。
 * 返回的字符串格式如:[10,20,50,34,100](只考虑整数数组，且只考虑一维数组)
 * 提供这样一个工具方法getAerage，用于返回平均分。(只考虑浮点型数组，且只考虑一维数组)
 * 定义一个测试类TestDemo，调用该工具类的工具方法，并返回结果。
 */
public class ArrayUtil {

    //私有化构造方法
    private ArrayUtil() {
    }

    //提供一个工具类方法printArr，用于返回整数数组的内容。
    public static String printArr(int[] arr) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < arr.length; i++) {
            sb.append(arr[i]);
            if (i != arr.length - 1) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    //提供这样一个工具方法getAerage，用于返回平均分。(只考虑浮点型数组，且只考虑一维数组)
    public static double getAerage(double[] arr) {
        double sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }
        return sum / arr.length;
    }
}

```



```java
package com.heima.a02staticDemo2;

public class TestDemo {
    public static void main(String[] args) {
        int[] arr = {10, 20, 50, 34, 100};
        System.out.println(ArrayUtil.printArr(arr));

        double[] arr2 = {10.5, 20.3, 50.2, 34.1, 100.0};
        System.out.println(ArrayUtil.getAerage(arr2));
    }
}

```



##### 定义学生工具类

![定义学生工具](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260717175354668.png)

```java
package com.heima.a03staticDemo03;

/**
 * 定义学生工具类
 * 需求:定义一个集合，用于存储3个学生对象。学生类的属性为:name、age、gender定义一个工具类，用于获取集合中最大学生的年龄。
 */
public class StudentUtil {
    //私有构造方法
    private StudentUtil() {

    }
    //提供一个工具类方法，用于获取集合中最大学生的年龄。
    public static int getMaxAge(Student[] students) {
        int maxAge = 0;
        for (int i = 0; i < students.length; i++) {
            if (students[i].getAge() > maxAge) {
                maxAge = students[i].getAge();
            }
        }
        return maxAge;
    }

}

```



```java
package com.heima.a03staticDemo03;

public class TestDemo {
    static void main(String[] args) {
        Student[] students = {
                new Student("张三", 18, "男"),
                new Student("李四", 20, "男"),
                new Student("王五", 19, "男")
        };
        int maxAge = StudentUtil.getMaxAge(students);
        System.out.println(maxAge);
    }
}

```

首先这里有一个明显的错误，就是直接用`student`类创建数组了，不合适，应当使用`ArrayList`

```java
ArrayList<Student> students = new ArrayList<>();
        students.add(new Student("张三", 18, "男"));
        students.add(new Student("李四", 20, "男"));
        students.add(new Student("王五", 19, "男"));

        int maxAge = StudentUtil.getMaxAge(students);
        System.out.println(maxAge);
```



＿φ(．．*)：还是要注意适时设置变量接收反复调用的数据

```java
public static int getMaxAge(Student[] students) {
        int maxAge = 0;
        for (int i = 0; i < students.length; i++) {
            if (students[i].getAge() > maxAge) {
                maxAge = students[i].getAge();
            }
        }
        return maxAge;
    }
```

这里的`age`被反复查询，可以改为

```java
public static int getMaxAge(ArrayList<Student> students) {
        int maxAge = 0;
        for (int i = 0; i < students.size(); i++) {
            int age = students.get(i).getAge();
            if (age > maxAge) {
                maxAge = age;
            }
        }
        return maxAge;
    }
```



### `static`的注意事项

- 静态方法只能访问静态方法和静态变量
- 非静态方法可以访问静态方法和静态变量，也可以访问非静态的成员变量和非静态的成员方法
- 静态方法中没有this关键字

![静态和非静态](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260719153332090.png)

静态的东西是属于类本身的，非静态的是属于类的实例对象

而this关键字是默认指向当前方法调用者的地址的，因为方法调用者在调用方法时会传入自身的地址值，不过可以省略，所以一般不写

#### 代码体现

![this是调用者的地址值](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260719225631755.png)

#### 内存的角度

静态的东西是属于类的，是随着类的加载而加载

非静态的东西是属于对象的，在没有创建的时候是没有加载的



由于加载的时机不同，静态一般都在非静态之前加载，所以静态压根找不到非静态，而非静态能找到静态的

------

这里补充一个容易忽略的事实，那就是**`main()`方法也是静态的**，而且是属于其所在类的

所以，在`main()`方法中，不能直接调用非静态的方法，要通过对应的实例对象进行调用

```java
public class Demo {
    public void sayHello() {
        System.out.println("Hello");
    }

    public static void main(String[] args) {
        // ❌ 错误写法：sayHello(); // 编译报错
        // ✅ 正确写法：
        Demo demo = new Demo(); // 先在堆中创建实例
        demo.sayHello();       // 通过实例调用
    }
}
```



不过一般在实际开发中，一般不让`main()`“背负太多业务逻辑”，只作为启动按钮

```java
public class Application {
    // 业务非静态方法
    public void run() {
        System.out.println("应用启动了");
    }

    // 入口只用 new 一下，把控制权交给非静态环境
    public static void main(String[] args) {
        Application app = new Application();
        app.run(); // 进入面向对象的世界
    }
}
```

[点击回顾main()方法补充知识](#关于main())



## 继承（OOP三大特性2/3）

先来回顾一下封装（OOP三大特性1/3）

封装：对象代表什么，就得封装对应的数据，并提供数据对应的行为



### 继承的定义

- `extends`关键字，用来将两个类之间建立继承关系
- 子类（派生类），基类（超类）



```java
public class Student extends Person{...}
```



两个类之间存在相同（共性）的内容，并满足子类是基类中的一种，可以考虑通过继承来优化代码



子类继承基类的方法属性，同时可以改写部分方法或者进行拓展



### 继承的特点

Java只支持单继承，不支持多继承，但支持多层继承

> 这点和C++不同，后者可以多继承



不过在Java中，继承向上是有终点的，**任何一个类的直接或者间接继承于`Object`**

> JVM在运行的时候会默认给没有设置基类的类设置`Object`为其基类

#### 小练习

![小练习](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260720212442260.png)

一个类能调用的方法（变量）：

- 自身的成员方法
- 继承而来的方法，要求是基类的非私有方法
  - 显示继承的基类方法
  - 注意还有`Object`

![一个类可以调用的方法](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260720213705729.png)



### 子类继承到的内容

| 子类对基类的继承 | 非私有         | 私有             |
| ---------------- | -------------- | ---------------- |
| 构造方法         | 不能继承       | 不能继承         |
| 成员变量         | 能继承，能调用 | 能继承，不能调用 |
| 成员方法         | 能继承         | 不能继承         |

#### 构造方法

构造方法都不能被继承

构造方法的定义就是要和类名一样，继承下来违反了定义

> 一般一个Java文件中只能有一个类，这是规范写法
>
> 实际上可以有多个类，但是只能有一个public类

##### 补充1：关于子类的加载

子类加载会把其**所有基类都加载进去**

**所以任何类加载都会把`Object`加载进去**

假设你写了一个空类：

```java
public class Empty {
    public static void main(String[] args) {
        System.out.println("Hello");
    }
}
```



当启动这个类时，JVM 实际加载的类清单（简化版）包括：

1. `Empty`
2. `java.lang.Object`（因为 Empty 默认继承 Object）
3. `java.lang.System`（因为调用了 System.out）
4. `java.io.PrintStream`（因为 System.out 的类型）...

所以，一个简单的 `Hello World` 背后，JVM 默默加载了几十个基础类，而 `Object` 永远是最先被加载的那几个之一。

##### 补充2：默认导包

上面补充一中加载的`java.lang.System`并没有导包就直接使用了，因为它属于Java的核心语言包`java.lang`，编译期默认导入，但是补充一中的`java.io.PrintStream`并不属于自动导包的范畴，它被加载是因为被`java.lang.Syatem`调用了

以上很容易混淆的一个点是导包的行为是否具有传递性

答案是**导包不具有传递性**

------

结合补充4解释说明一下

导包不具有传递性，就说不能说我导包了A，而A中导包了B，所以我就可以直接使用B中的类了，

 而默认导包的例子相当于在说，A是自动导包的，A中导包使用了B，所以AB都会都会被加载到内存，但是B是因为被A导包并使用了而加载到内存的，而不是B通过A自动导包了

从字节码的角度来说，我运行的代码不能直接使用B是因为没有显式的使用importB包，所以在我运行的代码的字节码中，所有有关B包的代码没有今生正确的替换，导致编译没法通过，而A包显式的导入了B包，所以可以正常使用B包中的内容



##### 补充3：导包和加载的区别

| 行为            | 发生阶段                 | 执行者                        |
| :-------------- | :----------------------- | :---------------------------- |
| 导包（import）  | 编译期（`javac` 执行时） | Java 编译器（`javac`）        |
| 加载（Loading） | 运行期（`java` 执行时）  | JVM 的类加载器（ClassLoader） |

两个完全独立的行为，导包不会触发加载

##### 补充4：关于导包

<a id="导包的原理"></a>

导包实际上是一个 **“缩写替换规则”**，在`import java.util.ArrayList`之后，相当于告诉编译器：“你在代码里写 `ArrayList` 的时候，帮我自动补全成`java.util.ArrayList`”。

而在编译之后的`.class`字节码文件中，所有类名都已经变成了全限定名（`java/util/ArrayList`），**`.class` 字节码文件里根本不存在 `import` 这个指令**

> 也就是说，如果只写了import命令但是没有new比如ArrayList，那么JVM也不会加载ArrayList.class

#### 成员变量

在`new`一个派生类时，内存中会包含其基类的成员变量，但是私有的无法直接访问



首先要说明的是，一个子类的实例对象在被创建时，其内部不只有子类的实例对象，还有嵌套创建的基类实例对象最为子类对象的一部分

![嵌套创建展示](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260722234118629.png)

图片中稍微有点乱

总体就是不能被访问

#### 成员方法

在刚刚的图中也有提及，这里重新整理逻辑说明



首先，“**继承**”在Java属于中，不仅仅指“内存里有”，更指“子类代码能直接访问/重写（Override）”。

私有方法不能继承，主要体现在这两个方面：

**（1）不能“重写（Override）”**

- `private` 方法对子类不可见，所以子类无法像重写 `public` 方法那样，在子类中写一个签名完全一样的方法去覆盖它。
- 如果你在子类中写了一个同名方法，那只是创建了一个**全新的、只属于子类的方法**，和父类的私有方法没有任何关系（编译器不会认为这是重写）。

**（2）不能“直接调用”**

- 这是最核心的区别。虽然父类的私有方法字节码存在于元空间，子类对象也通过内部指针可以定位到它，但编译器在语法层面直接屏蔽了子类源码中对该方法的直接引用（`super.privateMethod()` 会报错）。



##### 虚方法表

虚表（Virtual Method Table, vtable）是JVM在方法区（元空间）为每个类维护的一个“**方法地址数组**”

数组中按顺序存储了该类的所有**虚方法**的地址

对于继承关系的类，如果基类方法被重写，则子类的虚方法表中原先方法的地址被重写后的方法的地址覆盖

###### 虚方法

可以被重写的实例方法，以下方法就不属于虚方法

- **`static` 方法**：属于类，不走虚表，用 `invokestatic` 直接调用。
- **`private` 方法**：子类不可见，无法重写，不走虚表。
- **`final` 方法**：禁止重写，不走虚表。

###### 动态绑定和静态绑定

首先来讲讲静态绑定和动态绑定的定义，这里是根据这里两种绑定在Java中的具体实现来讲解的

**静态绑定（Static Binding）**

- 定义：

  - 在**编译期间**（即代码被转换成字节码 `.class` 文件时），
  - 编译器就已经确定好要调用哪个方法，
  - 并把该方法的**内存地址（或偏移量）直接写入字节码指令**。

- 特征：

  - 无多态性（无法根据实际对象改变行为）

- Java中属于静态绑定的行为

  - `static` 方法（静态方法）。
  - `private` 方法（私有方法）。
  - `final` 方法（最终方法，不可重写）。
  - `super` 调用。

- 示例

  ```java
  class Animal { static void eat() { ... } }
  Animal a = new Dog();
  a.eat(); // 编译时直接确定为调用 Animal.eat，不管 a 实际指向谁。
  ```

  也即是说，在编译的时候，输出的字节码不会区解析引用a，直接就用`Animal.eat()`这个固定入口

  也就是说，即使写的是下面的代码也是不会报空指针异常的

  ```java
  Animal a = null; a.eat();
  a.eat();
  ```

  （尝试过了，真不会报错）



**动态绑定（Dynamic Binding）**

- 定义：
  - 在**运行期间**（即程序执行到该行代码时），JVM 根据**对象的实际类型**来动态查找并决定具体调用哪个方法。
  
- 特征：

  - 速度稍微慢一些，但是使用虚表开销极小
  - 支持多态、方法重写

- Java中的动态绑定

  - **普通可重写的实例方法**（非 `private`、非 `static`、非 `final`）。
  - 字节码中的 `invokevirtual` 指令。

- 举例

  ```java
  class Animal { void eat() { ... } }
  class Dog extends Animal { @Override void eat() { ... } }
  
  Animal a = new Dog();
  a.eat(); // 编译时不确定，运行时通过虚表查到 a 实际是 Dog，执行 Dog.eat。
  ```



###### 动态语言实现动态绑定

Java是静态语言，也就是是类型检查发生在编译期的语言

而Python/Smalltalk则是动态语言，能在运行中动态的增删方法

其方法上的调用都是动态的

> 这里所谓运行时动态的增删方法是指，对u有动态语言来说，可以在运行的程序中书写某种逻辑，直接修改内存中的方法；而对于Java来说，一般编译之后就不可修改内存中的虚表中的方法引用地址了（虽然也有办法改）
>
> 代码上表现类似于，定义某个函数，然后直接将函数像示例对象一样赋值给类的方法引用，从而替换掉原来的方法
>
> ```python
> class Animal:
>     pass
> 
> # 1. 定义一个普通函数（注意：self 作为第一个参数）
> def speak(self):
>     return "我发出了声音"
> 
> # 2. 把这个函数动态地挂载到 Animal 类上，当作实例方法
> Animal.speak = speak
> 
> # 3. 创建实例，调用这个刚加进去的方法
> dog = Animal()
> print(dog.speak())  # 输出：我发出了声音 （完全正常执行！）
> ```

那动态方法的动态绑定是如何实现的呢？

以`Python`为例，

每个对象内部都有一个字典（`__dict__`），以**方法名字符串**为键，函数地址为值。当你调用 `obj.method()` 时，Python 解释器会去 `obj.__dict__`（然后查类字典、父类字典）里查找字符串 `'method'`，找到对应的函数地址后执行。这就是动态语言的经典实现方式，也叫**消息分发**。

###### 补充：基类引用指子类

 `基类引用 变量 = new 子类对象();` 时

如果没有虚方法表，就无法进行重写操作

因为编译器在编译时的类型检查是严格按照变量的引用的类型来的，而非new关键字后的东西

所以编译器在查找数据时，是按照变量的引用类型来查找的，这里也就是基类的类型结构（基类.class）

如果没有虚表，编译器能查的就只有子类对象的基类部分，也就只能查到基类的方法了，没法看到子类重写的方法，也就没法调用了

![没有虚表的方法调用图示](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260730203202130.png)

<a id="向上转型没法调用子类特有的成员"></a>

p.s.仔细想想，如果编译器读不到子类重写的方法被虚表解决了，但是根据以上说明，子类中特有的变量和成员方法还是读不到，这怎么解决呢？答案是没有解决，如果在这种基类引用指向子类对象的情况下，就是没法调用子类特有的成员变量和成员方法，如果调用就报错

![没法调用子类特有的成员](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260730204514859.png)

既然没法解决这个调用子类中特有的成员的问题，那为啥还要用`基类引用 变量 = new 子类对象();`呢？

实际上这就是多态的一种体现条件，[点击查看具体应用](#多态的具体应用)

##### `Object`提供的11个方法

由于类会继承其基类所有的虚方法，`Object`是所有类的基类

| 方法名                                | 所属类别 | 是否需要重写？                       |
| :------------------------------------ | :------- | :----------------------------------- |
| `toString()`                          | 通用     | **强烈建议重写**（方便查看对象数据） |
| `equals()`                            | 通用     | **按业务逻辑重写**（比较内容时）     |
| `hashCode()`                          | 通用     | **与 `equals` 联动重写**（用于集合） |
| `getClass()`                          | 通用     | 无需重写（`final` 方法，直接可用）   |
| `wait()` / `notify()` / `notifyAll()` | 线程同步 | 无需重写（线程调度用）               |
| `clone()`                             | 特殊     | 需实现 `Cloneable` 才能用            |
| `finalize()`                          | 特殊     | **已废弃，不要使用**                 |



#### 内存分析工具

暂时不掌握



### 继承中成员变量的访问特点



**就近原则**：对于一个重名变量，调用时会按照“**局部变量->所在类成员变量->所在类基类的成员变量->逐级往上**”去查找

举例：下方例子中，打印的`name`优先是`childShow()`的局部变量，接着是子类的成员变量，然后是基类的成员变量

```java
package com.heima.extendsDemo.extendDemo04;

public class Parent {
    String name = "parent";
}

```

```java
package com.heima.extendsDemo.extendDemo04;

public class Child extends Parent {
    String name = "child";

    public void childShow(){
        String name = "childShow";
        System.out.println(name);
    }
}

```

```java
package com.heima.extendsDemo.extendDemo04;

public class Test {
    static void main(String[] args) {
        Child child = new Child();
        child.childShow();
    }
}

```

> p.s.如果想**改变查找的起点**，使用`this`和`super`关键字
>
> `name`是从局部位置开始查找
>
> `this.name`是从当前类的成员位置向上找
>
> `super.name`是从基类成员位置上找
>
> ```java
> package com.heima.extendsDemo.extendDemo04;
> 
> public class Child extends Parent {
>     String name = "child";
> 
>     public void childShow(){
>         String name = "childShow";
>         System.out.println(name);//childShow
>         System.out.println(super.name);//parent
>         System.out.println(this.name);//child
>     }
> }
> ```

### 继承中成员方法的访问特点

和成员变量一样，就近原则，可使用`super`

```java
package com.heima.extendsDemo.extendsDemo3;

public class Test2 {
    public static void main(String[] args) {
        Student student = new Student();
        student.lunch();
        OverseaStudent overseaStudent = new OverseaStudent();
        overseaStudent.lunch();
    }
}


class Person{

    public void eat(){
        System.out.println("person eat");
    }

    public void drink(){
        System.out.println("person drink");
    }
}

class Student extends Person{
    public void lunch(){
        eat();
        drink();
        System.out.println("student-----lunch");

        this.eat();
        this.drink();
        System.out.println("student-----thislunch");

        super.eat();
        super.drink();
        System.out.println("student-----superlunch");

    }
}

class OverseaStudent extends Person{
    public void eat(){
        System.out.println("oversea student eat");
    }
    public void drink(){
        System.out.println("oversea student drink");
    }
    public void lunch(){
        eat();
        drink();

        System.out.println("oversea student-----lunch");

        this.eat();
        this.drink();
        System.out.println("oversea student-----thislunch");

        super.eat();
        super.drink();
        System.out.println("oversea student-----superlunch");
    }
}
```

运行结果

```java
D:\Java\jdk-25.0.1\bin\java.exe -javaagent:D:\idea\lib\idea_rt.jar=51838 -Dfile.encoding=UTF-8 -Dsun.stdout.encoding=UTF-8 -Dsun.stderr.encoding=UTF-8 -classpath D:\java_course\java_basic_code\out\production\day013-code com.heima.extendsDemo.extendsDemo3.Test2
person eat
person drink
student-----lunch
person eat
person drink
student-----thislunch
person eat
person drink
student-----superlunch
oversea student eat
oversea student drink
oversea student-----lunch
oversea student eat
oversea student drink
oversea student-----thislunch
person eat
person drink
oversea student-----superlunch
```

#### 方法的重写

方法的重写，当基类的方法不能满足子类的需求时，需要重写方法

1. 方法声明不变

2. `@Override`注解标识重写方法，能帮忙检测语法问题，给JVM看的注释

   > 这里的语法问题是针对重写的，也就是说一个正常的方法但是不符合重写规范注释也会提示

![@Override注释](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260728165135785.png)

#### 重写的注意事项

1. 重写的方法声明不变（方法名称和形参列表）

2. 重写时，子类的方法权限必须大于等于基类（public>protected>private）

3. 重写时，子类的返回值类型必须**小于等于**基类的返回值类型

   > 这里的小于等于是指
   >
   > 如果子类方法的返回值如果是基础数据类型，则必须完全相同
   >
   > 如果子类的返回值类型是引用类型，则其必须是基类的子类或间接子类

4. 非虚方法（私有静态final）不能被重写

#### 方法重写小练习

![image-20260728170300607](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260728170300607.png)

相对简单，就是注意：对于重写方法时，**只需要在原先方法上增加行为**的情况，可以使用`super`调用原方法

```java
package com.heima.extendsDemo.test;

public class Dog {
    public void eat(){
        System.out.println("吃狗粮");
    }

    public void drink(){
        System.out.println("喝水");
    }

    public void guard(){
        System.out.println("看家");
    }
}

```

```java
package com.heima.extendsDemo.test;

public class SharPei extends Dog {
    @Override
    public void eat(){
        super.eat();
        System.out.println("吃骨头");
    }
}

```



### 继承中构造方法的访问特点

1.基类的构造方法不能被子类继承

2.子类中所有的构造方法会**默认先访问基类的无参构造，再执行自身的构造方法**

> 给子类实例对象中的基类成员变量部分进行初始化，子类可能会拥戴基类的属性

**子类的构造方法默认第一句（有效语句，注释不算）就是`super()`**，写不写都会存在；但是如果写了，就应当保持第一句为`super()`

如果想要使用有参构造，得手动调用`super(T t)`

```java
package com.heima.extendsDemo.extendsDemo05;

public class Person {
    String name;
    int age;

    public Person() {
        System.out.println("父类无参构造方法");
    }

    public Person(String name, int age) {
        System.out.println("父类有参构造方法");
        this.name = name;
        this.age = age;
    }

}

```



```java
package com.heima.extendsDemo.extendsDemo05;

public class Student extends Person{
    public Student() {
        //子类构造方法默认一个父类构造方法，而且必须在有效语句的第一行
        super();
        System.out.println("子类无参构造方法");
    }

    public Student(String name, int age) {
        super(name, age);
        System.out.println("子类有参构造方法");
    }
}

```



```java
package com.heima.extendsDemo.extendsDemo05;

public class Test {
    static void main(String[] args) {
        Student student = new Student();
        Student student1 = new Student("张三", 18);
    }
}

```



```java
D:\Java\jdk-25.0.1\bin\java.exe -javaagent:D:\idea\lib\idea_rt.jar=60606 -Dfile.encoding=UTF-8 -Dsun.stdout.encoding=UTF-8 -Dsun.stderr.encoding=UTF-8 -classpath D:\java_course\java_basic_code\out\production\day013-code com.heima.extendsDemo.extendsDemo05.Test
父类无参构造方法
子类无参构造方法
父类有参构造方法
子类有参构造方法

```



### `this`和`super`关键字总结

this是当前方法调用者的地址值

this在JVM眼里是一个局部变量，对象被创建的会赋值

------

super表示在该类的实例对象中，基类的存储空间

注意不是一个实际的基类对象，而是所在的类的实例对象的基类部分

------

super和this的区别可以在构造方法中很好的体现

前面我们知道，`super()`调用的是基类的构造方法

那`this(...)`调用的是什么呢？

是这个类中其他的构造方法，同样也要在第一行且不可以和`super()`重复

```java
class Student {
    String name;
    int age;
    
    // 无参构造
    public Student() {
        this("匿名", 18); // 调用下面的构造方法
    }
    
    // 有参构造
    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }
}
```



### 练习和作业

#### 练习1

![练习1](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260728190027629.png)

```java
package com.heima.extendsDemo.test1;

public class Employee {
    String workId;
    String name;
    double salary;

    public Employee() {
    }

    public Employee(String name, String workId, double salary) {
        this.name = name;
        this.workId = workId;
        this.salary = salary;
    }



    public void work(){
        System.out.println("员工" + name + "正在工作");
    }

    public void eat(){
        System.out.println("员工" + name + "正在吃米饭");
    }

    /**
     * 获取
     * @return workId
     */
    public String getWorkId() {
        return workId;
    }

    /**
     * 设置
     * @param workId
     */
    public void setWorkId(String workId) {
        this.workId = workId;
    }

    /**
     * 获取
     * @return name
     */
    public String getName() {
        return name;
    }

    /**
     * 设置
     * @param name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * 获取
     * @return salary
     */
    public double getSalary() {
        return salary;
    }

    /**
     * 设置
     * @param salary
     */
    public void setSalary(double salary) {
        this.salary = salary;
    }

    public String toString() {
        return "Employee{workId = " + workId + ", name = " + name + ", salary = " + salary + "}";
    }
}

```

```java
package com.heima.extendsDemo.test1;

public class Manager extends Employee{
    double bonus;

    public Manager() {
    }

    public Manager(String workId,String name, double salary, double bonus) {
        super(workId, name, salary);
        this.bonus = bonus;
    }

    @Override
    public void work(){
        System.out.println("经理" + getName() + "正在工作：管理其他人");
    }

    public void manageBonus(Manager manager, double bonus){
        manager.setBonus( bonus);
        System.out.println("经理" + getName() + "给" + manager.getName() + "的奖金是：" + manager.getBonus());
    }



    /**
     * 获取
     * @return bonus
     */
    public double getBonus() {
        return bonus;
    }

    /**
     * 设置
     * @param bonus
     */
    public void setBonus(double bonus) {
        this.bonus = bonus;
    }

    public String toString() {
        return "Manager{bonus = " + bonus + "}";
    }
}

```

```java
package com.heima.extendsDemo.test1;

public class Cook extends Employee{
    public Cook () {
        super();
    }
    public Cook (String name, String workId, double salary) {
        super(name, workId, salary);
    }

    @Override
    public void work() {
        System.out.println("员工" + getName() + "正在炒菜");
    }
}

```

```java
package com.heima.extendsDemo.test1;
/**
 * 练习：带有继承结构的标准JavaBean类
 *
 * 请根据以下要求设计出合理的继承体系，并为每个类写出标准的JavaBean类。
 *
 * 要求：
 * 1. 经理
 *    成员变量：工号，姓名，工资，管理奖金
 *    成员方法：
 *       工作（管理其他人）
 *       吃饭（吃米饭）
 *
 * 2. 厨师
 *    成员变量：工号，姓名，工资
 *    成员方法：
 *       工作（炒菜）
 *       吃饭（吃米饭）
 *
 * 提示：
 *  - 思考经理和厨师的共性，提取一个共同的父类（例如：员工类）。
 *  - 父类包含共同的属性和方法，子类可以扩展自己特有的属性和方法。
 *  - 注意方法的重写：子类可以重写父类的工作方法和吃饭方法来体现各自的特点。
 */
public class Test {
    static void main(String[] args) {
        Manager manager = new Manager("0001", "张三", 5000, 500);
        Cook cook = new Cook("0002", "王五", 3000);

        System.out.println( manager);
        manager.work();
        manager.eat();
        manager.manageBonus(manager, 500);

        System.out.println(cook);
        cook.work();
        cook.eat();
    }
}

```

运行结果

```
D:\Java\jdk-25.0.1\bin\java.exe -javaagent:D:\idea\lib\idea_rt.jar=65511 -Dfile.encoding=UTF-8 -Dsun.stdout.encoding=UTF-8 -Dsun.stderr.encoding=UTF-8 -classpath D:\java_course\java_basic_code\out\production\day013-code com.heima.extendsDemo.test1.Test
Manager{bonus = 500.0}
经理0001正在工作：管理其他人
员工0001正在吃米饭
Employee{workId = 王五, name = 0002, salary = 3000.0}
员工0002正在炒菜
员工0002正在吃米饭
```



作业没啥问题



# Day14-面向对象进阶（多态&包&final&权限修饰符&代码块）

## 多态（面向对象三大特征3/3）

回顾一下，封装说的是对象代表什么，就封装对应的数据并提供数据对应的行为



多态：就是多种形态，分为两种

- 编译时多态：**方法重载**，编译器根据传入参数不同区分重载方法

  > 注意重载和重写在这里的地位是不一样的

- 运行时多态：**动态绑定**（后期绑定/动态分派），也就是**“在运行时，根据对象的实际类型（而不是引用类型），来决定调用哪个方法。”**

这里主要讲的多态就是运行时的多态

### 多态的定义

**动态绑定**（后期绑定/动态分派），也就是**“<span style="background:#FFFF99;">在运行时，根据对象的实际类型（而不是引用类型），来决定调用哪个方法。</span>”**

#### 多态举例

```java
// ❌ 没有多态：你必须针对每一个具体动物写一个方法
class Feeder {
    public void feed(Dog d) { d.eat(); } // 只认狗
    public void feed(Cat c) { c.eat(); } // 只认猫
    // 每来一种新动物，你就要修改 Feeder 类！完全违背“开闭原则”
}
```

这里是用了重载的方式，去书写很多个，不过如果方法中别的逻辑相同，只是作用对象类型不同就显得有点冗余了

所以多态就是专门解决这个问题的

```java
// ✅ 有多态（父类引用作为参数）：
class Feeder {
    public void feed(Animal a) { // 这里是关键：接收“父类引用”！
        a.eat(); // 运行时，JVM 会根据传入的实际对象去调用对应的重写方法
    }
}

// 调用时：
Feeder f = new Feeder();
f.feed(new Dog()); // 传狗执行狗逻辑
f.feed(new Cat()); // 传猫执行猫逻辑
```

基类作为参数就可以接收子类对象

想这样的东西应用在哪里呢？

[请看多态的实际应用](#多态的具体应用)

#### 多态的前提（体现条件）

体现多态有两个条件：

1. **方法重写（Override）**：看，只是多态的条件之一，自己是无法体现多态的

   > 方法重写自己只能说明子类能覆盖基类的方法，不能说明多态的实际含义
   >
   > 另外有方法重写也暗含了必须有继承关系

2. **向上转型**：也就是基类引用指向子类对象

   ```java
   Parent child = new Child()
   ```



#### 多态的实际应用

<a id="多态的具体应用"></a>

##### 应用一：跨厂商支付

如果不使用多态，则业务代码里会塞满 `if (type == "alipay") { ... } else if (type == "wechat") { ... }`。每加一个新渠道（比如银行直连），你就要去改核心业务代码（也就是增加上面的if分支），风险极高。

```java
// 1. 定义统一接口（统一结构）
interface Payment { void pay(); }

// 2. 各家实现（不同细节）
class AliPay implements Payment { void pay() { // 调阿里API } }
class WechatPay implements Payment { void pay() { // 调微信API } }

// 3. 业务代码（只认统一结构，不关心细节）
class OrderService {
    public void checkout(Payment payment) { // 这里用的是基类/接口引用！
        payment.pay(); // 运行时，传入的是阿里就执行阿里逻辑，传入微信就执行微信逻辑
    }
}
```

总结下来就是：实际生产中，不同厂商公司的代码风格是不同的，多态可以很好的实现兼容

##### JDBC数据库连接

整不明白，之后再补充

### 多态调用成员的特点

好这里其实是一个不准确的表述，多态理论上只发生在方法上，但是这里放在一起讲了

在调用成员时：

- 变量调用：编译看左边，运行看左边
- 方法调用：编译看左边，运行看右边

其中的左边表示引用的声明类型，例如下面中的`Animal`

右边是指对象的实际类型，例如下面的`Dog`

```java
Animal dog = new Dog();
```

而所谓“编译看”什么，指的是“**编译检查**”就是说通过编译器的条件，

比如如果dog并不继承animal，则方法和变量调用都会报错

![变量编译看左边](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260801180813575.png)

![方法编译同样看左边](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260801181022852.png)

而所谓“运行看”，指的是“运行时赋值”也就是实际使用的是基类的“值”还是子类的“值”；（此处用“值”来指泛指变量或方法的实际细节，而不是平时说的例如返回值取值之类的具体值）

其中**变量没有多态**，即使子类中重新定义了重名的变量赋了不同的值，调用时还是会用基类的“值”，这个叫“**字段隐藏**”

![变量“值”还看左边](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260801181643517.png)

但是方法是有多态的，所以基类的方法会被子类的重写方法覆盖掉

![方法“值”看右边](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260801181845388.png)

p.s.这里补充说明一下，编译检查的时候是先看左边的类型，左边的类型也就是基类中没有的话再去看看基类的基类有没有

### 多态的优缺点

#### 优点

1.多态中右边的对象可以实现解耦合，便于维护扩展

```

```

2.定义方法时，使用一个基类作为参数，则这个参数可以接收这个基类的所有子类，便于拓展维护

![append方法可以传入任意对象](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260801183742454.png)

#### 缺点

向上转型的情况下，没法调用子类对象的特有方法（及方法）

[之前在讲虚方法中有提及](#向上转型没法调用子类特有的成员)

<a id="在向上转型的情况下调用子类的特有的成员"></a>

那么该怎么在向上转型的情况下，调用子类的特有的成员呢？

答：用向下转型除掉向上转型的情况

向下转型

```java
package com.itheima.polymorphismDemo.polymorphismDemo2;

class Parent {
    String name = "父类值";
}

class Child extends Parent {
    String name = "子类值"; // 隐藏了父类字段
}

public class Test {
    public static void main(String[] args) {
        // 1. 向上转型（字段隐藏发生）
        Parent p = new Child();

        // ❌ 直接拿不到子类的值
        System.out.println(p.name); // 输出：父类值

        // 2. ✅ 必须强制转型为子类引用
        Child c = (Child) p;
        System.out.println(c.name); // 输出：子类值（成功拿到！）
    }
}
```

##### 使用向下转型的注意点

要先判断被向上转型的对象实例是不是要被转型的类型

![向下转型记得类型检查](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260801224023422.png)

##### 向下转型的新特性

JDK14之后出现的，简化了向下转型中条件判断和强制转型的步骤

刚刚例子中的

```java
        if(dog instanceof Dog){
            Dog dog1 = (Dog)dog;
            System.out.println(dog1.name);
        }
```

可以被替换为

```java
		if(dog instanceof Dog d){
            System.out.println(d.name);
        }
```

------

这里来一道题目吧，来自day15作业第二题

![image-20260912171424400](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260912171424400.png)

#### 总结：向上转型和向下转型——引用数据类型的类型转换方式

向上转型时安全的，可以手动也可以自动实现

向下转型是相对危险的，只能手动实现



另外需要说明的是，类型转换并没有改变堆中对象的类型，改变的只是栈中引用“看待”这个对象的方式，改变了“可见范围”

### 多态的练习

没啥问题

## 包

理解为文件夹，用来管理不同功能的Java文件

### 包名

包的名字规则：公司域名反写+包的作用，需要全英语小写，见面知意，例如以下的多态的练习包

```java
package com.itheima.polymorphismDemo.test;
```

所以，一个类的真正名字可以理解为：包名+类名，例如下面的练习包中的狗狗类

```java
package com.itheima.polymorphismDemo.test.Dog
```

### 使用其他类的规则

> 这里是指同一个模块下其他类的使用方法

比较原始的方式就是写全名

```java
package com.itheima.packageDemo;


public class PackageDemo1 {
    public static void main(String[] args) {
        com.itheima.polymorphismDemo.test.Dog dog = 
                new com.itheima.polymorphismDemo.test.Dog();
    }
}
```

显然不方便，所以使用导包

```java
package com.itheima.packageDemo;

import com.itheima.polymorphismDemo.test.Dog;

public class PackageDemo1 {
    public static void main(String[] args) {
        Dog dog = new Dog();
    }
}
```

用`import`导包，有些类需要导包，有些则不用

- 不需要导包的类
  - 同一个包内的类
  - `java.lang`包中的类
- 需要导包的类
  - 除了以上两种情况都要导包

导包的效果实际上就是，通过`import`确定全名，在字节码文件中就会全部替换为全名

[点击回顾导包的原理](#导包的原理)

所以，如果一个模块下有两个不同包的同名类，要在别的类中同时调用这两，不能同时`import`，建议两者都使用全名

> Java没有给类起别名的功能，这是出于编译效率的考虑

### 跨模块的使用类的规则

同项目不同模块之间访问类，相当于引用外部JAR包

------

JAR（Java ARchive）是一种物理文件格式，本质上是一个基于 ZIP 压缩格式的归档文件。

- **它装了什么**：它把编译好的 `.class` 字节码文件、资源文件（如配置文件、图片）以及元数据（`META-INF` 文件夹下的 `MANIFEST.MF`）打包在一起。
- **它的特点**：
  - 它是“死的”（静态的），存放在磁盘上，是**软件分发和部署的物理单位**。
  - JVM 可以**直接加载** JAR 包里的 `.class` 文件来运行程序。
  - **特别说明（Java 9+）**：如果在 JAR 包的根目录下包含了 `module-info.class` 文件，那么它被称为 **“模块化 JAR”**；否则，它只是一个传统意义上的 **“普通 JAR”**。

------

模块的意思在中文中重载严重，要结合上下文理解

1. 官方上，模块指的是容器，必须包含一个 `module-info.java` 文件（编译后为 `module-info.class`）。
2. 更常见的意思指，在使用Maven / Gradle 构建工具（或 IDEA 项目结构）时，一个**构建单元（Build Unit）**，通常对应一个 `pom.xml`（Maven）或 `build.gradle`（Gradle）文件。
   1. 它是**源码管理（物理上存放 `.java` 文件）**和**构建产物输出（生成 JAR）**的逻辑边界。

------

导入一个外部的JAR包

现代标准做法是通过构建工具引入（Maven / Gradle）

**在 `pom.xml`（Maven）中添加依赖：**

```xml
<dependency>
    <groupId>com.google.guava</groupId>
    <artifactId>guava</artifactId>
    <version>33.2.0-jre</version>
</dependency>
```



- **工作原理**：IDE（IDEA）会自动从中央仓库（Maven Central）下载该 JAR 包到本地仓库（`~/.m2/repository`），并自动将其添加到项目的编译和运行类路径中。
- **优点**：版本管理清晰、依赖传递（自动引入该 JAR 依赖的其他 JAR）、一键刷新即可生效。



## `final`关键字

`final`表示最终的，不可变的

### `final`修饰

#### 方法：变成最终方法，不能被重写

![不能被重写](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260802155359403.png)

对于一个不想被修改的通用规则一般就这么用，比如`Object`的`getClass()`方法

![`Object`的`getClass()`方法](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260802155946666.png)

#### 类：最终类，不能被继承

![image-20260802160053877](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260802160053877.png)

例如`String`

![image-20260802160208509](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260802160208509.png)

#### 变量：常量，只能被赋值一次

![只能赋值一次](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260802160243700.png)

而且在使用前必须赋值，因为JVM不会为常量赋默认值

![使用前必须赋值](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260802160505692.png)

可以用于不可变的量，比如圆周率等

![image-20260802160747855](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260802160747855.png)

##### 常量的注意事项

一般开发中，常量通常作为配置信息，方便维护，提高可读性

常量命名规范：

- 单个单词：全部的大写

- 多个单词：全部大写，单词之间用下划线隔开

  > 所以变量不推荐使用下划线命名

注意：

- 如果修饰基本类型，则存储的数据值不能变
- 如果修饰引用类型，则存储的地址值不能变，但是对象内部是能变的

![修饰引用数据类型](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260802161655637.png)

那么问题来了，String虽然是final修饰的，那为啥String的内容也是不可变的呢？

答：其值不仅是final的还是private的

#### 小练习

用`final`修改学生管理系统，提高代码可读性

这里使用常量字符串替换了原先的值为数字的字符串，

```java
 switch (choice) {
                case ADD_Student -> addStudent(list);
                case DELETE_Student -> deleteStudent(list);
                case SET_Student -> setStudent(list);
                case GET_Student -> getStudent(list);
                case QUIT ->{
                    System.out.println("退出系统");
                    break loop;
//                    System.exit(0);//停止虚拟机
                }
                default ->System.out.println("输入有误，请重新输入");
            }
```

全部代码如下

```java
package com.itheima.finalDemo3.studentSystem;

import java.util.ArrayList;
import java.util.Scanner;

public class StudentSystem {
    private static final String ADD_Student = "1";
    private static final String DELETE_Student = "2";
    private static final String SET_Student = "3";
    private static final String GET_Student = "4";
    private static final String QUIT = "5";
    static void startStudentSystem() {
        ArrayList<Student> list = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        // 选择这里建议使用String类型接收用户输入，因为用户输入的可能是数字也可能是字母，甚至其他符号空格
        //使用int的话直接报错
        String choice = "";
        loop:
        while (!choice.equals("5")) {
            System.out.println("-------------欢迎来到黑马学生管理系统----------------");
            System.out.println("1：添加学生");
            System.out.println("2：删除学生");
            System.out.println("3：修改学生");
            System.out.println("4：查询学生");
            System.out.println("5：退出");
            System.out.println("请输入您的选择:");
            choice = sc.next();

            switch (choice) {
                case ADD_Student -> addStudent(list);
                case DELETE_Student -> deleteStudent(list);
                case SET_Student -> setStudent(list);
                case GET_Student -> getStudent(list);
                case QUIT ->{
                    System.out.println("退出系统");
                    break loop;
//                    System.exit(0);//停止虚拟机
                }
                default ->System.out.println("输入有误，请重新输入");
            }
        }
    }
    ...
```



## 访问权限修饰符

### 权限修饰符的概念

用来控制一个成员内被访问的范围

| 修饰符                        | 同类 | 同包 | 子类（不同包） | 全局（任意类） | 适用场景                                               |
| :---------------------------- | :--- | :--- | :------------- | :------------- | :----------------------------------------------------- |
| **`private`**                 | ✅    | ❌    | ❌              | ❌              | 核心内部实现细节，对外完全隐藏。                       |
| **`package-private`（不写）** | ✅    | ✅    | ❌              | ❌              | **包级协作**。仅同一个包下的类可互相调用。             |
| **`protected`**               | ✅    | ✅    | ✅              | ❌              | **继承专用**。既允许同包使用，也允许不同包的子类重写。 |
| **`public`**                  | ✅    | ✅    | ✅              | ✅              | 对外暴露的 API 接口或工具常量。                        |

![private](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260802232501861.png)

![package-private](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260802232307071.png)

![protected](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260802232020065.png)

![public](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260802232643992.png)

### 权限修饰符的应用

不过实际开发中一般只用`private`和`public`

一般来说：成员变量私有，方法公开（如果方法中有部分方法是抽取其他方法中的共性代码，则一般私有）

> 所谓共性代码理解为之前所说的规则，常用且不变

## 代码块

### 局部代码块

{}

![局部代码块](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260802233958086.png)

### 构造代码块

new!

别名为实例初始化代码块，正确的术语是*Instance Initializer*

一个类中，写在成员变量位置的代码块，执行时优于构造方法执行

因此，可以把**构造方法的共性代码抽取出来方入其中**

![构造代码块先于构造方法执行](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260802234723801.png)

不过现在也被淘汰了，灵活性很差，必定执行

欸，那如果需要以上的效果又

该怎么实现呢？

答：依旧方法抽取

1. 要么设置一个完全的新方法，两个构造方法都调用

   ```java
   public class Student1 {
       private String name;
       private int age;
   
       public void printConstructor() {
           System.out.println("Student类构造方法执行");
       }
       public Student1() {
           printConstructor();
       }
   
       public Student1(String name, int age) {
           printConstructor();
           this.name = name;
           this.age = age;
       }
       ...
   ```

   ![image-20260802235413276](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260802235413276.png)

2. 要么写在其中一个构造方法中，由另一个构造方法调用

   ```java
   public class Student2 {
       private String name;
       private int age;
   
       public Student2() {
           this(null, 0)
       }
   
       public Student2(String name, int age) {
           System.out.println("Student类有参构造方法执行");
           this.name = name;
           this.age = age;
       }
       ...
   ```

   ![image-20260802235643039](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260802235643039.png)

### 静态代码块

静态代码块是加上了`static`的构造代码块

但是它**只执行一次**，随着类的加载而执行；不像构造代码块一样，调用一次构造方法执行一次

![image-20260803000309083](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260803000309083.png)

应用于类加载时做一些数据初始化的时候使用

例如修改之前的学生guan'li

![静态代码块初始化数据](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260803001043942.png)

![数据初始化成功](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260803001348732.png)

不过卸载方法中也可以实现相同效果

但是这样在方法中可能被反复调用

# Day15-面向对象进阶（抽象类&接口&内部类）

## 抽象类

抽象类不能实例化

抽象类中不一定有抽象方法，有抽象方法一定是抽象类

抽象方法没有方法体

抽象类可以有构造方法（用来给子类创建实例对象）

抽象类的子类

- 要么重写抽象类中所有的方法
- 要么子类也是一个抽象类

### 练习

![image-20260804075515885](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260804075515885.png)

```java
package com.itheima.abstrsctDemo.abstrsctDemo1;

/**
 * 练习
 * 编写带有抽象类的标准Javabean类
 * 青蛙frog
 * 狗Dog山羊Sheep
 * 属性:名字，年龄
 * 属性:名字，年龄
 * 属性:名字，年龄
 * 行为:吃虫子，喝水
 * 行为:吃骨头，喝水
 * 行为:吃艹，喝水
 */
public abstract class Animal {
    String name;
    int age;


    public Animal() {
    }

    public Animal(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public abstract void eat();

    public void drink(){
        System.out.println("喝水");
    }

    /**
     * 获取
     * @return name
     */
    public String getName() {
        return name;
    }

    /**
     * 设置
     * @param name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * 获取
     * @return age
     */
    public int getAge() {
        return age;
    }

    /**
     * 设置
     * @param age
     */
    public void setAge(int age) {
        this.age = age;
    }

    public String toString() {
        return "Animal{name = " + name + ", age = " + age + "}";
    }
}

```

```java
package com.itheima.abstrsctDemo.abstrsctDemo1;

public class Frog extends  Animal{


    public Frog() {
        super();
    }

    public Frog(String name, int age) {
        super(name, age);
    }

    @Override
    public void eat() {
        System.out.println("吃虫子");
    }

    public String toString() {
        return "Frog{}";
    }
}

```

```java
package com.itheima.abstrsctDemo.abstrsctDemo1;

public class Dog extends  Animal{
    public Dog() {
    }

    public Dog(String name, int age) {
        super(name, age);
    }

    @Override
    public void eat() {
        System.out.println("吃骨头");
    }

    public String toString() {
        return "Dog{}";
    }
}

```

```java
package com.itheima.abstrsctDemo.abstrsctDemo1;

public class Sheep extends  Animal{
    public Sheep() {
    }

    public Sheep(String name, int age) {
        super(name, age);
    }

    @Override
    public void eat() {
        System.out.println("吃草");
    }

    public String toString() {
        return "Sheep{}";
    }
}
```

### 抽象的意义

在于统一标准，便于写统一基类的各个子类的各个程序员了解编写规则

## 接口

接口可以理解为一种更灵活的、简约的抽象类

是一组方法的集合（没有属性），也就是一种规则，正对行为的抽象

不过并不和继承或类绑定，可以**选择性使用**，而且**可以使用多个**

### 如何定义一个接口

```java
public interface 接口名{}
```

接口不能实例化

> 接口不能实例化，但是接口的实现类（也就是实现了这个接口的类），可以实例化
>
> 同时实现类的实例对象可以被接口的引用指向（向上转型）
>
> 所以接口类型也是可以作为方法的参数和返回值的，不过要知道这里并不是接口的实例对象，而是接口实现类的实例对象
>
> [接口作为方法的返回值的例子（来自匿名内部类）](#接口作为方法的返回值)

类和接口之间是实现关系

```java
public class Animal implements swim {...}
```

实现接口的类称为这个接口的**实现类**

- 要么重写接口中所有抽象方法
- 要么实现类的是一个抽象类

一个类可以实现多个接口；和继承互不影响

```java
public class Animal implements swim, jump {...}
```

idea中可以直接创建接口文件

![image-20260804082706727](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260804082706727.png)

#### 小练习

![image-20260804082552475](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260804082552475.png)

```java
package com.itheima.abstrsctDemo.abstrsctDemo2;

public interface Swim {
    public abstract void swim();
}

```

```java
package com.itheima.abstrsctDemo.abstrsctDemo2;


public class Frog extends Animal implements Swim{


    public Frog() {
        super();
    }

    public Frog(String name, int age) {
        super(name, age);
    }

    @Override
    public void eat() {
        System.out.println("吃虫子");
    }

    @Override
    public void swim() {
        System.out.println("蛙泳");
    }

    public String toString() {
        return "Frog{}";
    }
}

```

### 接口中的成员特点

**成员变量**

- 只能是常量
- 默认是：`public static final`

**构造方法**

- 没有，接口不能创建对象也不用给子类变量赋值

**成员方法**

- 只能是抽象方法
- 默认是：`public abstract`，不过最好还是写上

> 注：以上特性是JDK7-，之后再讲新特性



### 接口与类的关系

1.类与类之间能继承，不能多继承

2.类可以实现多个接口，和继承不冲突

注意，如果类实现的多个接口中有重名的抽象函数

- 重名函数签名相同且返回值相同（方法名、参数列表、返回值），则类只需要重写其中一个方法就可以，这个重写的方法会覆盖两个重名函数

  ![完全重名](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260804164820565.png)

- 如果方法名相同但是参数列表不同，则当作重载分别实现

  ```java
  interface A { void test(int x); }
  interface B { void test(String s); }
  
  class Impl implements A, B {
      @Override
      public void test(int x) { ... }   // 实现 A 的
      @Override
      public void test(String s) { ... } // 实现 B 的（方法签名不同，不算重写冲突）
  }
  ```

- 签名相同但是返回类型不同，直接报错

  > 这是JVM本身的特性，JVM是通过**方法名和参数列表**（也就是所谓的方法签名，返回值不参与区分）区分方法的，如果方法签名一样直接报错

3.接口和接口之间是继承关系，可以多继承

- 继承之后的接口中不用显式的重写出其基类接口的抽象方法

- 但是，不用重写不代表没有继承，对于实现了子类接口的实现类，必须重写这个子类接口所继承的所有抽象方法

  ```java
  public interface Inter1 {
      public abstract void method1();
  }
  public interface Inter2 {
      public abstract void method2();
  }
  public interface Inter3 extends Inter1, Inter2{
      public abstract void method3();
  }
  ```

  ```java
  public class InterImp implements Inter3{
      @Override
      public void method1() {
      }
      @Override
      public void method2() {
      }
      @Override
      public void method3() {
      }
  }
  ```

  

### 接口和类的练习

![image-20260804223854708](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260804223854708.png)

没什么问题

![答案](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260804225601030.png)

### *接口新增的方法

#### JDK7-：只能定义抽象方法

#### JDK8+

可以定义有方法体的方法，一共两种，默认方法和静态方法

##### 接口的默认方法

应用于之前**接口升级**（接口新增方法时）时其所有实现类要同步修改的问题

```java
public default 返回值 方法名(参数) { ... }
```

默认方法可以选择性重写，不一定非要重写

但是如果一个类实现的多个接口中，有重名的默认方法，那还是要强制重写

![image-20260805161134399](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260805161134399.png)

##### 静态方法

```java
public static 返回值类型 方法名(参数列表){...}
```

其中`public`可以省略，但是`static`不能省略

接口的静态方法**只能通过接口名调用**， 不能通过实现类名或者对象调用

![image-20260805162333848](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260805162333848.png)

##### 函数式接口和Lambda表达式

函数式接口指的是只有一个方法的接口

> 也就是说，这个接口就像一个函数（方法）一样

这种只有一个方法的接口Java1的时候就有，当时就常和匿名内部类结合作为参数传入某个方法

```java
new Thread(new Runnable() {
    @Override
    public void run() {
        System.out.println("线程运行");
    }
}).start();
```

> 对于偏一次性使用的方法，这样实现比较方便

不过现在Java8+和Lambda表达式结合起来，在以上场景的应用更为方便了

```java
new Thread(() -> {
    System.out.println("线程运行");
}).start();
```

目前阶段，理解Lambda表达式和匿名内部类实现机制不一样，并不只是简化了写法就可以

###### Lambda表达式（简单讲讲）

一种专门针对简化函数式接口而设置的东西

格式为：

```java
(参数列表) -> {
    方法体
}
```

比如

```java
() -> {
    System.out.println("Hello");
}
```



#### JDK9+：可以定义私有方法

目的是，对于一个接口中的默认方法，可能有重复，所以需要抽取相同代码，对于这个相同代码，我们不希望给外界知道，所以设置为私有方法

普通的私有方法通常为默认方法服务

```java
private 返回值类型 方法名(参数列表){...}
```

静态的私有方法通常为静态方法服务

```java
private static 返回值类型 方法名(参数列表){...}
```

举例：

```java
package com.itheima.interfaceDemo.interfaceDemo6;

public interface InterA {

    public default void show1(){
        System.out.println("show1");
//        System.out.println("假设这里有记录数据相关的100行代码");
        show3();
    }

    public default void show2(){
        System.out.println("show2");
//        System.out.println("假设这里有记录数据相关的100行代码");
        show3();
    }

    private void show3(){
        System.out.println("假设这里有记录数据相关的100行代码");
    }

    public static void staticShow1(){
        System.out.println("staticShow1");
//        System.out.println("假设这里有加载数据相关的200行代码");
        staticShow3();
    }

    public static void staticShow2(){
        System.out.println("staticShow2");
//        System.out.println("假设这里有加载数据相关的200行代码");
        staticShow3();
    }
    
    public static void staticShow3(){
        System.out.println("假设这里有加载数据相关的200行代码");
    }
}

```

### *接口的应用

#### 给实现类添加方法

接口实际上就是行为的抽象，是一种规则

#### 接口的多态

接口多态和类的多态类似

> 也就是说，在实现接口方面，可以简单理解为继承一样的关系
>
> 任何一个实现了某个接口的实现类，可以简单视为这个接口的“子类”
>
> 同理，可以向上转型

对于一个接口的实现类，可以使用接口本身对其进行向上转型

```java
Inter interImp1 = new InterImp1();
```

然后就可以用`interImp1`调用其重写的方法

![用接口创建其实现类的实例对象](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260806171915961.png)

或者将接口作为参数写入某个方法中

任何实现了该接口的类的实例对象都可以作为参数传入这个方法中

![接口作为方法参数接收其实现类实例对象](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260806172119929.png)

------

和类的向上转型一样，

接口也是**编译看左边，运行看右边**

### *适配器设计模式

> 这里讨论的是对于接口的适配器模式，在接口的默认方法出现后语法上可以被替换，但是在实际的生产中还是有用处的

当一个接口中的方法过多，而我们只希望使用其中一个方法该怎么办呢？

![image-20260806173733500](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260806173733500.png)

## 内部类

类中有五个成员：属性，方法（行为），构造方法，代码块，内部类

内部类就是在一个类中再定义一个类：所以可以分为内部类、外部类和外部其他类

```java
public class Outer{
	public class Inner{
	
	}
}
```



![内部类](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260806174346379.png)

内部类的访问特点：

- 内部类可以直接访问外部类对象，包括私有
- 外部类访问内部类成员需要创建对象

![image-20260806185200982](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260806185200982.png)

内部类在实际中的应用有：ArraryList的迭代器

### 成员内部类

写在成员位置的内部类

> 类中的成员指的是其方法外的位置

#### 成员内部类的代码如何书写

```java
package com.itheima.innerClassDemo.innerClassDemo1;

public class Car {
    String carName;
    private int carAge;
    String carColor;

    public void show(){
        System.out.println("车名："+carName);
//        System.out.println(engineAge);
    }

    class Engine{
        int engineAge;
        String engineColor;

        public void show(){
            //内部类可以访问外部类的成员变量，包括私有
            System.out.println("车名："+carName);
            System.out.println("车龄："+carAge);
        }
    }
}
```

成员内部类也能被访问控制权限修饰符和静态修饰符修饰，不过对于用静态修饰的成员内部类我们称为静态内部类，一般所说的成员内部类默认不是静态的

#### 如何创建成员内部类对象

先看方法二

##### 方式一：在外部类编写方法，对外提供内部类对象

> 一般就是在私有内部类的情况下使用

```java
package com.itheima.innerClassDemo.innerClassDemo2;

public class Outer {

    private class Inner{

    }

    public Inner getInstance(){
        return new Inner();

    }
}
```

```java
package com.itheima.innerClassDemo.innerClassDemo2;

public class Test {
    static void main(String[] args) {

//        Outer.Inner inner = new Outer().new Inner();
        Outer outer = new Outer();
        //方式一：使用Object接收
        Object inner = outer.getInstance();
        //方式二：不接收，直接调用
        System.out.println(outer.getInstance());
    }
}
```

补充说明：`sout`输出的内部类

```java
com.itheima.innerClassDemo.innerClassDemo2.Outer$Inner@23fc625e
```

用`$`符号隔开

------

另外，一个经典应用是`ArrayList`中的迭代器

![image-20260818073957184](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260818073957184.png)

##### 方式二：直接创建`外部类命.内部类名 对象名 = 外部类对象.内部类对象`

要针对一个特定的已经创建的外部类实例对象去创建内部类对象

不能跳过外部类实例对象，直接创建内部类对象

```java
Outer.Inner inner = new Outer().new Inner();
```

以上代码实际上是两行代码

```java
Outer.PublicInner publicInner1 = new Outer().new PublicInner();
//等价于
Outer outer1 = new Outer();
Outer.PublicInner publicInner2 = outer1.new PublicInner();
```

------

这里补充一点，在一行代码直接创建内部类对象中，由于我们隐式的跳过了对外部类对象赋值到一个具体引用上

```java
Outer.PublicInner publicInner1 = new Outer().new PublicInner();
```

其中的

```java
new Outer()
```

并没有办法通过某个具体的引用去显式的调用，它是一个“**匿名对象**”

###### 注意：内部类引用的创建

由于是在`Test`中，也就是外部类外部，所以内部类的引用需要通过外部类来调用

但是如果在内部类内部的方法中，就不需要通过外部类了

```java
Inner inner = outer.new Inner();
```

见[内部类的练习](#内部类的练习)

###### 注意：访问内部类的成员

承接上文，在使用`Object`接收内部类，也就是向上转型的情况下，要访问内部类的成员变量，需要先向下转型还原，然后再调用

其实就是和之前差不多，[点击查看在向上转型的情况下调用子类的特有的成员](#在向上转型的情况下调用子类的特有的成员)

![image-20260818165316936](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260818165316936.png)

###### 注意：私有

但是如果内部类是私有的，就不能直接在外界创建对象

![私有不能直接创建](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260815083130949.png)

这时候应该使用[第一种方法](#方式一：在外部类编写方法，对外提供内部类对象)

##### 小练习：关于内部类的`this`

<a id="内部类的练习"></a>

![image-20260818074044883](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260818074044883.png)

![image-20260818170117606](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260818170117606.png)

```java
 //另外说明，规范的做法是这样的
System.out.println(a);
System.out.println(this.a);
System.out.println(Outer.this.a);
```

我们之前学过，[this是当前对象的地址值](#`this`和`super`关键字总结)

而对于内部类对象，它有两个`this`，一个是指向自己的`this`，一个是指向其对应外部类对象的`Outer.this`

### 静态内部类

> 可以类比以往的静态特性，也就是和实例对象的解耦

静态内部类实际上就是静态的成员内部类

#### 如何创建静态内部类

由于是静态的内部类，和实例对象解耦，也就不需要外部实例对象去创建

```
Outer.Inner inner = new Outer.Inner();
```

> 和需要外部实例去创建的对比一下
>
> ```java
> Outer outer = new Outer();
> Outer.Inner Inner = outer.new Inner();
> ```
>

#### 静态内部类访问外部类的成员

静态内部类只能直接访问外部类的静态成员，

![image-20260904180548297](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260904180548297.png)

如果需要访问外部类的非静态成员则需要创建对象

![image-20260906191558690](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260906191558690.png)

#### 如何访问内部类的成员（测试类中）

对于非静态成员，通过内部类实例对象去访问

创建内部类实例对象的时候注意可以直接通过内部类类名创建，不依赖于某个外部类实例变量

对于静态成员，联系之前所学，应当直接使用类名调用

![image-20260906195456435](C:\Users\Aylier\AppData\Roaming\Typora\typora-user-images\image-20260906195456435.png)

### 局部内部类

定义在方法中的内部类，类似于方法中的**局部变量**

- 能修饰局部变量的也能修饰局部内部类，不能修饰的则同样不能

![](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260908145024939.png)

![image-20260908150505038](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260908150505038.png)

外界无法直接使用，需要在方法内部创建对象并使用

![image-20260908150717833](C:\Users\Aylier\AppData\Roaming\Typora\typora-user-images\image-20260908150717833.png)

![image-20260908154603199](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260908154603199.png)

可以直接访问外部类的成员，也可以访问方法内的局部变量

![image-20260908154720972](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260908154720972.png)

### 匿名内部类

本质上就是隐藏了名字的内部类，可以写在成员位置，也可以写在局部位置（也就是说匿名内部类不是局部内部类，两者是并列的）

> 对，在可见的代码中完全看不到名字的

```java
new 所继承的类名或所实现的接口名 () {
	重写方法
}
```

其中匿名内部类的部分其实就是`{...重写的方法...}`部分，花括号之前的部分是其所继承或实现的类或接口的名字，new关键字就是用来创建的；

#### 匿名内部类的“匿名”

不过在实际的输出的`.class`文件中，还是可见的

![image-20260908172254679](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260908172254679.png)

通过反编译可以还原回Java代码

![image-20260908173730264](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260908173730264.png)



#### 匿名内部类的创建

匿名内部类能通过继承类或者实现接口来创建

![image-20260908165512534](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260908165512534.png)

> [回顾一下接口的成员特点，理解为什么接口中的修饰符冗余了](#接口中的成员特点)

![image-20260908170423315](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260908170423315.png)

#### 匿名内部类的结构

前面在讲匿名内部类的创建时，已经讲了匿名内部类的实际结构就是一对花括号及其内部的内容

但是很难意识到的是，这个花括号所划出来的范围，等价于一个普通的类最外层花括号划出来的范围，这个地方称为`“类体”`，表示一个类用来容纳类成员的区域

![image-20261207194009218](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20261207194009218.png)

也就是说，**一个普通的类中能写的，在这个匿名内部类的花括号中也能写**

包括成员方法、成员变量、构造方法、甚至[构造代码块](#构造代码块)

比如现在，我想创建一个arrayList，同时给这个数组赋值，赋值为1到16的int，我当时找到一种方法

```java
ArrayList<Integer> correctPuzzelsLocation = new ArrayList<Integer>(){{
        add(1);add(2);add(3);add(4);
        add(5);add(6);add(7);add(8);
        add(9);add(10);add(11);add(12);
        add(13);add(14);add(15);add(16);
    }};
```

这里相当于是什么呢？

和一般的创建数组不一样。一般情况下就是调用构造方法创建个对象就行了（如下）

```java
ArrayList<Integer> puzzelsLocation = new ArrayList<>();
```

但是我们这里，[虽然理论上也调用了构造方法](#*补充说明匿名内部类的创建原理)，但是是用于创建一个继承了arrayList的*匿名内部类*的对象，在这个匿名内部类里，有如下这个[实例初始化代码块](#构造代码块)

```java
{
        add(1);add(2);add(3);add(4);
        add(5);add(6);add(7);add(8);
        add(9);add(10);add(11);add(12);
        add(13);add(14);add(15);add(16);
    }
```

而我们的实例初始化代码块（或者构造代码块），在对象创建时，自动执行（优先于构造方法），又由于`add()`这个方法是这个匿名内部类对象从其基类（arrayList）继承下来的方法，所以，在这个匿名内部类对象的实例初始化代码块中，可以调用add()方法，相当于

```
this.add(number)
```

> 至于这里匿名内部类对象的实例初始化代码块为什么能调用方法，方法一般不都是在别的方法或者main()方法中调用的吗？这又是关于[上下文](#上下文Context)的问题了

最后补充说明，这种初始化方法一般称为**双括号初始化（Double Brace Initialization）**

#### 上下文Context

> 不知道放在哪里，就顺着内容放在这里好了

上下文可以简单理解为“环境”，同一个环境下的东西相互之间可以访问，不同环境的则不能

主要需要了解的上下文有两个：

- 静态上下文
- 实例上下文

其实就是两个的环境；单向通畅

“实例方法可以直接调用静态方法，而静态方法调用实例方法时，必须通过具体的对象”

> 比如`main()`方法，理论上也是静态方法，在其中只要通过创建实例对象，就能调用实例方法

##### 实例上下文Instance Context

实例方法只能在实例上下文中**直接**调用

实例上下文包括：

- 实例初始化器（实例初始化代码块）
- 实例方法
- 构造方法

也就是所有和实例有联系的地方，也算是所有和this与super相关的地方

------

再回到之前的问题，为什么以下的代码可以正常运行？

```java
ArrayList<Integer> correctPuzzelsLocation = new ArrayList<Integer>(){{
        add(1);add(2);add(3);add(4);
        add(5);add(6);add(7);add(8);
        add(9);add(10);add(11);add(12);
        add(13);add(14);add(15);add(16);
    }};
```

因为在这个继承了arraylist的匿名内部类中，我们设置了这个实例初始化代码块

```java
{
        add(1);add(2);add(3);add(4);
        add(5);add(6);add(7);add(8);
        add(9);add(10);add(11);add(12);
        add(13);add(14);add(15);add(16);
    }
```

而实例初始化代码块是实例的上下文，可以调用实例方法

##### 静态上下文Static Context

- 静态初始化器（[静态初始化代码](#静态代码块)）
- 静态方法
- 静态字段初始化表达式（？）

##### 类体Class Body

指的是类中区域

和上下文是不同的视角

#### 匿名内部类的使用

基本上，在任何可以填入**类或者类的实例对象**的地方都可以使用

比如，之前学的关于基类引用指向子类对象，然后作为基类类型参数传入方法，也就是[向上转型](#多态举例)

当时为了执行不同动物的同一行为的不同逻辑，创建了动物子类（猫猫狗狗），在子类中对基类动物中的方法（动物吃）进行重写，实现自己的行为逻辑（吃骨头）

但是，如果我们只需要使用一次这个动物子类，那么为了它专门创建一个类文件就显得有些浪费了，对于这种“**一次性**”使用的情况，我们就可以使用匿名内部类

![匿名内部类的使用](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260909172149963.png)

除此之外，一次性的场景还有接口的一次性实现类的情况，见作业

#### *补充说明匿名内部类的创建原理

神奇的是，匿名内部类的创建是通过**无参的构造函数**来创建的

如果是通过一个类创建匿名内部类，则通过调用该类的构造方法创建

至于通过接口，则Java编译器会自动创建一个实现类，再基于此创建这个类的对象，也就是说这个实现类就是被创建的匿名内部类

![image-20261207221442074](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20261207221442074.png)

#### 匿名内部类作业

之前有说过，匿名内部类及其实例对象能在一般可以使用类及实例对象的地方使用

不过有时候可能一下子反应不过来（光看需求的话）

所以仔细复习这一部分，这里的作业对应了部分常见情况

##### 作为方法的返回值

<a id="接口作为方法的返回值"></a>

![image-20260912183427635](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260912183427635.png)

##### 作为方法的形参

![image-20260912222205635](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260912222205635.png)

##### 接口作为类的成员变量类型，于是匿名内部类作为构造方法的参数传入

![image-20260912230613458](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260912230613458.png)

# Day16-阶段项目（上）

GUI（Graphic User Interface）图形化用户界面

在Java中有两套图形化体系

- AWT包，最早出，但是有兼容性为题
- Swing包，本教程使用

## 界面的搭建

由组件构成：

- JFrame：窗体
  - 其顶层基类是``Component`，其中有长宽高等组件的共有属性

- JMenuBar：菜单栏
- JLabel：文字和图片的容器（这个类似于HTML的标签）

![image-20260913083254598](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20260913083254598.png)  

```java
package com.itheima.ui;

import javax.swing.*;

public class Test {
    static void main(String[] args) {
        //1.创建一个游戏主界面
        //属性行为
        //拼图上下左右移动
        //统计移动部署步数
        //意见通关
        //恶搞朋友
        //查看最终效果
        JFrame gameFrame = new JFrame();
        gameFrame.setSize(603, 680);
        gameFrame.setVisible(true);

        //2.创建一个登录界面
        //获取用户输入的用户名和密码
        //比较密码验证码正确性
        //生成验证码
        JFrame loginFrame = new JFrame();
        loginFrame.setSize(488, 430);
        loginFrame.setVisible(true);

        //3.创建一个注册界面
        //获取输入
        //比较两个密码是否相同
        //判断用户名是否已被使用
        JFrame registerFrame = new JFrame();
        registerFrame.setSize(488, 430);
        registerFrame.setVisible(true);
    }
}

```

效果是生成三个窗体

![image-20261017160422755](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20261017160422755.png)

但是一般情况下，`main()`方法只作为程序的入口，不会写入过多的逻辑，所以需要对以上代码进行改写

------

对于各个窗体的分别创建三个继承了`JFrame`类的类，再创建`App`类作为启动类

![image-20261017211854407](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20261017211854407.png)

## 界面设置

```java
package com.itheima.ui;

import javax.swing.*;
public class GameJFrame extends JFrame{
    public GameJFrame() {
        //设置界面的宽高
        this.setSize(603, 680);
        //设置界面的标题
        this.setTitle("拼图单机版 v1.0");
        //设置界面置顶
        this.setAlwaysOnTop(true);
        //设置页面居中
        this.setLocationRelativeTo(null);
        //设置关闭模式（否则只点击窗口的关闭叉叉无法关闭，JVM仍在运行）
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        //让界面显示出来，建议写在最后
        this.setVisible(true);


    }
}
```

### 关闭模式

```java
setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
```

这里的参数可以直接填写整数

![image-20261103225408831](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20261103225408831.png)

不过在`JFrame` 所继承的`WindowConstants`中有设置常量

![image-20261103225752835](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20261103225752835.png)

首先来讲讲JVM什么时候会关闭：

JVM可以被程序主动控制关闭，也可以自动退出

在不被程序控制关闭的情况下，JVM需要满足两个条件才能自行退出（也就是说不是`main()`方法结束就退出的）

1. 所有非守护进程结束
2. AWT等GUI框架不再有需要维持运行的活动

而页面本身是占有相关AWT资源的，所以**是否真正销毁了页面，影响虚拟机能否正常关闭**

- `DO_NOTHING_ON_CLOSE`：0，如名，关闭时什么都不做，**甚至不关闭页面**，只能在终端手动关闭虚拟机
- `HIDE_ON_CLOSE`：1，默认的，只关闭页面，隐藏页面不销毁，虚拟机，同上在终端手动关闭虚拟机
- `DISPOSE_ON_CLOSE`：2，关闭页面，并销毁页面，释放AWT资源
  - 如果所有AWT等资源都释放了，且所有非守护进程结束，则JVM自动关闭
  - 如果不满足条件，比如还有别的页面没有销毁（设置成0或1），则JVM无法自动关闭
- `EXIT_ON_CLOSE`：3，关闭页面时，关闭虚拟机（主动控制）

![JVM退出机制及页面关闭方式对其的影响.drawio](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20261204165957796.png)

所以实际应用中，也就是一个程序有多个独立窗口的情况下，一般建议：

- 主窗口：使用EXIT_ON_CLOSE，关闭页面关闭整个程序
- 子窗口：使用DISPOSE_ON_CLOSE，关闭只销毁

## 菜单制作

![构成菜单的类](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20261204171559122.png)

一个页面只能有一个菜单栏，可以有多个菜单，一个菜单里可以有多个菜单项（或称为*条目*），同时菜单内也可以嵌套菜单

菜单栏、菜单、菜单项都是类，需要先创建对象再调用

```java
JMenuBar menuBar = new JMenuBar();
JMenu functionMenu = new JMenu("功能");
JMenuItem replayItem = new JMenuItem("新游戏");
```

然后需要通过添加，建立联系

```java
functionMenu.add(replayItem);
menuBar.add(functionMenu);
```

最后再给页面设置对应菜单栏

```java
this.setJMenuBar(menuBar);
```

### 添加菜单

![image-20261204171953967](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20261204171953967.png)

```java
//初始化菜单
//创建菜单栏
JMenuBar menuBar = new JMenuBar();
//创建功能菜单
JMenu functionMenu = new JMenu("功能");
JMenu aboutMenu = new JMenu("关于我们");
//创建功能菜单项
JMenuItem replayItem = new JMenuItem("新游戏");
JMenuItem reLoginItem = new JMenuItem("重新登录");
JMenuItem closeItem = new JMenuItem("关闭游戏");

JMenuItem accountItem = new JMenuItem("公众号");

//将菜单项添加到对应菜单中
functionMenu.add(replayItem);
functionMenu.add(reLoginItem);
functionMenu.add(closeItem);

aboutMenu.add(accountItem);

//将菜单添加到菜单栏中
menuBar.add(functionMenu);
menuBar.add(aboutMenu);

//把菜单栏对象添加到当前页面中
this.setJMenuBar(menuBar);
```

### 整理成方法

ctrl+alt+m快捷键，设置选中代码为方法

![image-20261204192550312](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20261204192550312.png)

## 添加图片

图片对应的类为`ImageIcon`

```java
ImageIcon icon = new ImageIcon("文件路径");
```

不过需要把图片放到`JLabel`中，通过label来调整其位置

```java
JLabel label = new JLabel(icon);
```

再把管理容器添加把界面中

```java
this.add(label);
```

------

关于文件路径如何获取：右键复制路径

![image-20261204201546722](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20261204201546722.png)

![image-20261204201636526](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20261204201636526.png)

### 初始化图片

写出方法名，alt+回车快捷键，在当前类创建该名字的方法

![image-20261204200644557](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20261204200644557.png)

```java
private void initImage() {
    //创建一个图片对象
    ImageIcon icon = new ImageIcon("D:\\java_course\\java_se_learning\\code\\day16-code\\image\\animal\\animal3\\3.jpg");
    //创建一个标签容器对象
    JLabel label = new JLabel(icon);
    //把管理容器添加到页面中
    this.add(label);
}
```

不过图片默认放在最中央，还得设置标签容器坐标位置

### 设置图片位置

#### 布局管理器

首先先来说说**布局管理器**，布局管理器Java AWT/Swing 提供的一套用于管理组件位置和大小的机制

它主要负责管理一个页面中，除了页面标题和菜单栏的**内容面板（ContentPane）**中的组件的位置和大小

有多种布局方式：

![image-20261204212128813](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20261204212128813.png)

启用时，会根据组件数量自动调整其大小和位置进行填充，默认为边界布局（BorderLayout），所以之前“图片会默认放在最中央”

不过这里我们的拼图更适用于**绝对定位**，也就是我们手动设置每个组件的位置和大小

所以需要先取消布局管理器，再设置其坐标

```java
this.setLayout(null);
```

#### 在内容面板中添加图片

```java
private void initImage() {
    //关闭布局管理器
    this.setLayout(null);

    //创建一个图片对象
    ImageIcon icon = new ImageIcon("D:\\java_course\\java_se_learning\\code\\day16-code\\image\\animal\\animal3\\3.jpg");
    //创建一个标签容器对象
    JLabel label = new JLabel(icon);
    label.setBounds(0, 0, 105, 105);
    //把管理容器添加到页面中
    //this.add(label);
    this.getContentPane().add(label);
}
```

------

补充说明：

```java
//this.add(label);
    this.getContentPane().add(label);
```

这里的两种把含有图片的容器标签添加到内容面板（ContentPanel）的方法是一样的，此处的`this`指向当前页面，而页面对于`add()`方法会自动调用当前页面的内容面板的`add()`方法；所以和另一种先获取当前页面的内容面板，再通过面板调用其`add()`方法本质上没有区别

------

这里我通过遍历放置图片，包括随机和重置图片

> 课程写法使用的是二位数组，个人觉得太麻烦了

```java
    private void initImage() {
        //关闭布局管理器
        this.setLayout(null);

        randomizePuzzel();
    }

    //随机图片
    private void randomizePuzzel() {
        ArrayList<Integer> picList = new ArrayList<>();
        for (int i = 0; i < 16; i++) {
            picList.add(i);
        }
        shuffle(picList);

        placePuzzel(picList);
    }

    //重置图片
    private void resetPuzzel() {
        ArrayList<Integer> picList = new ArrayList<>();
        for (int i = 0; i < 16; i++) {
            picList.add(i);
        }

        placePuzzel(picList);
    }

    //放置图片，辅助随机打乱和重置图片方法
    private void placePuzzel(ArrayList<Integer> picList) {

        for (int i = 0; i < 16; i++) {
            int picNum = picList.get(i);
            JLabel label = new JLabel(new ImageIcon("D:\\java_course\\java_se_learning\\code\\day16-code\\image\\animal\\animal3\\" + (picNum + 1) + ".jpg"));
            label.setBounds(i%4*105, i/4*105, 105, 105);
            this.getContentPane().add(label);
        }
    }
```

## 事件

- 事件源：按钮、图片、窗体
- 事件：某些操作
  - 例如鼠标单机、鼠标滑动、空格之类的
- 绑定监听：当事件源上发生了某个事件，则执行某段代码

常见的监听器有：

1. KeyListener：键盘监听，例如游戏中的快捷键
2. MouseListener：鼠标监听
3. ActionListener：动作监听，是一个简单的监听器，同时监听鼠标左键和键盘空格

这里简单起见，先使用ActionListenner

### 按钮

```java
JButton button = new JButton("Click Me");
button.setBounds(200, 200, 100, 30);
button.addActionListener(new MyActionListener());
this.getContentPane().add(button);
```

先创建按钮对象，设置其大小和位置，给按钮添加事件监听器，给页面添加这个按钮

### 事件监听器

对于事件监听器的添加，我们使用的是如下这个方法

```java
public void addActionListener(ActionListener l) {
        listenerList.add(ActionListener.class, l);
}
```

需要传入一个ActionListener接口的实现类对象，那么这个实现类对象怎么获取呢？有三种方法

#### 创建实现类

通过创建一个实现类`MyActionListener`

```java
package com.itheima.actionListenerDemo;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
public class MyActionListener implements ActionListener{

    @Override
    public void actionPerformed(ActionEvent e) {
        System.out.println("the button has been clicked");
        System.out.println("创建ActionListener的实现类MyActionListener");
    }
}

```

再在所需位置创建其对象即可

```java
package com.itheima.actionListenerDemo;

import javax.swing.*;
/*
通过实现ActionListener接口，实现点击按钮，控制台输出内容
 */
public class ActionListenerDemo1 extends JFrame {
    public ActionListenerDemo1() {
        //设置界面的宽高
        this.setSize(603, 680);
        //设置界面的标题
        this.setTitle("ActionListenerDemo1");
        //设置界面置顶
        this.setAlwaysOnTop(true);
        //设置页面居中
        this.setLocationRelativeTo(null);
        //设置关闭模式（否则只点击窗口的关闭叉叉无法关闭，JVM仍在运行）
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        //设置界面可见
        this.setVisible(true);

        JButton button = new JButton("Click Me");
        button.setBounds(200, 200, 100, 30);

        button.addActionListener(new MyActionListener());
        this.getContentPane().add(button);
        
        //设置界面可见
        this.setVisible(true);
    }

    public static void main(String[] args) {
        new ActionListenerDemo1();
    }
}

```

> 这里的demo使用的是在一个页面类中，添加按钮，且在这个类中进行测试
>
> 之后的demo也类似，不再赘述

不过呢，这样创建的实现类只用一次就报废了，多少有点浪费，可以使用我们之前学的匿名内部类

[点击回顾匿名内部类](#匿名内部类)

#### 使用匿名内部类

```java
button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println("the button has been clicked");
                System.out.println("通过匿名内部类的方式实现ActionListener接口，并重写其中的方法");
            }
        });
```

##### 使用函数式接口和Lambda

[点击回顾](#函数式接口和Lambda表达式)

```java
button.addActionListener(e -> {
    System.out.println("the button has been clicked");
    System.out.println("通过匿名内部类的方式实现ActionListener接口，并重写其中的方法");
    System.out.println("通过Lambda表达式实现ActionListener接口");
});
```

这里的e就是`ActionListener`的`actionPerformed(ActionEvent e)`的参数`e`

#### 用窗口实现`ActionListener`接口

```java
package com.itheima.actionListenerDemo;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
/*

 */

public class ActionListenerDemo3 extends JFrame implements ActionListener {
    public ActionListenerDemo3() {
        //设置界面的宽高
        this.setSize(603, 680);
        //设置界面的标题
        this.setTitle("ActionListenerDemo3");
        //设置界面置顶
        this.setAlwaysOnTop(true);
        //设置页面居中
        this.setLocationRelativeTo(null);
        //设置关闭模式（否则只点击窗口的关闭叉叉无法关闭，JVM仍在运行）
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
      

        JButton button = new JButton("Click Me");
        button.setBounds(200, 200, 100, 30);

        button.addActionListener(this);
        this.add(button);
        
          //设置界面可见
        this.setVisible(true);
    }

    public static void main(String[] args) {
        new ActionListenerDemo3();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        System.out.println("the button has been clicked");
        System.out.println("直接用按钮所在类实现ActionListener接口");
    }
}

```

这里的页面类，实现了`ActionListener`接口（在该类中重写了其方法）

```java
@Override
    public void actionPerformed(ActionEvent e) {
        System.out.println("the button has been clicked");
        System.out.println("直接用按钮所在类实现ActionListener接口");
    }
```

再将自身作为参数传入

```java
button.addActionListener(this);
```

------

这种方法比较适用于按钮较少、需要实现的不同效果少的情况，如果需要实现多个按钮多个效果的效果，则需要在重写的方法中写一个if判断，通过事件源来区分需要实现的效果

```java
package com.itheima.actionListenerDemo;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
/*
在该情况下，如果需要实现多个按钮多个效果的效果，怎么处理
 */

public class ActionListenerDemo3_1 extends JFrame implements ActionListener {

    JButton button1 = new JButton("Click Me1");
    JButton button2 = new JButton("Click Me2");

    public ActionListenerDemo3_1() {
        //设置界面的宽高
        this.setSize(603, 680);
        //设置界面的标题
        this.setTitle("ActionListenerDemo3");
        //设置界面置顶
        this.setAlwaysOnTop(true);
        //设置页面居中
        this.setLocationRelativeTo(null);
        //设置关闭模式（否则只点击窗口的关闭叉叉无法关闭，JVM仍在运行）
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        this.setLayout(null);

        button1.setBounds(200, 200, 100, 30);
        button1.addActionListener(this);
        this.add(button1);

        button2.setBounds(300, 200, 100, 30);
        button2.addActionListener(this);
        this.add(button2);

        //设置界面可见
        this.setVisible(true);
    }

    public static void main(String[] args) {
        new ActionListenerDemo3_1();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == button1) {
            System.out.println("button1 has been clicked");
        }
        else if(e.getSource() == button2) {
            System.out.println("button2 has been clicked");
        }
    }
}

```

使用`getSource()`方法获取事件源

```java
@Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == button1) {
            System.out.println("button1 has been clicked");
        }
        else if(e.getSource() == button2) {
            System.out.println("button2 has been clicked");
        }
    }
```

注意1：

由于需要在方法中使用到`button1`和`button2`，所以需要在构造方法外声明两个按钮（否则无法在条件判断中使用，范围不够）

![image-20261206164241820](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20261206164241820.png)

注意2：

由于页面默认是[边界布局](#布局管理器)，在两个按钮的情况下，第二个按钮会覆盖前一个按钮

所以要先设置

```java
this.setLayout(null);
```



##### 补充：关于空格在两个按钮下怎么判断

我们已知`ActionListener`只能检测鼠标左键点击和键盘空格

只有一个按钮的情况下，鼠标左键和空格都能实现按钮点击之后的响应

那么两个按钮下，该怎么判断空格按下时对应的是哪一个按钮呢？

答：**焦点（Focus）**机制，类似于一个选中框。之后再说

### 事件监听器中的`MouseListener`

这个监听器把鼠标行为拆分成四种，对应五种方法

1. 移入
2. 移出
3. 按下
4. 释放
5. 点击：按下和释放

#### *关于释放和点击什么时候被触发

这里本人出于好奇，做了个实验

| 按下位置 | 释放位置 | `mouseReleased()` 是否触发 | `mouseClicked()` 是否触发 |
| -------- | -------- | -------------------------- | ------------------------- |
| 按钮内   | 按钮内   | 是                         | 是                        |
| 按钮内   | 按钮外   | 是                         | 否                        |
| 按钮外   | 按钮内   | 否                         | 否                        |
| 按钮外   | 按钮外   | 否                         | 否                        |

结论是，

- `鼠标点击`必须是在同一个按钮按下释放（中间可以移出再移入）才可以触发
  - 例如任何窗口如果错点了关闭，不松开再移出鼠标就不会关闭页面
- `鼠标释放`必须保证再按钮内按下，之后无论再哪里释放都可以触发
  - 这是因为机制上，有一个东西会记录是否在按钮内按下，这决定了后续其内否收到释放的信号，也就决定了能否出发鼠标释放的事件

### 事件监听器中的`KeyListener`

用来监听键盘的监听器，有三种事件可以监听

1. `keyPressed(KeyEvent e)`按键按下：任意按键按下都触发
2. `keyReleased(KeyEvent e)`按键松开：任意按键松开都触发
3. `keyTyped(KeyEvent e)`按键输入：输入一个可输入字符时触发

注意，**KeyListener 只会监听当前拥有键盘焦点的组件所接收到的键盘事件。**

也就是说必须先拥有焦点才能触发

> 例子中不写组件只有窗口，所以一般不会有焦点问题

#### 关于`keyTyped()`

首先，先来看看什么是可输入字符

| 类别                     | 示例           | 是否通常触发 `keyTyped()` |
| ------------------------ | -------------- | ------------------------- |
| 英文字母                 | A～Z、a～z     | 是                        |
| 数字                     | 0～9           | 是                        |
| 标点符号                 | , . ; ' [ ] 等 | 是                        |
| 特殊字符                 | ! @ # $ % & 等 | 是                        |
| 空格                     | Space          | 是                        |
| 回车                     | Enter          | 通常是 `\n`               |
| 方向键                   | ↑ ↓ ← →        | 否                        |
| 功能键                   | F1～F12        | 否                        |
| Shift、Ctrl、Alt         | 修饰键         | 否                        |
| Delete、方向键等编辑按键 | Delete、←、→   | 否                        |

也就是说，只有可输入字符按下时才能触发keyType

#### 关于`KeyEvent e`

keyevent就是按键事件，它包含了许多方法，在我们的监听器方法中可以按需调用

以本次练习我们需要使用的方法为例（两个getter）

> 这里的getter其实就说明了，我们获取的实际上就是keyEvent的两个成员变量，另外也是构造方法的参数

```java
@Override
public void keyTyped(KeyEvent e) {
    System.out.println("Key typed: " + e.getKeyChar());
}

@Override
public void keyPressed(KeyEvent e) {
    System.out.println("Key pressed: " + e.getKeyCode());
}
```

##### getKeyChar()

`getKeyChar()`获取的实际输入字符，只有可输入字符能被正确获取，别的按键比如shift等只能被记为`CHAR_UNDEFINED`，这是该类中的一个常量；具体表现和系统有关



![image-20261206213027499](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20261206213027499.png)

##### getKeyCode()

`getKeyCode()`获取按下按键对应的编码号，键盘上所有键都有编码，各自对应一个`keyEvent`常量

![image-20261206213335754](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20261206213335754.png)

由于是对应具体键盘，所以没有所谓的区分大小写这种说法

值得一提的是，A按键对应65，不过这个和ASCII码没有太大的关系

##### *Java如何获取输入的char和code

简单来说，就是系统（Win）检测，然后AWT接收消息，并把消息转化成对应的code和char，再根据这些构造KeyEvent

![keyEvent的构造方法](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20261206214303887.png)

![image-20261206214529739](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20261206214529739.png)

> 第一次自己查源码捏~(￣▽￣)~*，还挺有意思的

# Day17-阶段项目（下）

![image-20261206215001520](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20261206215001520.png)

## 美化界面

### 设置背景

先设置背景，注意对于窗口添加图片时，先添加的图片会覆盖后添加的图片

![image-20261210125322228](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20261210125322228.png)

```java
    private void initImage() {
        //关闭布局管理器
        this.setLayout(null);

        //随机图片
        randomizePuzzel();

        //添加背景图片
        //注意，图片加载的时候，先加载的图片在前，后添加的图片会被前加载的图片覆盖
        JLabel backgroundLabel = new JLabel(new ImageIcon("D:\\java_course\\java_se_learning\\code\\day16-code\\image\\background.png"));
        backgroundLabel.setBounds(40, 40, 508, 560);
        this.getContentPane().add(backgroundLabel);
    }
```

### 设置图片边框

使用`setBorder(Border border)`，为图片设置边框，需要传入一个`Border`类型的对象，这个对象的创建有两种方法

- 直接`new`对象创建
- 通过`BorderFactory`创建：
  - 也就是所谓的工厂模式，简单来说就是先去缓存里找找有没有可以重复利用的，不一开始就创建对象
  - 它通过调用其创建方法创建边框并返回给setBorder()
    - ![image-20261207102051140](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20261207102051140.png)

教程中演示的是直接`new`创建，使用的是老式的一种边框BevelBorder，见下方小结

#### BevelBorder

老款，通过明暗两种颜色制造立体感的边框，常见于早期 Windows 风格的界面。

主要有两种效果，在类中有设置常量

![image-20261207101241075](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20261207101241075.png)

不过更现代一点的创建方法是

![image-20261207102432858](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20261207102432858.png)

#### 现代边框

| 方法                   | 效果                       |
| ---------------------- | -------------------------- |
| `createLineBorder()`   | 实线边框                   |
| `createEtchedBorder()` | 凹凸边框                   |
| `createTitledBorder()` | 带标题的边框               |
| `createEmptyBorder()`  | 空白边框（用于留出内边距） |

这里暂不详细展开

#### 相对路径（简化路径）

在实际开发中一般写相对路径，基于以下两个原因：

1. 绝对路径太长
2. 绝对路径会因设备的变化而变化，不利软件的迁移

相对路径是以**工作目录**为起点的，也就是“**工作目录+相对路径=绝对路径**”

可以通过以下方式确定工作目录的位置

```java
System.out.println(System.getProperty("user.dir"));
```

![相对路径的书写格式](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20261207123551846.png)

这里的相对路径就是myproject所在的目录

------

而我们这里，工作目录位置是D:\Java_course\Java_se_learning\code

所以相对路径写为"day16-code\\image\\background.png"时

实际上查找的就是D:\Java_course\Java_se_learning\code\day16-code\\image\\background.png

## 上下左右移动

在`keyRelease()`中写，如果在按下的方法中写，则如果按下不松就会已知调用

出于各种原因，设置了以下三个全局变量

```java
    //记录打乱后的拼图的位置
    ArrayList<Integer> puzzelsLocation = new ArrayList<>();
    //记录空格的位置
    int blankLocation = 0;
    //记录空格的编号
    final int BLANK_NUM = 16;
```

补充了索引和图片编码之间的双向查找的方法

```java
	//用图片编号寻找拼图位置
    private int findPicLocation(int picNum) {
        return puzzelsLocation.indexOf(picNum);
    }
    //用位置寻找图片编号
    private int findPicNum(int picLocation) {
        return puzzelsLocation.get(picLocation);
    }
```

------

然后在`keyRelease()`中书写代码

> 课程使用的是二维数组，且没有给各个if分支抽象出一个方法

```java
@Override
    public void keyReleased(KeyEvent e) {
        //左37 上38 右39 下40
        int moveCode = e.getKeyCode();

        if(moveCode == 37){//左方向键
            //判断空格是否在最右边，在最右边则不动
            if((blankLocation+1) % 4 == 0) {
                System.out.println("空格在最右边，不动");
                return;
            }

            movePic(1);


        } else if (moveCode == 38){//上方向键
            //判断空格是否在最下边，在最下边则不动
            if(blankLocation >= 12) {
                System.out.println("空格在最下边，不动");
                return;
            }
            movePic(4);

        } else if (moveCode == 39){//右方向键
            //判断空格是否在最左边，在最左边则不动
            if(blankLocation % 4 == 0) {
                System.out.println("空格在最左边，不动");
                return;
            }
            movePic(-1);

        } else if (moveCode == 40){//下方向键
            //判断空格是否在最上边，在最上边则不动
            if(blankLocation <= 3) {
                System.out.println("空格在最上边，不动");
                return;
            }
            movePic(-4);

        }
        //重新放置图片
        placePuzzel();
    }

    public void movePic(int targetLocation) {
        //通过方法找到被移动的拼图的编号
        int movePicNum = findPicNum(blankLocation + targetLocation) ;
        //交换空格和对应拼图位置
        puzzelsLocation.set(blankLocation, movePicNum);
        puzzelsLocation.set(blankLocation + targetLocation, BLANK_NUM);
        //更新空格位置！！！！
        blankLocation = blankLocation + targetLocation;


    }
```

我把查找和移动的部分抽取出来做成一个`movePic()`的方法，至于移动多少看具体是什么方向。至于边界判断，这实在是没法抽了

注意点

1. 对于全局变量，要记得更新，以及有些能用全局变量替代的变量就不用再创建一次了

2. 移动相当于重新加载了窗口所以需要对放置拼图的方法`placePuzzel()`做些修改，包括移出原先的组件、重新加载背景图和刷新界面

   ![image-20261207150445651](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20261207150445651.png)

## 查看完整图片的功能

要求按住A不松时，显示完整图片

由于是按住不送，所以在`keyPressed(KeyEvent e)`中添加判断逻辑，别忘了加载背景

```java
@Override
public void keyPressed(KeyEvent e) {
    //按A键不松，显示完整图片
    if(e.getKeyCode() == 65){
        this.getContentPane().removeAll();


        JLabel label = new JLabel(new ImageIcon(path + "\\all.jpg"));
        label.setBounds(83, 134, 420, 420);
        this.getContentPane().add(label);

        JLabel backgroundLabel = new JLabel(new ImageIcon("day16-code\\image\\background.png"));
        backgroundLabel.setBounds(40, 40, 508, 560);
        this.getContentPane().add(backgroundLabel);

        this.getContentPane().repaint();
    }
}
```

另外显示完全的图片之后，还需要还原原来的游戏进度，所以需要在松开时重新按原进度摆放图片

![image-20261207160525563](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20261207160525563.png)

## 作弊方法

按下w之后直接完成拼图，在keyRelease()中写

![image-20261207160632020](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20261207160632020.png)

## 判断胜利

简单来说，就是判断图片位置数组中存储的数字顺序是否正确，然后显示一个胜利图标，最后结束游戏就可以

### 数组添加数字及初始化的时候赋值

首先我们来创建一个正确顺序的数组作为比较，这里就涉及了一个arraylist的初始化赋值

```java
ArrayList<Integer> correctPuzzelsLocation = new ArrayList<Integer>(){{
        add(1);add(2);add(3);add(4);
        add(5);add(6);add(7);add(8);
        add(9);add(10);add(11);add(12);
        add(13);add(14);add(15);add(16);
    }};
```

可以这样相当于

```java
ArrayList<Integer> correctPuzzelsLocation =
        new ArrayList<>(List.of(1, 2, 3, 4, 5, 6, 7, 8,
                                9, 10, 11, 12, 13, 14, 15, 16));
```

因为`ArrayList`存在一个有参构造，可以通过传入集合对象创建其实例对象

![image-20261209164810272](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20261209164810272.png)

### 冗余问题

对图片初始化方法`initImage()`的理解有偏差，图片初始化并不是页面初始化时只使用一次就结束，而是每次需要重新加载图片的时候，就应该使用。

不过这里不做修改了

### 游戏结束设置

```java
//判断是否胜利
public boolean isWin() {
    return puzzelsLocation.equals(correctPuzzelsLocation);
}
```

多设置一个全局常量数组，比较当前位置和正确位置是否相符，

![image-20261209182828738](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20261209182828738.png)

在放置图片的方法中增加判断是否成功的情况，然后添加胜利图片并把拼图再次展示出来

同时注意，在胜利时，要停止游戏，不太能再移动，所以在键盘监听器中增加游戏结束停止的逻辑

![image-20261209183325224](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20261209183325224.png)

所以，之后的按键反应都会被判断胜利的if条件分支return出去

## 记录步数

设置一个部署计数全局变量

这里和教程不太一样，由于我的移动图片这一步额外整合成了一个方法，所以在这个方法了设置步数自增就行

## 重新开始、关闭游戏、关于我们

使用ActionListener监听，用其对应的`actionPerformed()`方法，在其中设置if判断分别实现以上三种功能

在这里要注意使用if条件，其条件中检测的是发出事件的事件源，

所以，要把各个事件源设置成全局变量

也就是把各个菜单项移动到全局变量的位置

![image-20261210104416028](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20261210104416028.png)

![image-20261210104242259](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20261210104242259.png)

### 重新开始功能

注意步数清零

### 重新登录功能

这里做初步的编写

先关闭当前游戏界面

再创建登录界面

```java
 else if (source == reLoginItem) {
            System.out.println("重新登录");
            //关闭当前游戏界面
            this.setVisible(false);
            new LoginJFrame();
 }
```



### 关于我们功能

显示一个弹窗，在弹窗中显示对应的公众号图片，

在未关闭公众号窗口的情况下，无法进行别的操作

```java
else if (source == aboutItem) {
            System.out.println("公众号");

            //创建弹窗对象
            JDialog jDialog = new JDialog();
            //创建关于图片标签
            JLabel aboutLabel = new JLabel(new ImageIcon("day16-code\\image\\about.png"));
            aboutLabel.setBounds(0, 0, 258, 258);
            //将关于图片标签添加到弹窗中
            jDialog.getContentPane().add(aboutLabel);
            //设置弹窗的大小
            jDialog.setSize(344, 344);
            jDialog.setAlwaysOnTop(true);
            jDialog.setLocationRelativeTo(null);
            //弹窗不关闭，无法操作其他界面
            jDialog.setModal(true);
            jDialog.setVisible(true);
        }
```

`JDialog`是一个对话框窗口类，一般用来创建提示框、设置框、关于我们等弹窗

可以理解为一个小型的窗口，和`JFrame`类似，它也有自己的内容面板部分

所以这里相当于创建了图片标签，把图片标签添加到`jDialog`中，设置其的大小

#### `setLocationRelativeTo()`

![image-20261210110417907](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20261210110417907.png)

#### `setModal(true)`

这个设置上，如果不关闭这个弹窗则无法操作

## 作业

### 关于菜单的嵌套

对于菜单而言

一个页面一个菜单栏

一个菜单栏可以多个菜单

一个菜单中还可以多个菜单或者菜单项

菜单项是最底层的

![image-20261212091857514](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20261212091857514.png)

![image-20261212092346781](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20261212092346781.png)

### 关于整型随机数的生成

之前学习的一般是创建random实例对象

```java
Random r = new Random();
int num = r.nextInt(100);
```

左开右闭，默认从0开始

对于`[min, max]`，通用公式为：

```java
int num = r.nextInt(max - min + 1) + min;
```

------

现在来讲讲不用创建对象的方式，适用于偶尔需要一个随机数的情况

```java
double num = Math.random();
```

返回一个`double`类型的数，取值范围为`[0.0, 1.0)`

对此进行一些修改，就能获取所需范围的整数

```java
int num = (int)(Math.random() * 100);
```

这样就是`0~99`

#### 随机种子Random Seed

大部分的计算机语言都很难产生真正的随机数，一般都是使用**伪随机数生成算法**（Pseudo-Random Number Generator，PRNG）的机制

简单来说就是套计算方案，一套函数，传入一个数，生成一个数，再根据新生成的数产生下一个数，由此生成一系列看起来随机的数字

这时，如果传入的数和使用的算法一样，则产生的随机数列也是一样的

我们称这个传入的数为**随机种子**

![](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20261212100747635.png)

------

很多游戏，尤其是沙盒、生存、Roguelike 游戏，都有随机生成世界的机制。

![image-20261212100926326](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20261212100926326.png)

所以对于玩家而言，可以通过分享种子分享世界配置

那么，在玩家不自行传入种子的时候，游戏按照什么种子初始化世界呢？

进一步，回到我们的`random()`，在我们没有手动传入种子的时候，Java该怎么选择种子呢？通过随机种子初始化机制

#### 随机种子初始化机制

对于Java而言，`random`的无参构造会调用随机种子初始化机制，这涉及两个因素

![image-20261212102143708](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20261212102143708.png)

- 时间信息：例如系统当前时间
- 内部种子生成器

时间信息获取的是当前时间距离1970/1/1的毫秒数

不过如果只用这个时间信息，如果有两个对象恰好在同一时间创建，那就会获得相同的种子

所以这里Java还会使用一个静态的种子生成器，负责分配种子

#### *真正的随机数该怎么产生呢？

> 主要是来源随机

例如：

- 电子元件的热噪声。
- 某些物理过程中的量子随机性。
- 操作系统收集的各种环境事件。

这类随机性可以作为真正随机数的来源。

在计算机领域，通常将它们称为**真随机数生成器（TRNG）**，而不是普通的伪随机数生成器。

#### 密码学安全伪随机数生成器（CSPRNG）

> 不过呢，按照工科的尿性：够用就好

虽然这仍然是伪随机的，但是经过专门设计，能够抵抗预测和推断，适合密码、密钥、令牌等安全场景。

例如：

Java 中可以使用：

```java
SecureRandom random = new SecureRandom();
int num = random.nextInt(100);
```

![image-20261212155057556](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20261212155057556.png)

### `JTextField`输入框讲解

```java
setText();  // 设置内容
getText();  // 获取内容
setEditable(); // 设置是否允许编辑

setBounds();
```

#### `setText()`

设置默认文本，不过呢这个在文本光标点击输入的时候不会直接消失，需要手动删除

至于那种高级玩意儿呢？叫**占位文本（Placeholder / Hint Text）**，HTML中的

不过`JTextFeild`没有提供类似的属性，不过可以通过事件监听器实现

> 太麻烦了而且又有缺陷

#### `getText()`

就是获取调用时文本框中的内容

```java
    public boolean checkCode() {
        System.out.println("验证码");
        String codeText = code.getText();
        if(!codeText.equals(codeStr)) {
            System.out.println("验证码错误");
            return false;
        }
        return true;
    }
```

#### `setEditable()`

设置其能否编辑

### 验证码生成

可以复习一下之前的作业，[生成验证码](#生成验证码)

### 按钮背景颜色改变方法

![按钮按下效果图](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20261212172850045.png)

#### `setIcon()`

是`JButton`这个类的一个方法，用来设置其图标

> 这里补充一下按钮类的使用，简单看一下即可

```java
	    JButton login = new JButton();
	    login.addMouseListener(this);
        login.setBounds(123, 310, 128, 47);
        login.setIcon(new ImageIcon("image\\login\\登录按钮.png"));
        //去除按钮的默认边框
        login.setBorderPainted(false);
        //去除按钮的默认背景
        login.setContentAreaFilled(false);
        this.getContentPane().add(login);
```

#### 按钮点击动画专用方法

不过呢，对于按钮有专用方法，可以这样设置，就不需要我们手动添加监听器了

```java
login.setIcon(new ImageIcon("day16-code\\image\\login\\登录按钮.png"));
login.setPressedIcon(new ImageIcon("day16-code\\image\\login\\登录按下.png"));
```

### 密码校验有效，正则表达式

这里我们就用最常见的密码规则

- 长度：8～16 位
- 至少一个大写字母
- 至少一个小写字母
- 至少一个数字
- 至少一个特殊字符
- 不允许空格

如果不用正则表达式呢？就是一堆if条件分支

```java
public boolean checkPassword(String password) {
    // 检查长度
    if (password.length() < 8 || password.length() > 16) {
        return false;
    }

    // 定义四个标记，记录是否出现过对应字符
    boolean hasUpper = false;
    boolean hasLower = false;
    boolean hasDigit = false;
    boolean hasSpecial = false;

    // 遍历密码中的每一个字符
    for (int i = 0; i < password.length(); i++) {
        char ch = password.charAt(i);

        if (ch >= 'A' && ch <= 'Z') {
            hasUpper = true;
        } else if (ch >= 'a' && ch <= 'z') {
            hasLower = true;
        } else if (ch >= '0' && ch <= '9') {
            hasDigit = true;
        } else if (ch == ' ') {
            return false;
        } else {
            hasSpecial = true;
        }
    }

    // 检查四种字符是否都出现过
    return hasUpper && hasLower && hasDigit && hasSpecial;
}
```

#### 正则表达式详解

如果使用正则表达式，就简单多了

```java
    public boolean verifyPassword() {
        String passwordText = password.getText();
        String regex = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[^a-zA-Z\\d\\s])\\S{8,16}$";
        return passwordText.matches(regex);

    }
```

这次我们以例中的式子为例，详细讲讲正则表达式

[正则表达式](./regex.md)

### 保留原来的游戏窗口

原来的游戏窗口作为登录界面的全局变量

![原来的游戏窗口作为登录界面的全局变量](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20261215103459024.png)

在构造登录窗口的时候传入

![image-20261215103727909](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20261215103727909.png)

在登录中判断，是否有原先的游戏界面，有则调出，无则创建

```java
    public void login() {
        if(checkUser() && checkCode()) {
            System.out.println("登录成功");
            this.dispose();

            if(gameJFrame == null)
                new GameJFrame();
            else
                gameJFrame.setVisible(true);

            return;
        }
        showJDialog("登录失败");
    }
```

注意，这里的`this.dispose();`窗口只销毁了底层的窗口资源，而非整个登录界面窗口

所以在该销毁代码后还能调用该对象的全局变量也就是用于存储原先游戏页面的全局变量

### 密码输入框改进

```java
JPasswordField
```

### 渲染

更新验证码实时刷新但是图片需要再次渲染

其实没有差别，都是先改变标签所包含的内容，再显示标签

以及拼图渲染的改进：可以保留原来的JLabel，只修改其图片

```java
label.setIcon(new ImageIcon(path + newPicNum + ".jpg"));
```

## 游戏打包成.eve

### 打包前的考虑因素

1. 要包含图形化界面
2. 要包含代码
3. 要包含游戏使用到的图片
4. JDK也要打包

### 打包核心步骤

1. 把所有的代码打包成压缩包，称为.jar
2. 把jar包转为exe安装包
3. 把第二步的exe安装包、图片和JDK整合在一起再次打包

![打包游戏](https://cdn.jsdelivr.net/gh/aylierliu-hash/drawio_diagrams_hosting/diagrams/Java文件打包流程.png)

### 补充1：关于`jar`包

JAR是Java Archive的缩写，**JAR 就是一个专门用于存放 Java 程序及相关文件的压缩归档包。**

一个压缩文件，里面可以放：

- Java 编译后生成的 `.class` 文件。

- 图片、配置文件等资源。

- 程序运行所需的其他文件。

- 描述程序信息的清单文件 `MANIFEST.MF`。

  > 这个文件描述该jar包的信息
  >
  > 例如该jar包的用于启动的main()方法（如果有）在哪里
  >
  > 以及清单文件的格式版本

![image-20261216094507651](C:\Users\Aylier\AppData\Roaming\Typora\typora-user-images\image-20261216094507651.png)

实际上，JAR 是 ZIP 格式的归档文件，因此可以使用 WinRAR、7-Zip 等软件打开查看。

![java文件到jar包](https://cdn.jsdelivr.net/gh/aylierliu-hash/drawio_diagrams_hosting/diagrams/java2jar.png)

### 补充2：在类中调用别的类或方法

[java_import.md](./java_import.md)

暂时搁置，偏离主线太久了

https://chatgpt.com/g/g-p-6b21e85ee2a48191a996d33920613950-javaji-chu-xue-xi/c/6b22340e-e49c-83ec-8d4d-80596019b45b



关于`相对路径`的`问题`，以及工作目录的修改

# Day18-常用API

![image-20261210210640593](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20261210210640593.png)

## Math

使用了`final`，是一个最终类不可继承

私有化构造方法，静态方法

###  Math类的常用方法

| 方法名                                         | 说明                                      |
| ---------------------------------------------- | ----------------------------------------- |
| `public static int abs(整型/浮点数 a)`         | 获取参数绝对值                            |
| `public static double ceil(double a)`          | 向上取整                                  |
| `public static double floor(double a)`         | 向下取整                                  |
| `public static int round(float a)`             | 四舍五入                                  |
| `public static int max(int a, int b)`          | 获取两个 int 值中的较大值                 |
| `public static double pow(double a, double b)` | 返回 a 的 b 次幂的值                      |
| `public static double random()`                | 返回值为 double 的随机值，范围 [0.0, 1.0) |

#### `abs(int a)`

取绝对值，不过有范围，以`int`为例

- 比如int的范围是-2147483648 ~ 2147483647，超过这个范围就报错

  > 至于这里为什么超过`int`范围不会被方法重载识别为`long`呢？因为书写格式
  >
  > ![image-20261217144339239](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20261217144339239.png)

- 除了范围报错之外，如果一个负数没有对应的正数，则返回值不会取绝对值
  - 一般情况下就是负数边界值会没有对应的正数，对int而言就是-2147483648
  - ![image-20261217144606095](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20261217144606095.png)
  - 那该怎么办？使用更准确的方法

使用`absExact()`

该方法会检查类型范围有没有超出范围，超了就抛异常

![image-20261217144838535](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20261217144838535.png)

> 感觉有点怪？

#### `ceil()`

ceiling天花板，向上取整，向数轴正方向移动

```java
        System.out.println(Math.ceil(10.1));//11.0
        System.out.println(Math.ceil(10.9));//11.0
        System.out.println(Math.ceil(-10.1));//-10.0
        System.out.println(Math.ceil(-10.9));//-10.0
```



#### `floor()`

floor地板，向下取整，向数轴负方向移动

```java
	    System.out.println(Math.floor(10.1));//10.0
        System.out.println(Math.floor(10.9));//10.0
        System.out.println(Math.floor(-10.1));//-11.0
        System.out.println(Math.floor(-10.9));//-11.0
```

#### `round()`

```
        System.out.println(Math.round(10.6));//11
        System.out.println(Math.round(10.5));//10
        System.out.println(Math.round(10.4));//10
        System.out.println(Math.round(-10.6));//-11
        System.out.println(Math.round(-10.5));//-10
        System.out.println(Math.round(-10.4));//-10
```

#### `max()`和`min()`

```java
        System.out.println("-----求最大值-----");
        System.out.println(Math.max(10, 20));//20
        System.out.println(Math.max(10.5, 20.5));//20.5
        System.out.println(Math.max(10, 20.5));//20.5

        System.out.println("-----求最小值-----");
        System.out.println(Math.min(10, 20));//10
        System.out.println(Math.min(10.5, 20.5));//10.5
        System.out.println(Math.min(10, 20.5));//10
```

方法中两个参数是同类型的，包括整型和浮点型

如果传入的两个参数不是同类型的，则会进行数据转换

#### `pow()`

```java
        System.out.println("-----求幂-----");
        System.out.println(Math.pow(2, 3)); // 8.0
        System.out.println(Math.pow(16, 0.5)); // 4.0
        System.out.println(Math.pow(2, -1)); // 0.5
        System.out.println(Math.pow(2, -2)); // 0.25
```

 不过开根号和开立方有别的方法

```java
        System.out.println("-----求平方根-----");
        System.out.println(Math.sqrt(16));//4.0
        System.out.println("-----求立方根-----");
        System.out.println(Math.cbrt(64)); // 4.0
```



#### `random()`

这点在[随机种子](####随机种子Random Seed)中已经有提及了，此处不再赘述

```java
        System.out.println("-----求随机数-----");
        for (int i = 0; i < 10; i++) {
            System.out.println(Math.random());
        }
```

#### 练习

##### 质数

原先判断循环次数多，效率较低

![image-20261217152201144](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20261217152201144.png)

一个整数数字，要被整除，就有除数和商，这两者我们都称为因子，然后我们可以得出一个规律：**一个数的任意一对因子必定在平方根左右**

![image-20261217152626441](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20261217152626441.png)

```java
package com.itheima.MathDemo;


public class MathDemo2 {
    public static void main(String[] args) {
        System.out.println("------17-------");
        System.out.println(isPrimeImproved(17));
        System.out.println(isPrime(17));

        System.out.println("------171-------");
        System.out.println(isPrimeImproved(171));
        System.out.println(isPrime(171));

        System.out.println("------1711-------");
        System.out.println(isPrimeImproved(1711));
        System.out.println(isPrime(1711));

        System.out.println("------17117-------");
        System.out.println(isPrimeImproved(17117));
        System.out.println(isPrime(17117));


    }
    public static boolean isPrimeImproved(int num) {
        int count = 0;
        int sqrt = (int) Math.sqrt(num);
        for (int i = 2; i <= sqrt; i++) {
            count++;
            if (num % i == 0) {
                System.out.println("count = " + count);
                return false;
            }
        }
        System.out.println("count = " + count);
        return true;
    }
    public static boolean isPrime(int num) {
        int count = 0;
        for (int i = 2; i < num; i++) {
            count++;
            if (num % i == 0) {
                System.out.println("count = " + count);
                return false;
            }
        }
        System.out.println("count = " + count);
        return true;
    }
}

```

```java
D:\Java\jdk-25.0.1\bin\java.exe "-javaagent:D:\idea\IntelliJ IDEA 2026.2.1\lib\idea_rt.jar=52521" -Dfile.encoding=UTF-8 -Dsun.stdout.encoding=UTF-8 -Dsun.stderr.encoding=UTF-8 -classpath D:\java_course\java_se_learning\code\out\production\day18-code com.itheima.MathDemo.MathDemo2
------17-------
count = 3
true
count = 15
true
------171-------
count = 2
false
count = 2
false
------1711-------
count = 28
false
count = 28
false
------17117-------
count = 129
true
count = 17115
true

进程已结束，退出代码为 0

```

##### 自幂数

![image-20261217155618471](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20261217155618471.png)

> p.s.二位数没有符合的，所以没有

###### 要求一：统计水仙花数

```java
package com.itheima.MathDemo;


import java.util.ArrayList;

public class MathDemo3 {
    public static void main(String[] args) {
        System.out.println("------Narcissistic numbers-------");
        ArrayList<Integer> list = new ArrayList<>();
        for (int i = 100; i < 1000; i++) {
            list.add(i);
        }
        countNarcissisticNumber(list);
    }
    
    // 统计水仙花数的数量并输出水仙花数列表
    public static void countNarcissisticNumber(ArrayList<Integer> list) {
        int count = 0;
        ArrayList <Integer> narcissisticNumbers = new ArrayList<>();
        for(Integer num : list){
            if(isNarcissisticNumber(num)){
                count++;
                narcissisticNumbers.add(num);
            }
        }
        System.out.println(" Narcissistic numbers: " + narcissisticNumbers);
        System.out.println(" Count: " + count);
    }
    
    // 判断一个数是否是水仙花数
    private static boolean isNarcissisticNumber(Integer num) {
        int originalNum = num;
        ArrayList<Integer> digits = new ArrayList<>();
        if(originalNum>999 || originalNum<100) return false;
        while (originalNum > 0) {
            digits.add(originalNum % 10);
            originalNum /= 10;
        }
        int sum = 0;
        for (int digit : digits) {
            sum += Math.pow(digit, 3);
        }
        return sum == num;
    }
}

```

###### 要求二及要求三

证明没有二位的自幂数；统计四位五位自幂数

```java
package com.itheima.MathDemo;
/**
 * 各个位数的自幂数统计
 */

import java.util.ArrayList;

public class MathDemo4 {
    public static void main(String[] args) {
        System.out.println("------Narcissistic numbers-------");
        ArrayList<Integer> list = new ArrayList<>();
        for (int i = 1; i < 100000; i++) {
            list.add(i);
        }
        for (int i = 1; i < 6; i++) {
            countNarcissisticNumber(list, i);
        }
    }

    // 统计水仙花数的数量并输出水仙花数列表
    public static void countNarcissisticNumber(ArrayList<Integer> list, int exponent) {
        int count = 0;
        ArrayList <Integer> narcissisticNumbers = new ArrayList<>();
        for(Integer num : list){
            if(isNarcissisticNumber(num, exponent)){
                count++;
                narcissisticNumbers.add(num);
            }
        }
        System.out.println(exponent + "位的自幂数有：" + narcissisticNumbers);
        System.out.println(" Count: " + count);
    }

    // 判断一个数是否是水仙花数
    private static boolean isNarcissisticNumber(Integer num, int exponent) {
        int originalNum = num;
        ArrayList<Integer> digits = new ArrayList<>();
        if(originalNum >= Math.pow(10, exponent) || originalNum <= Math.pow(10, exponent-1)) return false;
        while (originalNum > 0) {
            digits.add(originalNum % 10);
            originalNum /= 10;
        }
        int sum = 0;
        for (int digit : digits) {
            sum += Math.pow(digit, exponent);
        }
        return sum == num;
    }
}

```



## System

一个工具类，提供了与系统相关的方法

| 方法名                                                       | 说明                                       |
| ------------------------------------------------------------ | ------------------------------------------ |
| `public static void exit(int status)`                        | 终止当前运行的 Java 虚拟机，0 表示正常退出 |
| `public static long currentTimeMillis()`                     | 获取当前系统时间（毫秒值）                 |
| `public static void arraycopy(Object src, int srcPos, Object dest, int destPos, int length)` | 数组复制                                   |

### `exit()`

参数称为状态码，0表示虚拟机正常停止，非0为异常停止

正常停止之后后面的代码都不会执行

```java
public class SystemDemo1 {
    public static void main(String[] args) {
        System.out.println("开始");
        System.exit(0);
        System.out.println("结束");//不会执行
    }
}
```

### currentTimeMillis()

计算当前时间到1970-01-01-00:00:00（时间戳）的毫秒数，东八区则是8点

```java
long startTime = System.currentTimeMillis();
System.out.println("开始计时：" + startTime);
```

应用于计时测效率，在代码开头结尾放，计算差值

> 这里使用之前的判断质数的新旧方法比较效率

```java
package com.itheima.systemDemo;
/**
 * System 类常用方法：
 *
 * public static void exit(int status)
 *      终止当前运行的 Java 虚拟机，0 表示正常退出
 *
 * public static long currentTimeMillis()
 *      获取当前系统时间（毫秒值）
 *
 * public static void arraycopy(Object src, int srcPos, Object dest, int destPos, int length)
 *      数组复制
 */

public class SystemDemo2 {
    public static void main(String[] args) {
        long startTime = System.currentTimeMillis();
        for (int i = 1; i < 10000; i++) {
            isPrimeImproved(i);
        }
        System.out.println();
        long endTime = System.currentTimeMillis();
        System.out.println("isPrimeImproved 耗时：" + (endTime - startTime) + "ms");

        long startTime2 = System.currentTimeMillis();
        for (int i = 1; i < 10000; i++) {
            isPrime(i);
        }
        System.out.println();
        long endTime2 = System.currentTimeMillis();
        System.out.println("isPrime 耗时：" + (endTime2 - startTime2) + "ms");

    }
    public static boolean isPrimeImproved(int num) {
        int sqrt = (int) Math.sqrt(num);
        for (int i = 2; i <= sqrt; i++) {
            if (num % i == 0) {
                return false;
            }
        }
        System.out.print(num + " ");
        return true;
    }
    public static boolean isPrime(int num) {
        for (int i = 2; i < num; i++) {
            if (num % i == 0) {
                return false;
            }
        }
        System.out.print(num + " ");
        return true;
    }
}

```

```java
D:\Java\jdk-25.0.1\bin\java.exe "-javaagent:D:\idea\IntelliJ IDEA 2026.2.1\lib\idea_rt.jar=64838" -Dfile.encoding=UTF-8 -Dsun.stdout.encoding=UTF-8 -Dsun.stderr.encoding=UTF-8 -classpath D:\java_course\java_se_learning\code\out\production\day18-code com.itheima.systemDemo.SystemDemo2
1 2 3 5 7 11 13 17 19 23 29 31 37 41 43 47 53 59 61 67 71 73 79 83 89 97 101 103 107 109 113 127 131 137 139 149 151 157 163 167 173 179 181 191 193 197 199 211 223 227 229 233 239 241 251 257 263 269 271 277 281 283 293 307 311 313 317 331 337 347 349 353 359 367 373 379 383 389 397 401 409 419 421 431 433 439 443 449 457 461 463 467 479 487 491 499 503 509 521 523 541 547 557 563 569 571 577 587 593 599 601 607 613 617 619 631 641 643 647 653 659 661 673 677 683 691 701 709 719 727 733 739 743 751 757 761 769 773 787 797 809 811 821 823 827 829 839 853 857 859 863 877 881 883 887 907 911 919 929 937 941 947 953 967 971 977 983 991 997 1009 1013 1019 1021 1031 1033 1039 1049 1051 1061 1063 1069 1087 1091 1093 1097 1103 1109 1117 1123 1129 1151 1153 1163 1171 1181 1187 1193 1201 1213 1217 1223 1229 1231 1237 1249 1259 1277 1279 1283 1289 1291 1297 1301 1303 1307 1319 1321 1327 1361 1367 1373 1381 1399 1409 1423 1427 1429 1433 1439 1447 1451 1453 1459 1471 1481 1483 1487 1489 1493 1499 1511 1523 1531 1543 1549 1553 1559 1567 1571 1579 1583 1597 1601 1607 1609 1613 1619 1621 1627 1637 1657 1663 1667 1669 1693 1697 1699 1709 1721 1723 1733 1741 1747 1753 1759 1777 1783 1787 1789 1801 1811 1823 1831 1847 1861 1867 1871 1873 1877 1879 1889 1901 1907 1913 1931 1933 1949 1951 1973 1979 1987 1993 1997 1999 2003 2011 2017 2027 2029 2039 2053 2063 2069 2081 2083 2087 2089 2099 2111 2113 2129 2131 2137 2141 2143 2153 2161 2179 2203 2207 2213 2221 2237 2239 2243 2251 2267 2269 2273 2281 2287 2293 2297 2309 2311 2333 2339 2341 2347 2351 2357 2371 2377 2381 2383 2389 2393 2399 2411 2417 2423 2437 2441 2447 2459 2467 2473 2477 2503 2521 2531 2539 2543 2549 2551 2557 2579 2591 2593 2609 2617 2621 2633 2647 2657 2659 2663 2671 2677 2683 2687 2689 2693 2699 2707 2711 2713 2719 2729 2731 2741 2749 2753 2767 2777 2789 2791 2797 2801 2803 2819 2833 2837 2843 2851 2857 2861 2879 2887 2897 2903 2909 2917 2927 2939 2953 2957 2963 2969 2971 2999 3001 3011 3019 3023 3037 3041 3049 3061 3067 3079 3083 3089 3109 3119 3121 3137 3163 3167 3169 3181 3187 3191 3203 3209 3217 3221 3229 3251 3253 3257 3259 3271 3299 3301 3307 3313 3319 3323 3329 3331 3343 3347 3359 3361 3371 3373 3389 3391 3407 3413 3433 3449 3457 3461 3463 3467 3469 3491 3499 3511 3517 3527 3529 3533 3539 3541 3547 3557 3559 3571 3581 3583 3593 3607 3613 3617 3623 3631 3637 3643 3659 3671 3673 3677 3691 3697 3701 3709 3719 3727 3733 3739 3761 3767 3769 3779 3793 3797 3803 3821 3823 3833 3847 3851 3853 3863 3877 3881 3889 3907 3911 3917 3919 3923 3929 3931 3943 3947 3967 3989 4001 4003 4007 4013 4019 4021 4027 4049 4051 4057 4073 4079 4091 4093 4099 4111 4127 4129 4133 4139 4153 4157 4159 4177 4201 4211 4217 4219 4229 4231 4241 4243 4253 4259 4261 4271 4273 4283 4289 4297 4327 4337 4339 4349 4357 4363 4373 4391 4397 4409 4421 4423 4441 4447 4451 4457 4463 4481 4483 4493 4507 4513 4517 4519 4523 4547 4549 4561 4567 4583 4591 4597 4603 4621 4637 4639 4643 4649 4651 4657 4663 4673 4679 4691 4703 4721 4723 4729 4733 4751 4759 4783 4787 4789 4793 4799 4801 4813 4817 4831 4861 4871 4877 4889 4903 4909 4919 4931 4933 4937 4943 4951 4957 4967 4969 4973 4987 4993 4999 5003 5009 5011 5021 5023 5039 5051 5059 5077 5081 5087 5099 5101 5107 5113 5119 5147 5153 5167 5171 5179 5189 5197 5209 5227 5231 5233 5237 5261 5273 5279 5281 5297 5303 5309 5323 5333 5347 5351 5381 5387 5393 5399 5407 5413 5417 5419 5431 5437 5441 5443 5449 5471 5477 5479 5483 5501 5503 5507 5519 5521 5527 5531 5557 5563 5569 5573 5581 5591 5623 5639 5641 5647 5651 5653 5657 5659 5669 5683 5689 5693 5701 5711 5717 5737 5741 5743 5749 5779 5783 5791 5801 5807 5813 5821 5827 5839 5843 5849 5851 5857 5861 5867 5869 5879 5881 5897 5903 5923 5927 5939 5953 5981 5987 6007 6011 6029 6037 6043 6047 6053 6067 6073 6079 6089 6091 6101 6113 6121 6131 6133 6143 6151 6163 6173 6197 6199 6203 6211 6217 6221 6229 6247 6257 6263 6269 6271 6277 6287 6299 6301 6311 6317 6323 6329 6337 6343 6353 6359 6361 6367 6373 6379 6389 6397 6421 6427 6449 6451 6469 6473 6481 6491 6521 6529 6547 6551 6553 6563 6569 6571 6577 6581 6599 6607 6619 6637 6653 6659 6661 6673 6679 6689 6691 6701 6703 6709 6719 6733 6737 6761 6763 6779 6781 6791 6793 6803 6823 6827 6829 6833 6841 6857 6863 6869 6871 6883 6899 6907 6911 6917 6947 6949 6959 6961 6967 6971 6977 6983 6991 6997 7001 7013 7019 7027 7039 7043 7057 7069 7079 7103 7109 7121 7127 7129 7151 7159 7177 7187 7193 7207 7211 7213 7219 7229 7237 7243 7247 7253 7283 7297 7307 7309 7321 7331 7333 7349 7351 7369 7393 7411 7417 7433 7451 7457 7459 7477 7481 7487 7489 7499 7507 7517 7523 7529 7537 7541 7547 7549 7559 7561 7573 7577 7583 7589 7591 7603 7607 7621 7639 7643 7649 7669 7673 7681 7687 7691 7699 7703 7717 7723 7727 7741 7753 7757 7759 7789 7793 7817 7823 7829 7841 7853 7867 7873 7877 7879 7883 7901 7907 7919 7927 7933 7937 7949 7951 7963 7993 8009 8011 8017 8039 8053 8059 8069 8081 8087 8089 8093 8101 8111 8117 8123 8147 8161 8167 8171 8179 8191 8209 8219 8221 8231 8233 8237 8243 8263 8269 8273 8287 8291 8293 8297 8311 8317 8329 8353 8363 8369 8377 8387 8389 8419 8423 8429 8431 8443 8447 8461 8467 8501 8513 8521 8527 8537 8539 8543 8563 8573 8581 8597 8599 8609 8623 8627 8629 8641 8647 8663 8669 8677 8681 8689 8693 8699 8707 8713 8719 8731 8737 8741 8747 8753 8761 8779 8783 8803 8807 8819 8821 8831 8837 8839 8849 8861 8863 8867 8887 8893 8923 8929 8933 8941 8951 8963 8969 8971 8999 9001 9007 9011 9013 9029 9041 9043 9049 9059 9067 9091 9103 9109 9127 9133 9137 9151 9157 9161 9173 9181 9187 9199 9203 9209 9221 9227 9239 9241 9257 9277 9281 9283 9293 9311 9319 9323 9337 9341 9343 9349 9371 9377 9391 9397 9403 9413 9419 9421 9431 9433 9437 9439 9461 9463 9467 9473 9479 9491 9497 9511 9521 9533 9539 9547 9551 9587 9601 9613 9619 9623 9629 9631 9643 9649 9661 9677 9679 9689 9697 9719 9721 9733 9739 9743 9749 9767 9769 9781 9787 9791 9803 9811 9817 9829 9833 9839 9851 9857 9859 9871 9883 9887 9901 9907 9923 9929 9931 9941 9949 9967 9973 
isPrimeImproved 耗时：17ms
1 2 3 5 7 11 13 17 19 23 29 31 37 41 43 47 53 59 61 67 71 73 79 83 89 97 101 103 107 109 113 127 131 137 139 149 151 157 163 167 173 179 181 191 193 197 199 211 223 227 229 233 239 241 251 257 263 269 271 277 281 283 293 307 311 313 317 331 337 347 349 353 359 367 373 379 383 389 397 401 409 419 421 431 433 439 443 449 457 461 463 467 479 487 491 499 503 509 521 523 541 547 557 563 569 571 577 587 593 599 601 607 613 617 619 631 641 643 647 653 659 661 673 677 683 691 701 709 719 727 733 739 743 751 757 761 769 773 787 797 809 811 821 823 827 829 839 853 857 859 863 877 881 883 887 907 911 919 929 937 941 947 953 967 971 977 983 991 997 1009 1013 1019 1021 1031 1033 1039 1049 1051 1061 1063 1069 1087 1091 1093 1097 1103 1109 1117 1123 1129 1151 1153 1163 1171 1181 1187 1193 1201 1213 1217 1223 1229 1231 1237 1249 1259 1277 1279 1283 1289 1291 1297 1301 1303 1307 1319 1321 1327 1361 1367 1373 1381 1399 1409 1423 1427 1429 1433 1439 1447 1451 1453 1459 1471 1481 1483 1487 1489 1493 1499 1511 1523 1531 1543 1549 1553 1559 1567 1571 1579 1583 1597 1601 1607 1609 1613 1619 1621 1627 1637 1657 1663 1667 1669 1693 1697 1699 1709 1721 1723 1733 1741 1747 1753 1759 1777 1783 1787 1789 1801 1811 1823 1831 1847 1861 1867 1871 1873 1877 1879 1889 1901 1907 1913 1931 1933 1949 1951 1973 1979 1987 1993 1997 1999 2003 2011 2017 2027 2029 2039 2053 2063 2069 2081 2083 2087 2089 2099 2111 2113 2129 2131 2137 2141 2143 2153 2161 2179 2203 2207 2213 2221 2237 2239 2243 2251 2267 2269 2273 2281 2287 2293 2297 2309 2311 2333 2339 2341 2347 2351 2357 2371 2377 2381 2383 2389 2393 2399 2411 2417 2423 2437 2441 2447 2459 2467 2473 2477 2503 2521 2531 2539 2543 2549 2551 2557 2579 2591 2593 2609 2617 2621 2633 2647 2657 2659 2663 2671 2677 2683 2687 2689 2693 2699 2707 2711 2713 2719 2729 2731 2741 2749 2753 2767 2777 2789 2791 2797 2801 2803 2819 2833 2837 2843 2851 2857 2861 2879 2887 2897 2903 2909 2917 2927 2939 2953 2957 2963 2969 2971 2999 3001 3011 3019 3023 3037 3041 3049 3061 3067 3079 3083 3089 3109 3119 3121 3137 3163 3167 3169 3181 3187 3191 3203 3209 3217 3221 3229 3251 3253 3257 3259 3271 3299 3301 3307 3313 3319 3323 3329 3331 3343 3347 3359 3361 3371 3373 3389 3391 3407 3413 3433 3449 3457 3461 3463 3467 3469 3491 3499 3511 3517 3527 3529 3533 3539 3541 3547 3557 3559 3571 3581 3583 3593 3607 3613 3617 3623 3631 3637 3643 3659 3671 3673 3677 3691 3697 3701 3709 3719 3727 3733 3739 3761 3767 3769 3779 3793 3797 3803 3821 3823 3833 3847 3851 3853 3863 3877 3881 3889 3907 3911 3917 3919 3923 3929 3931 3943 3947 3967 3989 4001 4003 4007 4013 4019 4021 4027 4049 4051 4057 4073 4079 4091 4093 4099 4111 4127 4129 4133 4139 4153 4157 4159 4177 4201 4211 4217 4219 4229 4231 4241 4243 4253 4259 4261 4271 4273 4283 4289 4297 4327 4337 4339 4349 4357 4363 4373 4391 4397 4409 4421 4423 4441 4447 4451 4457 4463 4481 4483 4493 4507 4513 4517 4519 4523 4547 4549 4561 4567 4583 4591 4597 4603 4621 4637 4639 4643 4649 4651 4657 4663 4673 4679 4691 4703 4721 4723 4729 4733 4751 4759 4783 4787 4789 4793 4799 4801 4813 4817 4831 4861 4871 4877 4889 4903 4909 4919 4931 4933 4937 4943 4951 4957 4967 4969 4973 4987 4993 4999 5003 5009 5011 5021 5023 5039 5051 5059 5077 5081 5087 5099 5101 5107 5113 5119 5147 5153 5167 5171 5179 5189 5197 5209 5227 5231 5233 5237 5261 5273 5279 5281 5297 5303 5309 5323 5333 5347 5351 5381 5387 5393 5399 5407 5413 5417 5419 5431 5437 5441 5443 5449 5471 5477 5479 5483 5501 5503 5507 5519 5521 5527 5531 5557 5563 5569 5573 5581 5591 5623 5639 5641 5647 5651 5653 5657 5659 5669 5683 5689 5693 5701 5711 5717 5737 5741 5743 5749 5779 5783 5791 5801 5807 5813 5821 5827 5839 5843 5849 5851 5857 5861 5867 5869 5879 5881 5897 5903 5923 5927 5939 5953 5981 5987 6007 6011 6029 6037 6043 6047 6053 6067 6073 6079 6089 6091 6101 6113 6121 6131 6133 6143 6151 6163 6173 6197 6199 6203 6211 6217 6221 6229 6247 6257 6263 6269 6271 6277 6287 6299 6301 6311 6317 6323 6329 6337 6343 6353 6359 6361 6367 6373 6379 6389 6397 6421 6427 6449 6451 6469 6473 6481 6491 6521 6529 6547 6551 6553 6563 6569 6571 6577 6581 6599 6607 6619 6637 6653 6659 6661 6673 6679 6689 6691 6701 6703 6709 6719 6733 6737 6761 6763 6779 6781 6791 6793 6803 6823 6827 6829 6833 6841 6857 6863 6869 6871 6883 6899 6907 6911 6917 6947 6949 6959 6961 6967 6971 6977 6983 6991 6997 7001 7013 7019 7027 7039 7043 7057 7069 7079 7103 7109 7121 7127 7129 7151 7159 7177 7187 7193 7207 7211 7213 7219 7229 7237 7243 7247 7253 7283 7297 7307 7309 7321 7331 7333 7349 7351 7369 7393 7411 7417 7433 7451 7457 7459 7477 7481 7487 7489 7499 7507 7517 7523 7529 7537 7541 7547 7549 7559 7561 7573 7577 7583 7589 7591 7603 7607 7621 7639 7643 7649 7669 7673 7681 7687 7691 7699 7703 7717 7723 7727 7741 7753 7757 7759 7789 7793 7817 7823 7829 7841 7853 7867 7873 7877 7879 7883 7901 7907 7919 7927 7933 7937 7949 7951 7963 7993 8009 8011 8017 8039 8053 8059 8069 8081 8087 8089 8093 8101 8111 8117 8123 8147 8161 8167 8171 8179 8191 8209 8219 8221 8231 8233 8237 8243 8263 8269 8273 8287 8291 8293 8297 8311 8317 8329 8353 8363 8369 8377 8387 8389 8419 8423 8429 8431 8443 8447 8461 8467 8501 8513 8521 8527 8537 8539 8543 8563 8573 8581 8597 8599 8609 8623 8627 8629 8641 8647 8663 8669 8677 8681 8689 8693 8699 8707 8713 8719 8731 8737 8741 8747 8753 8761 8779 8783 8803 8807 8819 8821 8831 8837 8839 8849 8861 8863 8867 8887 8893 8923 8929 8933 8941 8951 8963 8969 8971 8999 9001 9007 9011 9013 9029 9041 9043 9049 9059 9067 9091 9103 9109 9127 9133 9137 9151 9157 9161 9173 9181 9187 9199 9203 9209 9221 9227 9239 9241 9257 9277 9281 9283 9293 9311 9319 9323 9337 9341 9343 9349 9371 9377 9391 9397 9403 9413 9419 9421 9431 9433 9437 9439 9461 9463 9467 9473 9479 9491 9497 9511 9521 9533 9539 9547 9551 9587 9601 9613 9619 9623 9629 9631 9643 9649 9661 9677 9679 9689 9697 9719 9721 9733 9739 9743 9749 9767 9769 9781 9787 9791 9803 9811 9817 9829 9833 9839 9851 9857 9859 9871 9883 9887 9901 9907 9923 9929 9931 9941 9949 9967 9973 
isPrime 耗时：57ms

进程已结束，退出代码为 0

```

### `arraycopy(Object src, int srcPos, Object dest, int destPos, int length)`

参数较多

| 参数      | 英文含义             | 中文翻译                       |
| --------- | -------------------- | ------------------------------ |
| `src`     | source               | 源数组                         |
| `srcPos`  | source position      | 源数组开始复制的位置（索引）   |
| `dest`    | destination          | 目标数组                       |
| `destPos` | destination position | 目标数组开始存放的位置（索引） |
| `length`  | length               | 复制的元素个数                 |

```
public class SystemDemo3 {
    public static void main(String[] args) {
        int[] src = {1, 2, 3, 4, 5};
        int[] dest = new int[5];

        System.arraycopy(src, 0, dest, 1, 3);
        System.out.println(dest[0] + " " + dest[1] + " " + dest[2] + " " + dest[3] + " " + dest[4]);
        //0 1 2 3 0
    }
}
```

#### 注意点1：使用要求

**只能作用于数组**（虽然形参类型是object）

拷贝时要注意数组越界问题

#### 注意点2：数组元素

基本数据类型：

元素必须一摸一样，否则报错

引用数据类型：

元素可以由子类拷贝到基类，也就是我们的[向上转型](#补充：基类引用指子类)，基类引用指向子类

另外这种是浅拷贝，也就是只复制了引用，而不是完全创建新的对象

```java
public class SystemDemo4 {
    public static void main(String[] args) {
        Student s1 = new Student("张三", 18);
        Student s2 = new Student("李四", 20);
        Student s3 = new Student("王五", 22);
        Student[] students = {s1, s2, s3};

        Person[] persons = new Person[students.length];
        System.arraycopy(students, 0, persons, 0, students.length);

        persons[0].setName("张三丰");

        for (Person person : persons) {
            person.print();
        }
        for (Student student : students) {
            student.print();
        }
    }
}
class Person {
    private String name;
    private int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public void print() {
        System.out.println("name: " + name + ", age: " + age);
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

class Student extends Person {
    public Student(String name, int age) {
        super(name, age);
    }

    @Override
    public String getName() {
        return super.getName();
    }

    @Override
    public void setName(String name) {
        super.setName(name);
    }

    @Override
    public int getAge() {
        return super.getAge();
    }

    @Override
    public void setAge(int age) {
        super.setAge(age);
    }
}

```

```java
D:\Java\jdk-25.0.1\bin\java.exe "-javaagent:D:\idea\IntelliJ IDEA 2026.2.1\lib\idea_rt.jar=60797" -Dfile.encoding=UTF-8 -Dsun.stdout.encoding=UTF-8 -Dsun.stderr.encoding=UTF-8 -classpath D:\java_course\java_se_learning\code\out\production\day18-code com.itheima.systemDemo.SystemDemo4
name: 张三丰, age: 18
name: 李四, age: 20
name: 王五, age: 22
name: 张三丰, age: 18
name: 李四, age: 20
name: 王五, age: 22

进程已结束，退出代码为 0

```

所以看可以看到，在改变了复制后的数组元素`Person[0]`，原先的数组元素`Student[0]`也发生了改变

#### 注意点3：顶层类

一般来说，我们一个`java`文件中只放一个类或接口或枚举类（内部类除外）

但是呢，实际上一个`Java`文件中可以放多个类；

> 例如上一个注意点2的代码

```java
public class Test {

    class Inner {

    }

    static class StaticInner {

    }
}

class Student {

}
```

其中的`Test`、`Student`类被称为顶层类

![image-20261217211115742](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20261217211115742.png)

不过呢，一个Java文件中只能有一个`public`的顶层类

> 便于Java查找

编译之后类都会有对应的`.class文件`，也就是实际上对JVM来说，你的类写同一个Java文件内还是分为多个Java文件本质上没有区别

------

补充一点别的，

![image-20261217211956216](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20261217211956216.png)

在IDEA中，我们的文件都是这样的分类形式

实际上它们都是`.java`文件，只不过是IDEA帮我们渲染出来的，便于文件阅读

## `Runtime`

表示**当前**虚拟机的运行环境

其中的方法并不是静态的，所以需要先创建对象才可以用，不过这个对象需要特殊创建

| 方法名                                   | 说明                                  |
| ---------------------------------------- | ------------------------------------- |
| `public static Runtime getRuntime()`     | 获取当前 JVM 的 Runtime 对象          |
| `public void exit(int status)`           | 终止当前 JVM                          |
| `public void gc()`                       | 请求 JVM 执行垃圾回收                 |
| `public long freeMemory()`               | 获取 JVM 当前空闲内存量（字节）       |
| `public long totalMemory()`              | 获取 JVM 当前已分配的内存总量（字节） |
| `public long maxMemory()`                | 获取 JVM 尝试使用的最大内存量（字节） |
| `public int availableProcessors()`       | 获取 JVM 可用的处理器数量             |
| `public Process exec(String[] cmdarray)` | 执行指定的外部命令，启动一个新进程    |

### `getRuntime()`

前面我们说了，这个对象的创建比较特别，实际上就是在Java设置模式中学过的[单体模式](#笔记还没补充到这里)，非常经典

![image-20261217214947215](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20261217214947215.png)

这样设置保证了在同一环境下，获取的`Runtime`对象是同一个

```java
package com.itheima.runtimeDemo;

public class RuntimeDemo1 {
    public static void main(String[] args) {
        Runtime runtime1 = Runtime.getRuntime();
        Runtime runtime2 = Runtime.getRuntime();

        System.out.println(runtime1 == runtime2);//true
    }
}
```

这个对象既然不是我们主动创建的，又是谁创建的呢？什么时机创建的？

![image-20261217215934215](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20261217215934215.png)

当JVM第一次使用`Runtime`类时，会触发类的初始化

而类的初始化过程中，JVM会执行静态变量的初始化操作，也就是

![image-20261217215602023](https://cdn.jsdelivr.net/gh/aylierliu-hash/image_hosting/images/image-20261217215602023.png)

从而执行了创建`Runtime`对象的语句

#### 类的初始化

Java 中，触发类初始化的行为称为**主动使用（Active Use）**。

| 行为                             | 示例                       | 是否触发初始化               |
| -------------------------------- | -------------------------- | ---------------------------- |
| 创建类的对象                     | `new Student()`            | 是                           |
| 调用类的静态方法                 | `Student.show()`           | 是                           |
| 使用类的静态变量（非编译期常量） | `Student.age`              | 是                           |
| 使用反射初始化类                 | `Class.forName("Student")` | 是                           |
| 初始化子类                       | `new Dog()`                | 会先初始化父类，再初始化子类 |

不过类只会初始化一次，如果已经初始化了，不会重复初始化

