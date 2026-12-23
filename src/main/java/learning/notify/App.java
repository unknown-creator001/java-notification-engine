package learning.notify;

import java.util.List;
import static learning.notify.Notification.Channel;

public final class App {
    public static void main(String[] args){
        NotificationEngine engine=new NotificationEngine(List.of(
                new SimulatedSenders.Email(System.out::println),
                new SimulatedSenders.Sms(System.out::println),
                new SimulatedSenders.Push(System.out::println)));
        var results=engine.deliverAll(List.of(new Notification(Channel.EMAIL,"study@example.test","Hello"),
                new Notification(Channel.SMS,"sms-1234","Reminder"),
                new Notification(Channel.PUSH,"device-abc","Update")));
        results.forEach(System.out::println);
    }
}
