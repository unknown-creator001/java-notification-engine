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
        Map<Notification.Channel,Sender> map=new EnumMap<>(Notification.Channel.class);
        for(Sender strategy:strategies){
            if(map.putIfAbsent(strategy.channel(),strategy)!=null)
                throw new IllegalArgumentException("Duplicate provider for "+strategy.channel());
        }
        this.senders=Map.copyOf(map);
    }

    /** Polymorphic dispatch selects the implementation through its interface. */
    public Delivery deliver(Notification request){
        Objects.requireNonNull(request);
        Sender sender=senders.get(request.channel());
        if(sender==null)throw new IllegalArgumentException("Unsupported channel: "+request.channel());
        try{
            sender.send(request);
            return new Delivery(request.channel(),true,"Delivered (simulated)");
        }catch(DeliveryException e){
            // Business delivery failure is a result. Invalid input still fails fast.
            return new Delivery(request.channel(),false,"Provider unavailable (simulated)");
        }
    }

    /** Process independently; invalid requests remain explicit programmer errors. */
    public List<Delivery> deliverAll(List<Notification> requests){
        return requests.stream().map(this::deliver).toList();
    }
}
