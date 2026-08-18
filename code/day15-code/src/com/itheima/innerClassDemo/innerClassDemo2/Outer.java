package com.itheima.innerClassDemo.innerClassDemo2;

public class Outer {
    class PublicInner{
        int a = 10;
    }


    private class PriavteInner {
        int a = 10;

    }

    public PriavteInner getInstance(){
        return new PriavteInner();

    }
}
