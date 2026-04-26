package messaging;

public class SlackService implements MessageSender{
    @Override
    public SendResult send(String message) {    //슬랙발송

        System.out.println("슬랙 발송: " + message);
        return new SendResult(true, null);
    }
}
