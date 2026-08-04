package com.itheima.interfaceDemo.test;

/**
 * 练习
 * 编写带有接口和抽象类的标准avabean类
 * 我们现在有乒乓球运动员和篮球运动员，乒乓球教练和篮球教练。
 * 为了出国交流，跟乒乓球相关的人员都需要学习英语。
 * 请用所有知识分析，在这个案例中，哪些是具体类，哪些是抽象类，哪些是接口?
 * 乒乓球运动员:姓名，年龄，学打乒乓球，说英语篮球运动员:姓名，年龄，学打篮球乒乓球教练:姓名，年龄，教打乒乓球，说英语篮球教练:姓名，年龄，教打篮球
 */
public class Test {
    public static void main(String[] args) {
        PingpongAthlete pingpongAthlete = new PingpongAthlete("小王", 18);
        pingpongAthlete.learn();
        pingpongAthlete.speakEnglish();

        PingpongCoach pingpongCoach = new PingpongCoach("小黄", 30);
        pingpongCoach.teach();
        pingpongCoach.speakEnglish();

        BasketballAthlete basketballAthlete = new BasketballAthlete("小李", 20);
        basketballAthlete.learn();

        BasketballCoach basketballCoach = new BasketballCoach("小张", 37);
        basketballCoach.teach();
    }

}
