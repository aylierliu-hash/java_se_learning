package com.itheima.interfaceDemo.test;

public class PingpongCoach extends  Coach implements SpeakEnglish{
    public PingpongCoach() {
    }

    public PingpongCoach(String name, int age) {
        super(name, age);
    }

    @Override
    public void teach() {
        System.out.println(this+"教打乒乓球");
    }

    @Override
    public void speakEnglish() {
        System.out.println(this+"说英语");
    }

}
