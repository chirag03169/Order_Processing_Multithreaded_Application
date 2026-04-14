package service;
import model.Product;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;

public class OrderService {

    private Product product;

    private AtomicInteger orderCounter = new AtomicInteger(0);
    private ReentrantLock paymentLock = new ReentrantLock();
    private volatile boolean systemRunning = true;

    public OrderService(Product product) {
        this.product = product;
    }

    public void stopSystem() {
        systemRunning = false;
    }

    public void placeOrder() {

        if (!systemRunning) {
            System.out.println(Thread.currentThread().getName()
                    + " - System Stopped");
            return;
        }

        int orderId = orderCounter.incrementAndGet();

        // =========================
        // STEP 1: CHECK STOCK
        // =========================
        synchronized (this) {
            if (product.getAvailableQuantity() <= 0) {
                System.out.println(Thread.currentThread().getName()
                        + " - Product Unavailable | OrderID: " + orderId);
                return;
            }
        }

        // =========================
        //  STEP 2: PAYMENT (WAIT)
        // =========================
        try {
            paymentLock.lock(); //

            System.out.println(Thread.currentThread().getName()
                    + " - Payment Processing | OrderID: " + orderId);

            Thread.sleep(200);

            System.out.println(Thread.currentThread().getName()
                    + " - Payment Successful | OrderID: " + orderId);

        } catch (InterruptedException e) {
            e.printStackTrace();
        } finally {
            paymentLock.unlock();
        }

        // =========================
        // 🛒 STEP 3: REDUCE STOCK
        // =========================
        synchronized (this) {

            if (product.getAvailableQuantity() <= 0) {
                System.out.println(Thread.currentThread().getName()
                        + " - Product is Out of Stock  | OrderID: " + orderId);
                return;
            }

            product.reduceQuantity();

            System.out.println(Thread.currentThread().getName()
                    + " - Order Executed | OrderID: " + orderId
                    + " | Remaining: " + product.getAvailableQuantity());
        }
    }
}



