package com.wackstr.leetcode;

/*
2026-11-30 1357
 */
public class Discounts_1357 {
    private static class Cashier {
        private static final int LIMIT = 200;

        private final int[] prices;
        private final int n;
        private final int discount;

        private int currCount;

        public Cashier(int n, int discount, int[] products, int[] prices) {
            this.n = n;
            this.discount = discount;
            this.prices = new int[LIMIT + 1];
            for (int i = 0; i < products.length; i++) {
                this.prices[products[i]]=  prices[i];
            }
            currCount = 0;
        }

        public double getBill(int[] product, int[] amount) {
            this.currCount = (this.currCount + 1) % this.n;
            double res = 0;
            for (int i = 0; i < product.length; i++) {
                res += prices[product[i]] * amount[i];
            }
            if(currCount == 0) res *= (1.0-this.discount/100.0);
            return res;
        }
    }
}
