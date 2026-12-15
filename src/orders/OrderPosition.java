package orders;

import java.util.Objects;

public class OrderPosition {

    private String articleName;
    private int amount;
    private double price;

    public OrderPosition(String articleName, int amount, double price) {
        this.articleName = articleName;
        this.amount = amount;
        this.price = price;
    }

    public double getCosts() {
        return amount * price;
    }

    public String toString() {
        return "OrderPosition{" +
                "articleName='" + articleName + '\'' +
                ", amount=" + amount +
                ", price=" + price +
                ", costs=" + getCosts() +
                '}';
    }

    public String getArticleName() {
        return articleName;
    }

    public int getAmount() {
        return amount;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        OrderPosition that = (OrderPosition) o;
        return amount == that.amount && Double.compare(price, that.price) == 0 && Objects.equals(articleName, that.articleName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(articleName, amount, price);
    }
}
