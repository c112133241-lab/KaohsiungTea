
package com.mycompany.kaohsiungtea;

public class Member {

    // 會員姓名
    private String name;

    // 會員目前點數
    private int points;

    // 建立會員
    public Member(String name) {

        this.name = name;
        this.points = 0;
    }

    // 取得會員姓名
    public String getName() {

        return name;
    }

    // 取得會員點數
    public int getPoints() {

        return points;
    }

    // 消費累積點數：每消費 10 元累積 1 點
    public void earnPoints(int amount) {

        if (amount <= 0) {
            return;
        }

        int earned = amount / 10;

        points += earned;
    }

    // 使用點數折抵
    // 10 點折抵 1 元
    public boolean usePoints(int pointsToUse) {

        if (pointsToUse <= 0) {
            return false;
        }

        if (pointsToUse > points) {
            return false;
        }

        points -= pointsToUse;

        return true;
    }

    // 修改會員姓名
    public void setName(String name) {

        this.name = name;
    }
}
