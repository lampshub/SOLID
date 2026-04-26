package messaging;

import java.util.Arrays;
import java.util.List;

public class CompositeSender implements MessageSender{

    private final List<MessageSender> senders;

//    ...은 MessageSender를 ,(콤마)로 구분하여 개수 제한없이 나열할수있게 선언
    public CompositeSender(MessageSender... senders) {
        this.senders = Arrays.asList(senders);
    }

    @Override
    public SendResult send(String message) {
        for (MessageSender messageSender : senders){
            SendResult result = messageSender.send(message);
            if (!result.isSuccess()){
                return result;
            }
        }
        return new SendResult(true, null);
    }
}
