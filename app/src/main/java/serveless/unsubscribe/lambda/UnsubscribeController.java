package serveless.unsubscribe.lambda;

import io.micronaut.http.HttpStatus;
import io.micronaut.http.annotation.*;
import org.reactivestreams.Publisher;
import serveless.unsubscribe.lambda.client.GmailHttpClient;
import serveless.unsubscribe.lambda.dto.Message;
import serveless.unsubscribe.lambda.dto.MessageList;
import serveless.unsubscribe.lambda.service.UnsubscribeService;

@Controller("/unsubscribe")
public class UnsubscribeController {

    private final GmailHttpClient gmailHttpClient;
    private final UnsubscribeService unsubscribeService;

    public UnsubscribeController(GmailHttpClient gmailHttpClient, UnsubscribeService unsubscribeService) {
        this.gmailHttpClient = gmailHttpClient;
        this.unsubscribeService = unsubscribeService;
    }

    @Delete
    @Status(HttpStatus.NO_CONTENT)
    public void unsubscribe(@QueryValue("url") String url) {
        unsubscribeService.unsubscribe(url);
    }

    @Get
    @Status(HttpStatus.ACCEPTED)
    public Publisher<MessageList> getMessages() {
        return gmailHttpClient.fetchMessages("");
    }

    @Get("/{id}")
    @Status(HttpStatus.ACCEPTED)
    public Publisher<Message> getMessage(String id) {
        return gmailHttpClient.fetchMessage(id, "");
    }

}
