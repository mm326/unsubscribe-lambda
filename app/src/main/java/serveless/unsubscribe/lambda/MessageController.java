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

import java.util.List;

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
        LOGGER.info("making GET request for messages API");
        return gmailService
                .getMessages(headers.get("Authorization"), "");
    }

    @Post("/delete")
    @Status(HttpStatus.ACCEPTED)
    public Publisher<Void> batchDelete(HttpHeaders headers,  @QueryValue("ids") List<String> ids) {
        LOGGER.info("making batch DELETE for messages API");
        return gmailHttpClient
                .batchDeleteMessages(headers.get("Authorization"), ids);
    }

    @Post("/archive")
    @Status(HttpStatus.ACCEPTED)
    public Publisher<Void> batchArchive(HttpHeaders headers,  @QueryValue("removeLabelIds") List<String> ids) {
        LOGGER.info("making batch ARCHIVE for messages API {}" , ids);
        return gmailHttpClient
                .batchArchive(headers.get("Authorization"), ids);
    }

}
