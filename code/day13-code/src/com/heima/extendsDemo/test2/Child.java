package com.heima.extendsDemo.test2;

public class Child extends Parent{
    private String id;

    @Override
    public void eat(){
        System.out.println("child-----eat");
    }

    public void drink(){
        System.out.println("child-----drink");
    }


    public Child() {
    }

    public Child(String name, int age, String id){
        super(name, age);
        this.id = id;
    }


    /**
     * 获取
     * @return id
     */
    public String getId() {
        return id;
    }

    /**
     * 设置
     * @param id
     */
    public void setId(String id) {
        this.id = id;
    }

    public String toString() {
        return "Child{id = " + id + "}";
    }
}
