package learning.notify;

import java.util.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static learning.notify.Notification.Channel;
class NotificationEngineTest {
    @Test void dispatchesStrategiesWithoutNetwork(){
        List<String> messages=new ArrayList<>();
        var engine=new NotificationEngine(List.of(new SimulatedSenders.Email(messages::add),new SimulatedSenders.Sms(messages::add),new SimulatedSenders.Push(messages::add)));
        var results=engine.deliverAll(List.of(new Notification(Channel.EMAIL,"a@example.test","Hello"),new Notification(Channel.SMS,"sms-0001","Text"),new Notification(Channel.PUSH,"device-abc","Push")));
        assertEquals(3,messages.size());assertTrue(results.stream().allMatch(NotificationEngine.Delivery::delivered));
    }
    @Test void rejectsInvalidRecipientAndDuplicateProvider(){
        Sender email=new SimulatedSenders.Email(s->{});
        var engine=new NotificationEngine(List.of(email));
        assertThrows(IllegalArgumentException.class,()->engine.deliver(new Notification(Channel.EMAIL,"invalid","Text")));
        assertThrows(IllegalArgumentException.class,()->new NotificationEngine(List.of(email,email)));
        assertThrows(IllegalArgumentException.class,()->engine.deliver(new Notification(Channel.SMS,"sms-0001","Text")));
    }
    @Test void expectedFailureProducesFailureResult(){
        Sender failing=new Sender(){
            public Channel channel(){return Channel.PUSH;}
            public void send(Notification request){throw new DeliveryException("offline");}
        };
        var engine=new NotificationEngine(List.of(failing));
        assertFalse(engine.deliver(new Notification(Channel.PUSH,"device-abc","Text")).delivered());
    }
}
