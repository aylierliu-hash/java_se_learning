package com.itheima.innerClassDemo.innerClassDemo3;

public class Outer {
    private int a = 10;
        class Inner{
            private int a = 20;
            public void show(){
                int a = 30;

                //输出10
                Outer outer = new Outer();
                System.out.println(outer.a);
                //输出20
                Inner inner = outer.new Inner();
                System.out.println(inner.a);
                //输出30
                System.out.println(a);

                //另外说明，规范的做法是这样的
                System.out.println(a);
                System.out.println(this.a);
                System.out.println(Outer.this.a);

            }
        }

}
