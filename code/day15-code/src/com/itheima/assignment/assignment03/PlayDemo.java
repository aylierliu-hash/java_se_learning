package com.itheima.assignment.assignment03;

public class PlayDemo {
    static void main() {
        new Play(){
            @Override
            public void playGame(){
                System.out.println("玩游戏");
            }
        }.playGame();
    }
}
