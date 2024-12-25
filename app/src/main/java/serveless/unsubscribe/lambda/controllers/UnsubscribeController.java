package serveless.unsubscribe.lambda.controllers;

import io.micronaut.http.*;
import io.micronaut.http.annotation.Controller;
import io.micronaut.http.annotation.Get;
import io.micronaut.http.annotation.Delete;
import io.micronaut.http.annotation.Error;
import io.micronaut.http.annotation.Status;
import io.micronaut.http.annotation.QueryValue;
import org.reactivestreams.Publisher;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import serveless.unsubscribe.lambda.client.GmailHttpClient;
import serveless.unsubscribe.lambda.client.MarketingHttpClient;
import serveless.unsubscribe.lambda.dto.gmail.ClientMessage;
import serveless.unsubscribe.lambda.dto.gmail.MailList;
import serveless.unsubscribe.lambda.service.GmailService;

@Controller("/unsubscribe")
public class UnsubscribeController {

    private static final Logger LOGGER = LoggerFactory.getLogger(UnsubscribeController.class);
    private final GmailHttpClient gmailHttpClient;
    private final MarketingHttpClient marketingHttpClient;
    private final GmailService gmailService;

    public UnsubscribeController(GmailHttpClient gmailHttpClient, MarketingHttpClient marketingHttpClient, GmailService gmailService) {
        this.gmailHttpClient = gmailHttpClient;
        this.marketingHttpClient = marketingHttpClient;
        this.gmailService = gmailService;
    }


    @Delete
    @Status(HttpStatus.NO_CONTENT)
    public Publisher<Void> unsubscribe(HttpHeaders headers, @QueryValue("url") String url) {
       LOGGER.info("making request for unsubscribe API for url {}", url);
       return marketingHttpClient.unsubscribe(url);
    }

    @Delete("/{id}")
    @Status(HttpStatus.ACCEPTED)
    public Publisher<Void> deleteMessage(String id, HttpHeaders headers) {
        LOGGER.info("making request for delete message API for id {}", id);
        return gmailService
                .deleteClientMessage(id, headers.get("Authorization"));
    }

    @Get
    @Status(HttpStatus.ACCEPTED)
    public Publisher<MailList> getMessages(HttpHeaders headers, @QueryValue("pageToken") String pageToken) {
        LOGGER.info("making request for list API");
        return gmailHttpClient
                .fetchMessages(headers.get("Authorization"), pageToken);
    }

    @Get("/num")
    @Status(HttpStatus.ACCEPTED)
    public Publisher<Integer> getMessagesFrom(HttpHeaders headers, @QueryValue("q") String from) {
        LOGGER.info("making request for list API with q parameter");
        return gmailHttpClient
                .fetchMessagesFrom(headers.get("Authorization"), from);
    }

    @Get("/{id}")
    @Status(HttpStatus.ACCEPTED)
    public Publisher<ClientMessage> getMessage(String id, HttpHeaders headers) {
        LOGGER.info("making request for get message API for id {}", id);
        return gmailService
                .getClientMessage(id, headers.get("Authorization"));
    }

    @Error(exception = Exception.class)
    public HttpResponse<Void> catchAllExceptionHandler(HttpRequest<?> request) {
        LOGGER.error("Incoming request {} failed with method {}", request.getUri(), request.getMethod());
        return HttpResponse.<Void> badRequest();
    }

}
