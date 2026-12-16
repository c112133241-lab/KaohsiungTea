
package com.mycompany.kaohsiungtea;

import java.util.ArrayList;
import java.util.List;

public class CouponManager {

    private List<Coupon> coupons = new ArrayList<>();

    public CouponManager() {

        coupons.add(
            new Coupon("KAO50", 200, "FIXED", 50)
        );

        coupons.add(
            new Coupon("TEA90", 100, "PERCENTAGE", 90)
        );

        coupons.add(
            new Coupon("LOVE85", 300, "PERCENTAGE", 85)
        );
    }

    public Coupon findCoupon(String code) {

        for (Coupon coupon : coupons) {

            if (coupon.getCode().equalsIgnoreCase(code.trim())) {
                return coupon;
            }
        }

        return null;
    }

    public List<Coupon> getCoupons() {
        return coupons;
    }
}
