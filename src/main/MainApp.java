package main;

import model.Product;
import service.OrderService;
import thread.OrderTask;

import java.util.ArrayList;
import java.util.List;

public class MainApp {

    public static void main(String[] args) {

        Product product = new Product(10);
        OrderService orderService = new OrderService(product);

        List<Thread> threads = new ArrayList<>();

        for (int i = 1; i <= 20; i++) {
            Thread t = new Thread(new OrderTask(orderService));
            t.setName("User-" + i);
            threads.add(t);
            t.start();
        }

        //  Proper handling
        for (Thread t : threads) {
            try {
                t.join();
            } catch (InterruptedException e) {
                System.out.println("Main thread interrupted while waiting!");
                Thread.currentThread().interrupt();
            }
        }

        System.out.println("\n All orders processed!");
    }
}