
package com.mycompany.kaohsiungtea;

import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.geometry.Insets;
import javafx.geometry.Pos;

import java.util.ArrayList;
import java.util.List;

public class Main extends Application {

    private Order order = new Order();
    private Member member = new Member("一般會員");
    private CouponManager couponManager = new CouponManager();
    private SalesManager salesManager = new SalesManager();

    private Coupon appliedCoupon;
    private int discountAmount = 0;

    private TextField quantityField;
    private TextField memberNameField;
    private TextField couponField;

    private ComboBox<String> sweetnessBox;
    private ComboBox<String> iceBox;

    private CheckBox pearlCheck;
    private CheckBox coconutCheck;
    private CheckBox puddingCheck;

    private ListView<String> cartList;
    private ListView<String> rankingList;

    private Label totalLabel;
    private Label discountLabel;
    private Label finalTotalLabel;
    private Label pointsLabel;

    @Override
    public void start(Stage stage) {

        Label title = new Label("高雄好茶");
        title.getStyleClass().add("shop-title");

        Label subtitle = new Label("每天一杯好茶，帶來好心情！");
        subtitle.getStyleClass().add("shop-subtitle");

        VBox header = new VBox(8, title, subtitle);
        header.setAlignment(Pos.CENTER);
        header.setPadding(new Insets(20));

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

        GridPane productGrid = new GridPane();
        productGrid.setHgap(15);
        productGrid.setVgap(15);
        productGrid.setPadding(new Insets(20));
        productGrid.getStyleClass().add("product-grid");

        quantityField = new TextField("1");
        quantityField.setPromptText("請輸入購買數量");

        sweetnessBox = new ComboBox<>();
        sweetnessBox.getItems().addAll(
            "無糖", "微糖", "半糖", "少糖", "全糖"
        );
        sweetnessBox.setValue("半糖");

        iceBox = new ComboBox<>();
        iceBox.getItems().addAll(
            "去冰", "微冰", "少冰", "正常冰"
        );
        iceBox.setValue("正常冰");

        pearlCheck = new CheckBox("珍珠");
        coconutCheck = new CheckBox("椰果");
        puddingCheck = new CheckBox("布丁");

        cartList = new ListView<>();
        cartList.setPrefHeight(150);
        cartList.getStyleClass().add("cart-list");

        rankingList = new ListView<>();
        rankingList.setPrefHeight(180);
        rankingList.getStyleClass().add("ranking-list");

        totalLabel = new Label("商品金額：$0");
        totalLabel.getStyleClass().add("total-label");

        discountLabel = new Label("優惠折扣：$0");
        discountLabel.getStyleClass().add("discount-label");

        finalTotalLabel = new Label("結帳金額：$0");
        finalTotalLabel.getStyleClass().add("final-total-label");

        for (int i = 0; i < menu.length; i++) {

            Drink drink = menu[i];

            Label name = new Label(drink.getName());
            name.getStyleClass().add("product-name");

            Label price = new Label("$" + drink.getPrice());
            price.getStyleClass().add("product-price");

            Button addButton = new Button("加入購物車");

            addButton.setMaxWidth(Double.MAX_VALUE);

            addButton.setOnAction(e -> addToCart(drink));

            VBox card = new VBox(12, name, price, addButton);
            card.setAlignment(Pos.CENTER);
            card.setPadding(new Insets(20));
            card.setPrefWidth(150);
            card.getStyleClass().add("product-card");

            productGrid.add(card, i % 4, i / 4);
        }

        Label quantityTitle = new Label("購買數量：");
        Label sweetnessTitle = new Label("選擇甜度：");
        Label iceTitle = new Label("選擇冰塊：");
        Label toppingTitle = new Label("選擇加料（每份 $10）：");

        VBox toppingBox = new VBox(
            5,
            pearlCheck,
            coconutCheck,
            puddingCheck
        );

        Label cartTitle = new Label("我的購物車");
        cartTitle.getStyleClass().add("cart-title");

        Button clearButton = new Button("清空購物車");

        clearButton.setOnAction(e -> {

            order.clearOrder();
            appliedCoupon = null;
            discountAmount = 0;
            couponField.clear();

            updateCart();

            showMessage("購物車已清空！");
        });

        Label memberTitle = new Label("會員中心");
        memberTitle.getStyleClass().add("cart-title");

        memberNameField = new TextField();
        memberNameField.setPromptText("請輸入會員姓名");

        pointsLabel = new Label("目前點數：0 點");

        Label couponTitle = new Label("優惠券");

        couponField = new TextField();
        couponField.setPromptText("請輸入優惠碼（例如 KAO50）");
        couponField.getStyleClass().add("coupon-field");

        Label couponHint = new Label(
            "可用優惠碼：KAO50、TEA90、LOVE85"
        );
        couponHint.getStyleClass().add("coupon-hint");
        couponHint.setWrapText(true);

        Button couponButton = new Button("使用優惠券");

        couponButton.setOnAction(e -> applyCoupon());

        Label rankingTitle = new Label("人氣飲料排行榜");
        rankingTitle.getStyleClass().add("cart-title");

        Button checkoutButton = new Button("結帳");
        checkoutButton.setMaxWidth(Double.MAX_VALUE);

        checkoutButton.setOnAction(e -> checkout());

        VBox cartBox = new VBox(
            10,
            cartTitle,
            quantityTitle,
            quantityField,
            sweetnessTitle,
            sweetnessBox,
            iceTitle,
            iceBox,
            toppingTitle,
            toppingBox,
            cartList,
            totalLabel,
            discountLabel,
            finalTotalLabel,
            clearButton,
            memberTitle,
            memberNameField,
            pointsLabel,
            couponTitle,
            couponField,
            couponHint,
            couponButton,
            checkoutButton
        );

        cartBox.setPadding(new Insets(20));
        cartBox.setPrefWidth(320);
        cartBox.setAlignment(Pos.TOP_CENTER);
        cartBox.getStyleClass().add("cart-box");

        VBox rankingBox = new VBox(
            10,
            rankingTitle,
            rankingList
        );

        rankingBox.setPadding(new Insets(15));
        rankingBox.getStyleClass().add("ranking-box");

        VBox centerBox = new VBox(
            10,
            productGrid,
            rankingBox
        );

        BorderPane layout = new BorderPane();
        layout.setTop(header);
        layout.setCenter(centerBox);
        layout.setRight(cartBox);

        ScrollPane scrollPane = new ScrollPane(layout);
        scrollPane.setFitToWidth(true);
        scrollPane.setFitToHeight(true);

        Scene scene = new Scene(scrollPane, 1250, 850);

        var css = getClass().getResource(
            "/com/mycompany/kaohsiungtea/style.css"
        );

        if (css != null) {
            scene.getStylesheets().add(css.toExternalForm());
        }

        stage.setTitle("高雄好茶｜完整互動式飲料品牌");
        stage.setScene(scene);
        stage.show();

        updateCart();
        updateMember();
        updateRanking();
    }

