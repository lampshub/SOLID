package messaging;

public class DecoratorService implements MessageSender{

    private final MessageSender messageSender;

    public DecoratorService(MessageSender messageSender) {
        this.messageSender = messageSender;
    }


    //wrapper클래스 활용해서 여러 클래스에 한번에 적용시킴
    @Override
    public SendResult send(String message) {
        String newMessage = message.replace("hanwha", "**");
        SendResult result = messageSender.send(newMessage);

        return result;
    }
}
