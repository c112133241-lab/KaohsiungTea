
package com.mycompany.kaohsiungtea;

import java.util.ArrayList;
import java.util.List;

public class OrderItem {

    private Drink drink;
    private int quantity;
    private String sweetness;
    private String ice;
    private List<String> toppings;
    private int toppingPrice;

    public OrderItem(
            Drink drink,
            int quantity,
            String sweetness,
            String ice,
            List<String> toppings) {

        this.drink = drink;
        this.quantity = quantity;
        this.sweetness = sweetness;
        this.ice = ice;
        this.toppings = new ArrayList<>(toppings);
        this.toppingPrice = toppings.size() * 10;
    }

    public Drink getDrink() {
        return drink;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getSweetness() {
        return sweetness;
    }

    public String getIce() {
        return ice;
    }

    public List<String> getToppings() {
        return toppings;
    }

    public int getSubtotal() {
        return (drink.getPrice() + toppingPrice) * quantity;
    }

    public String getDescription() {

        String toppingText;

        if (toppings.isEmpty()) {
            toppingText = "無";
        } else {
            toppingText = String.join("、", toppings);
        }

        return drink.getName()
                + " x " + quantity + " 杯\n"
                + "甜度：" + sweetness + "\n"
                + "冰塊：" + ice + "\n"
                + "加料：" + toppingText
                + "\n小計：$" + getSubtotal();
    }
}
