package b6.service;

import b6.factory.SalesChannelFactory;
import b6.discount.DiscountStrategy;
import b6.payment.PaymentMethod;
import b6.notification.NotificationService;

public class OrderService {

    private DiscountStrategy discount;
    private PaymentMethod payment;
    private NotificationService notification;

    public OrderService(SalesChannelFactory factory) {

        discount = factory.createDiscountStrategy();
        payment = factory.createPaymentMethod();
        notification = factory.createNotificationService();

    }

    public void processOrder(String product, double price, int quantity) {

        double total = price * quantity;

        System.out.println("Sản phẩm: " + product + " | Tổng tiền: " + total);

        double finalAmount = discount.applyDiscount(total);

        payment.pay(finalAmount);

        notification.notifyUser("Đơn hàng thành công");

    }

}