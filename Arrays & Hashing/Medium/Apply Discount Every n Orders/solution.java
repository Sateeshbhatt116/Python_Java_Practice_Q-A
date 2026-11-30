import java.util.HashMap;
import java.util.Map;

class Cashier {
    private final int n;
    private final int discount;
    private final Map<Integer, Integer> priceOf = new HashMap<>();
    private int customers = 0;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        for (int i = 0; i < products.length; i++) {
            priceOf.put(products[i], prices[i]);
        }
    }

    public double getBill(int[] product, int[] amount) {
        customers++;

        long subtotal = 0;
        for (int i = 0; i < product.length; i++) {
            subtotal += (long) priceOf.get(product[i]) * amount[i];
        }

        if (customers % n == 0) {
            return subtotal * (100 - discount) / 100.0;
        }
        return subtotal;
    }
}