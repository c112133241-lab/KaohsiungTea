
package com.mycompany.kaohsiungtea;

public class Coupon {

    private String code;
    private int minimumAmount;
    private String discountType;
    private int discountValue;

    public Coupon(
            String code,
            int minimumAmount,
            String discountType,
            int discountValue) {

        this.code = code;
        this.minimumAmount = minimumAmount;
        this.discountType = discountType;
        this.discountValue = discountValue;
    }

    public String getCode() {
        return code;
    }

    public int getMinimumAmount() {
        return minimumAmount;
    }

    public boolean isValid(int amount) {
        return amount >= minimumAmount;
    }

    public int calculateDiscount(int amount) {

        if (!isValid(amount)) {
            return 0;
        }

        int discount = 0;

        if (discountType.equals("FIXED")) {
            discount = discountValue;
        } else if (discountType.equals("PERCENTAGE")) {
            discount = amount * (100 - discountValue) / 100;
        }

        if (discount > amount) {
            discount = amount;
        }

        return discount;
    }

    public String getDescription() {

        if (discountType.equals("FIXED")) {
            return "折抵 $" + discountValue;
        } else if (discountType.equals("PERCENTAGE")) {
            return discountValue + " 折";
        }

        return "無效優惠";
    }
}