    private void addToCart(Drink drink) {

        String input = quantityField.getText().trim();

        if (input.isEmpty()) {
            showError("請輸入購買數量！");
            return;
        }

        int quantity;

        try {
            quantity = Integer.parseInt(input);
        } catch (NumberFormatException ex) {
            showError("輸入錯誤！請輸入整數！");
            return;
        }

        if (quantity <= 0) {
            showError("購買數量必須大於 0！");
            return;
        }

        List<String> toppings = new ArrayList<>();

        if (pearlCheck.isSelected()) {
            toppings.add("珍珠");
        }

        if (coconutCheck.isSelected()) {
            toppings.add("椰果");
        }

        if (puddingCheck.isSelected()) {
            toppings.add("布丁");
        }

        OrderItem item = new OrderItem(
            drink,
            quantity,
            sweetnessBox.getValue(),
            iceBox.getValue(),
            toppings
        );

        order.addDrink(item);

        updateCart();

        showMessage(
            "成功加入購物車！\n"
            + drink.getName()
            + "\n數量：" + quantity + " 杯"
        );
    }

    private void applyCoupon() {

        if (order.isEmpty()) {
            showError("請先加入飲料再使用優惠券！");
            return;
        }

        String code = couponField.getText().trim();

        if (code.isEmpty()) {
            showError("請輸入優惠券代碼！");
            return;
        }

        Coupon coupon = couponManager.findCoupon(code);

        if (coupon == null) {
            showError("找不到此優惠券！");
            return;
        }

        int amount = order.getTotal();

        if (!coupon.isValid(amount)) {
            showError(
                "未達到優惠券使用門檻！\n"
                + "最低消費：$"
                + coupon.getMinimumAmount()
            );
            return;
        }

        appliedCoupon = coupon;
        discountAmount = coupon.calculateDiscount(amount);

        updateCart();

        showMessage(
            "優惠券使用成功！\n"
            + coupon.getDescription()
            + "\n折扣金額：$" + discountAmount
        );
    }

