package b6.factory;

import b6.discount.DiscountStrategy;
import b6.payment.PaymentMethod;
import b6.notification.NotificationService;

public interface SalesChannelFactory {

    DiscountStrategy createDiscountStrategy();

    PaymentMethod createPaymentMethod();

    NotificationService createNotificationService();

}