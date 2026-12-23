package learning.notify;

import java.util.*;

/**
 * The engine has no switch over concrete provider classes. Adding a strategy
 * is done by registering it. Constructor injection also makes testing simple.
 */
public final class NotificationEngine {
    public record Delivery(Notification.Channel channel,boolean delivered,String detail){}
    private final Map<Notification.Channel,Sender> senders;

    /** <? extends Sender> accepts a list of any Sender subtype. */
    public NotificationEngine(Collection<? extends Sender> strategies){
        // TODO: Build an immutable registry of channel strategies and reject duplicates.
        throw new UnsupportedOperationException("TODO implementation");
    }

    /** Polymorphic dispatch selects the implementation through its interface. */
    public Delivery deliver(Notification request){
        // TODO: Resolve by channel, delegate and distinguish provider failure from invalid input.
        throw new UnsupportedOperationException("TODO implementation");
    }

    /** Process independently; invalid requests remain explicit programmer errors. */
    public List<Delivery> deliverAll(List<Notification> requests){
        // TODO: Map notifications to delivery results.
        throw new UnsupportedOperationException("TODO implementation");
    }
}
