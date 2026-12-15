package orders;

public class OrderDemoApp {
    static void main() {

        OrderPosition op = new OrderPosition("t-shirt", 2, 29.9);

        System.out.println(op.getCosts());
        System.out.println(op.toString());

    }
}
