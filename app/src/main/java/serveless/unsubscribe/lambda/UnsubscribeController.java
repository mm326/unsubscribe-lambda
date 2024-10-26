package serveless.unsubscribe.lambda;

import io.micronaut.http.HttpHeaders;
import io.micronaut.http.HttpStatus;
import io.micronaut.http.annotation.*;
import org.reactivestreams.Publisher;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import serveless.unsubscribe.lambda.client.GmailHttpClient;
import serveless.unsubscribe.lambda.client.MarketingHttpClient;
import serveless.unsubscribe.lambda.dto.MailList;
import serveless.unsubscribe.lambda.dto.Message;

@Controller("/unsubscribe")
public class UnsubscribeController {

    private static Logger logger = LoggerFactory.getLogger(UnsubscribeController.class);

    private final GmailHttpClient gmailHttpClient;
    private final MarketingHttpClient marketingHttpClient;

    public UnsubscribeController(GmailHttpClient gmailHttpClient, MarketingHttpClient marketingHttpClient) {
        this.gmailHttpClient = gmailHttpClient;
        this.marketingHttpClient = marketingHttpClient;
    }

    @Delete
    @Status(HttpStatus.NO_CONTENT)
    public String unsubscribe(@QueryValue("url") String url) {
       logger.info("making request for unsubscribe API for url {}", url);
       return marketingHttpClient.unsubscribe(url);
    }

    @Get
    @Status(HttpStatus.ACCEPTED)
    public Publisher<MailList> getMessages(HttpHeaders headers) {
        logger.info("making request for list API");
        return gmailHttpClient.fetchMessages(headers.get("Authorization"));
    }

    @Get("/{id}")
    @Status(HttpStatus.ACCEPTED)
    public Publisher<Message> getMessage(String id, HttpHeaders headers) {
        logger.info("making request for message API for id {}", id);
        return gmailHttpClient.fetchMessage(id, headers.get("Authorization"));
    }

}
