
package com.mycompany.kaohsiungtea;

import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;
import java.util.Comparator;

public class SalesManager {

    private Map<String, Integer> sales = new HashMap<>();

    public void recordSale(Drink drink, int quantity) {

        String name = drink.getName();

        int oldQuantity = sales.getOrDefault(name, 0);

        sales.put(name, oldQuantity + quantity);
    }

    public int getSalesCount(String drinkName) {

        return sales.getOrDefault(drinkName, 0);
    }

    public List<String> getRanking() {

        List<Map.Entry<String, Integer>> ranking =
                new ArrayList<>(sales.entrySet());

        ranking.sort(
            Map.Entry.<String, Integer>comparingByValue(
                Comparator.reverseOrder()
            )
        );

        List<String> result = new ArrayList<>();

        int rank = 1;

        for (Map.Entry<String, Integer> item : ranking) {

            result.add(
                rank + ". " + item.getKey()
                + "｜銷售 " + item.getValue() + " 杯"
            );

            rank++;
        }

        return result;
    }

    public List<String> getTopThree() {

        List<String> ranking = getRanking();

        return ranking.subList(
            0,
            Math.min(3, ranking.size())
        );
    }
}
