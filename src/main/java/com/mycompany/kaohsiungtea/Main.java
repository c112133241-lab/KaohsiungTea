
package com.mycompany.kaohsiungtea;

import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.text.Font;

public class Main extends Application {

    // 建立訂單物件
    private Order order = new Order();

    // 購物車
    private ListView<String> cartList;

    // 總金額
    private Label totalLabel;

    @Override
    public void start(Stage stage) {

        // ===== 1. 建立店名 =====

        Label title = new Label("高雄好茶");
        title.setFont(new Font(32));
        title.setStyle("-fx-text-fill: #70452B; -fx-font-weight: bold;");

        Label subtitle = new Label("每天一杯好茶，帶來好心情！");
        subtitle.setFont(new Font(15));

        VBox header = new VBox(8, title, subtitle);
        header.setAlignment(Pos.CENTER);
        header.setPadding(new Insets(20));

        // ===== 2. 建立飲料商品 =====

        Drink[] menu = {
            new Drink("珍珠奶茶", 60, ""),
            new Drink("芒果綠茶", 65, ""),
            new Drink("檸檬綠茶", 50, ""),
            new Drink("芋頭鮮奶", 70, ""),
            new Drink("百香果綠茶", 55, ""),
            new Drink("冬瓜檸檬", 50, ""),
            new Drink("抹茶拿鐵", 70, ""),
            new Drink("黑糖鮮奶", 65, "")
        };

        // 商品排列區域
        GridPane productGrid = new GridPane();

        productGrid.setHgap(15);
        productGrid.setVgap(15);
        productGrid.setPadding(new Insets(20));

        // 把 8 種飲料放進畫面
        for (int i = 0; i < menu.length; i++) {

            Drink drink = menu[i];

            Label name = new Label(drink.getName());
            name.setFont(new Font(18));

            Label price = new Label("$" + drink.getPrice());
            price.setFont(new Font(16));

            Button addButton = new Button("加入購物車");

            // 按下按鈕，把飲料加入訂單
            addButton.setOnAction(e -> {

                order.addDrink(drink);

                updateCart();
            });

            VBox card = new VBox(12);
            card.setAlignment(Pos.CENTER);
            card.setPadding(new Insets(20));
            card.setPrefWidth(150);

            card.setStyle(
                "-fx-background-color: #FFF8EF;" +
                "-fx-background-radius: 15;" +
                "-fx-border-color: #E5C7A5;" +
                "-fx-border-radius: 15;"
            );

            card.getChildren().addAll(name, price, addButton);

            // 每排 4 個商品
            productGrid.add(card, i % 4, i / 4);
        }

        // ===== 3. 建立購物車 =====

        Label cartTitle = new Label("我的購物車");
        cartTitle.setFont(new Font(22));

        cartList = new ListView<>();
        cartList.setPrefHeight(300);

        totalLabel = new Label("總金額：$0");
        totalLabel.setFont(new Font(20));

        // 清空購物車按鈕
        Button clearButton = new Button("清空購物車");

        clearButton.setOnAction(e -> {

            order.clearOrder();

            updateCart();
        });

        // 結帳按鈕
        Button checkoutButton = new Button("結帳");

        checkoutButton.setOnAction(e -> {

            if (order.getDrinks().isEmpty()) {

                showMessage("購物車是空的，請先選擇飲料！");

            } else {

                showMessage(
                    "訂購成功！\n總金額：$" + order.getTotal()
                );

                order.clearOrder();

                updateCart();
            }
        });

        VBox cartBox = new VBox(
            15,
            cartTitle,
            cartList,
            totalLabel,
            clearButton,
            checkoutButton
        );

        cartBox.setPadding(new Insets(20));
        cartBox.setPrefWidth(280);
        cartBox.setAlignment(Pos.TOP_CENTER);

        // ===== 4. 組合整個畫面 =====

        BorderPane layout = new BorderPane();

        layout.setTop(header);
        layout.setCenter(productGrid);
        layout.setRight(cartBox);

        layout.setStyle("-fx-background-color: #FFFDF8;");

        // ===== 5. 建立視窗 =====

        Scene scene = new Scene(layout, 1050, 650);

        stage.setTitle("高雄好茶｜線上點餐系統");
        stage.setScene(scene);
        stage.show();
    }

    // ===== 更新購物車 =====

    private void updateCart() {

        cartList.getItems().clear();

        for (Drink drink : order.getDrinks()) {

            cartList.getItems().add(
                drink.getName() + "  $" + drink.getPrice()
            );
        }

        totalLabel.setText("總金額：$" + order.getTotal());
    }

    // ===== 顯示訊息 =====

    private void showMessage(String message) {

        Alert alert = new Alert(Alert.AlertType.INFORMATION);

        alert.setTitle("高雄好茶");
        alert.setHeaderText(null);
        alert.setContentText(message);

        alert.showAndWait();
    }

    public static void main(String[] args) {

        launch(args);
    }
}
