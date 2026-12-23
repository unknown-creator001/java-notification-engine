package learning.notify;

/** Expected simulated provider failure, separate from invalid request errors. */
public final class DeliveryException extends RuntimeException {
    public DeliveryException(String message){super(message);}
}
