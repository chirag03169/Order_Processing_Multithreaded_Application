package thread;

import service.OrderService;

public class OrderTask implements Runnable {

    private OrderService orderService;

    public OrderTask(OrderService orderService) {
        this.orderService = orderService;
    }

    @Override
    public void run() {
        orderService.placeOrder();
    }
}
