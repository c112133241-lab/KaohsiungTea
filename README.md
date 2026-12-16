# 高雄好茶 KaohsiungTea

## 一、專案介紹

本專案旨在實踐 Java 程式設計、JavaFX 介面設計及 CSS 樣式應用，將程式設計知識整合為具備基本購物流程的應用程式。
「高雄好茶」是一款使用 Java 與 JavaFX 開發的簡易飲料線上點餐系統。透過圖形化使用者介面（GUI），讓使用者能夠瀏覽飲料商品、輸入購買數量、管理購物車，並完成訂單結帳。

## 二、使用技術

- Java
- JavaFX
- Maven
- NetBeans IDE

## 三、系統功能

1.飲料商品展示（Product Display):顯示飲料商品名稱及價格，方便使用者瀏覽與選擇。

2.購買數量輸入（Quantity Input):提供數量輸入欄位，讓使用者自行設定購買數量。

3.加入購物車（Add to Cart):將選擇的飲料及購買數量加入購物車，方便管理訂單內容。

4.訂單金額計算（Order Calculation):自動計算各項商品小計及購物車總金額。

5.清空購物車（Clear Cart):提供清空功能，讓使用者可以一次移除購物車中的所有商品。

6.結帳功能（Checkout):確認訂單內容並顯示訂購成功訊息。

7.錯誤提示（Error Handling):當使用者輸入非數字、無效數量或在購物車為空時進行結帳，系統會顯示提示訊息，避免不正確的操作。

## 四、系統畫面

### 主畫面

![主畫面]<img width="1560" height="1014" alt="messageImage_1797398486283" src="https://github.com/user-attachments/assets/e778178f-8ce3-4d60-a0ba-1ebb61adeb08" />>


### 錯誤提示畫面

![錯誤提示]<img width="1557" height="1003" alt="messageImage_1797398452726" src="https://github.com/user-attachments/assets/e9f1ee45-7827-4443-8563-2ad45d4ae342" />>


## 五、操作影片

https://youtu.be/xtAnHECvRn8

## 六、專案架構

- src：Java 原始程式碼、JavaFX 建立圖形化使用者介面（GUI）
- CSS：設計介面配色、字體、按鈕及商品卡片樣式
- screenshots：系統畫面截圖
- pom.xml：Maven 專案設定

KaohsiungTea
├── pom.xml
└── src
    └── main
        ├── java
        │   └── com
        │       └── mycompany
        │           └── kaohsiungtea
        │               ├── Main.java
        │               ├── Drink.java
        │               └── Order.java
        └── resources
            └── com
                └── mycompany
                    └── kaohsiungtea
                        └── style.css

## 七、作者

作者：葉亞諭 c112133241 應用英語系四年級
