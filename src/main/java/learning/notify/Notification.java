package learning.notify;

/** Domain values are immutable records. Channel determines which strategy is selected. */
public record Notification(Channel channel,String recipient,String text){
    public enum Channel{EMAIL,SMS,PUSH}
    public Notification{
        if(channel==null||recipient==null||recipient.isBlank()||text==null||text.isBlank())
            throw new IllegalArgumentException("Channel, recipient and message are required.");
        recipient=recipient.strip();text=text.strip();
        if(text.length()>300)throw new IllegalArgumentException("Maximum 300 characters.");
    }
}
