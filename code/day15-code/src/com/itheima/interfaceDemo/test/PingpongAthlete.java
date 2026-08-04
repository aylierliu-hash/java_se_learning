package com.itheima.interfaceDemo.test;

public class PingpongAthlete extends Athlete implements SpeakEnglish{
    public PingpongAthlete() {
    }

    public PingpongAthlete(String name, int age) {
        super(name, age);
    }

    @Override
    public void learn() {
        System.out.println(this+"学打乒乓球");
    }

    @Override
    public void speakEnglish() {
        System.out.println(this+"说英语");
    }

}
