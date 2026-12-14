
package com.mycompany.kaohsiungtea;

import java.util.ArrayList;

public class Order {

    // 建立一個清單，用來存放客人點的飲料
    private ArrayList<Drink> drinks = new ArrayList<>();

    // 將飲料加入訂單
    public void addDrink(Drink drink) {
        drinks.add(drink);
    }

    // 將飲料從訂單刪除
    public void removeDrink(Drink drink) {
        drinks.remove(drink);
    }

    // 計算訂單總金額
    public int getTotal() {
        int total = 0;

        for (Drink drink : drinks) {
            total += drink.getPrice();
        }

        return total;
    }

    // 取得所有飲料
    public ArrayList<Drink> getDrinks() {
        return drinks;
    }

    // 清空訂單
    public void clearOrder() {
        drinks.clear();
    }
}
