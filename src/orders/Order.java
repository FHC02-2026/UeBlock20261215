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
        System.out.println("orderPositions = " + orderPositions);
    }
}
