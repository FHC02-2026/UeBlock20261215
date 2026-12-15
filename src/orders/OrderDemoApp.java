package orders;

import java.util.ArrayList;

public class OrderDemoApp {
    static void main() {

        OrderPosition op = new OrderPosition("t-shirt", 2, 29.9);
        OrderPosition op2 = new OrderPosition("jeans", 1, 129.9);
        System.out.println(op.getCosts());
        System.out.println(op.toString());

        ArrayList<OrderPosition> orderPositions = new ArrayList<>();
        orderPositions.add(op);
        orderPositions.add(op2);

        OrderPosition[] orderPositionsArray = new OrderPosition[2];
        orderPositionsArray[0] = op;
        orderPositionsArray[1] = op2;


        Order order = new Order("AT123456", orderPositions);
        order.printOrder();


    }
}
