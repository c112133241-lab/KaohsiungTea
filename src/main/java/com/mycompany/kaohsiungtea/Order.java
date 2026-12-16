
package com.mycompany.kaohsiungtea;

import java.util.ArrayList;
import java.util.List;

public class Order {

    private List<OrderItem> items = new ArrayList<>();

    public void addDrink(OrderItem item) {
        items.add(item);
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public int getTotal() {

        int total = 0;

        for (OrderItem item : items) {
            total += item.getSubtotal();
        }

        return total;
    }

    public void clearOrder() {
        items.clear();
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }
}
