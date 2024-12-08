package serveless.unsubscribe.lambda;

import io.micronaut.http.HttpHeaders;
import io.micronaut.http.HttpRequest;
import io.micronaut.http.HttpResponse;
import io.micronaut.http.HttpStatus;
import io.micronaut.http.annotation.Error;
import io.micronaut.http.annotation.*;
import org.reactivestreams.Publisher;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import serveless.unsubscribe.lambda.client.GmailHttpClient;
import serveless.unsubscribe.lambda.client.MarketingHttpClient;
import serveless.unsubscribe.lambda.dto.ClientMessage;
import serveless.unsubscribe.lambda.dto.MailList;
import serveless.unsubscribe.lambda.dto.Message;
import serveless.unsubscribe.lambda.service.GmailService;

@Controller("/messages")
public class MessageController {

    private static final Logger LOGGER = LoggerFactory.getLogger(MessageController.class);
    private final GmailHttpClient gmailHttpClient;
    private final MarketingHttpClient marketingHttpClient;
    private final GmailService gmailService;

    public MessageController(GmailHttpClient gmailHttpClient, MarketingHttpClient marketingHttpClient, GmailService gmailService) {
        this.gmailHttpClient = gmailHttpClient;
        this.marketingHttpClient = marketingHttpClient;
        this.gmailService = gmailService;
    }


    @Get
    @Status(HttpStatus.ACCEPTED)
    public Publisher<ClientMessage> getMessages(HttpHeaders headers) {
        LOGGER.info("making request for messages API");
        return gmailService
                .getMessages(headers.get("Authorization"), "");
    }

    @Error(exception = Exception.class)
    public HttpResponse<Void> catchAllExceptionHandler(HttpRequest<?> request) {
        LOGGER.error("Incoming request {} failed with method {}", request.getUri(), request.getMethod());
        return HttpResponse.<Void> badRequest();
    }

}
