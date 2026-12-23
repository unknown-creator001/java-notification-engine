package learning.notify;

import java.util.function.Consumer;
import static learning.notify.Notification.Channel;

/** Three strategies share a safe in-memory sink; none contacts a real provider. */
public final class SimulatedSenders {
    private SimulatedSenders(){}

    // Inheritance here shares a transport simulation; the public contract is Sender.
    public abstract static class Base implements Sender{
        private final Consumer<String> sink;
        protected Base(Consumer<String> sink){this.sink=java.util.Objects.requireNonNull(sink);}
        protected abstract boolean validRecipient(String recipient);

        @Override public final void send(Notification n){
            if(n.channel()!=channel()||!validRecipient(n.recipient()))
                throw new IllegalArgumentException("Invalid recipient for "+channel());
            // Only synthetic addresses are used in the demo. Do not log real messages.
            sink.accept(channel()+": "+n.recipient()+" -> "+n.text());
        }
    }
    public static final class Email extends Base{
        public Email(Consumer<String> sink){super(sink);}
        @Override public Channel channel(){return Channel.EMAIL;}
        @Override protected boolean validRecipient(String value){return value.matches("[A-Za-z0-9_.+-]+@example\\.test");}
    }
    public static final class Sms extends Base{
        public Sms(Consumer<String> sink){super(sink);}
        @Override public Channel channel(){return Channel.SMS;}
        // Synthetic SMS recipient labels, not phone numbers.
        @Override protected boolean validRecipient(String value){return value.matches("sms-[0-9]{4}");}
    }
    public static final class Push extends Base{
        public Push(Consumer<String> sink){super(sink);}
        @Override public Channel channel(){return Channel.PUSH;}
        @Override protected boolean validRecipient(String value){return value.matches("device-[A-Za-z0-9]{3,30}");}
    }
}
