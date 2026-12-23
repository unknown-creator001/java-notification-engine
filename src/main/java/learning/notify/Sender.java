package learning.notify;

/**
 * Strategy interface: callers depend on this contract rather than a concrete
 * email, SMS or push implementation. Each implementation owns channel rules.
 */
public interface Sender {
    Notification.Channel channel();
    void send(Notification notification) throws DeliveryException;
}
