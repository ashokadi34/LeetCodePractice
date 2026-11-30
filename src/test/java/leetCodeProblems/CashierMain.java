package leetCodeProblems;

import java.util.HashMap;
import java.util.Map;

public class CashierMain {

    static class Cashier {

        private final int n;
        private final int discount;
        private final Map<Integer, Integer> priceById;
        private int customerCount;

        public Cashier(int n, int discount, int[] products, int[] prices) {
            this.n = n;
            this.discount = discount;
            this.priceById = new HashMap<>();
            this.customerCount = 0;

            for (int i = 0; i < products.length; i++) {
                priceById.put(products[i], prices[i]);
            }
        }

        public double getBill(int[] product, int[] amount) {
            long subtotal = 0;

            for (int i = 0; i < product.length; i++) {
                subtotal += (long) amount[i] * priceById.get(product[i]);
            }

            customerCount++;

            if (customerCount % n == 0) {
                return subtotal * (100 - discount) / 100.0;
            }

            return subtotal;
        }
    }

    public static void main(String[] args) {
        int n = 3;
        int discount = 50;

        int[] products = {1, 2, 3, 4, 5, 6, 7};
        int[] prices = {100, 200, 300, 400, 300, 200, 100};

        Cashier cashier = new Cashier(n, discount, products, prices);

        System.out.println(cashier.getBill(new int[]{1, 2}, new int[]{1, 2}));
        System.out.println(cashier.getBill(new int[]{3, 7}, new int[]{10, 10}));
        System.out.println(cashier.getBill(
                new int[]{1, 2, 3, 4, 5, 6, 7},
                new int[]{1, 1, 1, 1, 1, 1, 1}
        ));
        System.out.println(cashier.getBill(new int[]{4}, new int[]{10}));
        System.out.println(cashier.getBill(new int[]{7, 3}, new int[]{10, 10}));
        System.out.println(cashier.getBill(
                new int[]{7, 5, 3, 1, 6, 4, 2},
                new int[]{10, 10, 10, 9, 9, 9, 7}
        ));
        System.out.println(cashier.getBill(new int[]{2, 3, 5}, new int[]{5, 3, 2}));
    }
}