    private void checkout() {

        if (order.isEmpty()) {
            showError("購物車是空的！");
            return;
        }

        String memberName = memberNameField.getText().trim();

        if (memberName.isEmpty()) {
            memberName = "一般會員";
        }

        member.setName(memberName);

        int originalAmount = order.getTotal();

        if (appliedCoupon != null
                && !appliedCoupon.isValid(originalAmount)) {

            appliedCoupon = null;
            discountAmount = 0;
        }

        if (appliedCoupon != null) {
            discountAmount =
                appliedCoupon.calculateDiscount(originalAmount);
        } else {
            discountAmount = 0;
        }

        int finalAmount = Math.max(
            0,
            originalAmount - discountAmount
        );

        for (OrderItem item : order.getItems()) {
            salesManager.recordSale(
                item.getDrink(),
                item.getQuantity()
            );
        }

        member.earnPoints(finalAmount);

        int earnedPoints = finalAmount / 10;

        updateRanking();

        showMessage(
            "訂購成功！\n"
            + "會員：" + member.getName()
            + "\n原始金額：$" + originalAmount
            + "\n優惠折扣：$" + discountAmount
            + "\n實付金額：$" + finalAmount
            + "\n本次獲得點數：" + earnedPoints + " 點"
            + "\n目前會員點數：" + member.getPoints() + " 點"
        );

        order.clearOrder();
        appliedCoupon = null;
        discountAmount = 0;
        couponField.clear();

        updateCart();
        updateMember();
    }

    private void updateCart() {

        cartList.getItems().clear();

        for (OrderItem item : order.getItems()) {
            cartList.getItems().add(item.getDescription());
        }

        int originalAmount = order.getTotal();

        if (appliedCoupon != null
                && !appliedCoupon.isValid(originalAmount)) {
            appliedCoupon = null;
        }

        if (appliedCoupon == null) {
            discountAmount = 0;
        } else {
            discountAmount =
                appliedCoupon.calculateDiscount(originalAmount);
        }

        int finalAmount = Math.max(
            0,
            originalAmount - discountAmount
        );

        totalLabel.setText("商品金額：$" + originalAmount);
        discountLabel.setText("優惠折扣：-$" + discountAmount);
        finalTotalLabel.setText("結帳金額：$" + finalAmount);
    }

    private void updateMember() {

        pointsLabel.setText(
            "會員：" + member.getName()
            + "｜目前點數：" + member.getPoints() + " 點"
        );
    }

    private void updateRanking() {

        rankingList.getItems().clear();

        List<String> ranking = salesManager.getTopThree();

        if (ranking.isEmpty()) {
            rankingList.getItems().add("目前尚無銷售紀錄");
        } else {
            rankingList.getItems().addAll(ranking);
        }
    }

    private void showError(String message) {

        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("高雄好茶");
        alert.setHeaderText("操作錯誤！");
        alert.setContentText(message);
        alert.showAndWait();
    }

    private void showMessage(String message) {

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("高雄好茶");
        alert.setHeaderText("操作提示");
        alert.setContentText(message);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
