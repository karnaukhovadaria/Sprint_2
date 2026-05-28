package service;

import model.Food;

public class ShoppingCart {
    private Food[] items;

    public ShoppingCart(Food[] items) {
        this.items = items;
    }
    public double getTotalWithoutDiscount() {
        double total = 0;
        for (Food item : items) {
            total += item.getAmount() * item.getPrice();
        }
        return total;
    }
    public double getTotalWithDiscount() {
        double total = 0;
        for (Food item : items) {
            double discountPercent = item.getDiscount();
            double itemPrice = item.getAmount() * item.getPrice();
            double discountedPrice = itemPrice * (1 - discountPercent / 100);
            total += discountedPrice;
        }
        return total;
    }
    public double getTotalVegetarianWithoutDiscount() {
        double total = 0;
        for (Food item : items) {
            if (item.isVegeterian()) {
                total += item.getAmount() * item.getPrice();

            }
        }
        return total;
    }
}
