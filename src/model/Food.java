package model;

public abstract class Food implements Discountable {
    protected int amount;
    protected double price;
    protected boolean isVegeterian;

protected Food(int amount, double price, boolean isVegetarian) {
    this.amount = amount;
    this.price = price;
    this.isVegeterian = isVegetarian;
}
public int getAmount() {
    return amount;
}
public double getPrice() {
    return price;
}
public boolean isVegeterian() {
    return isVegeterian;
}
@Override
    public double getDiscount() {
    return 0.0;
}
}
