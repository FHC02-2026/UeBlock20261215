package orders;

import java.util.ArrayList;

public class Order {
    private String orderNumber;
    private ArrayList<OrderPosition> orderPositions;

    public Order(String orderNumber, ArrayList<OrderPosition> orderPositions) {
        this.orderNumber = orderNumber;
        this.orderPositions = orderPositions;
    }

    public Order(String orderNumber) {
        this.orderNumber = orderNumber;
        orderPositions = new ArrayList<>();
    }

    public void printOrder() {
        System.out.println("orderNumber = " + orderNumber);
        //System.out.println("orderPositions = " + orderPositions);

        for (int i = 0; i < orderPositions.size(); i++) {
            OrderPosition current = orderPositions.get(i);
            System.out.println("Bestellzeile " + (i + 1) + ": " + current.getArticleName()
                    + ", Menge: " + current.getAmount() + " x " + current.getPrice() + " = " + current.getCosts() + " €");
        }

        System.out.println("Total Costs: " + getCosts());
    }

    public void printOrder2() {
        System.out.println("orderNumber = " + orderNumber);

        for (OrderPosition current : orderPositions) {
            System.out.println("Bestellzeile: " + current.getArticleName()
                    + ", Menge: " + current.getAmount() + " x " + current.getPrice() + " = " + current.getCosts() + " €");
        }
    }

    public double getCosts() {
        double totalCosts = 0;

        for (OrderPosition current : orderPositions) {
            totalCosts += current.getCosts();
        }
        return totalCosts;
    }
}
