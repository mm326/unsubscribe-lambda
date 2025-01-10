package serveless.unsubscribe.lambda.controllers;

import io.micronaut.http.HttpHeaders;
import io.micronaut.http.HttpStatus;
import io.micronaut.http.annotation.*;
import org.reactivestreams.Publisher;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import serveless.unsubscribe.lambda.client.GmailHttpClient;
import serveless.unsubscribe.lambda.client.MarketingHttpClient;
import serveless.unsubscribe.lambda.dto.gmail.IdCount;
import serveless.unsubscribe.lambda.dto.gmail.MailList;
import serveless.unsubscribe.lambda.dto.gmail.PayloadDTO;

import java.util.List;

@Controller("/emails")

public class ListEmailsController {

    private static final Logger LOGGER = LoggerFactory.getLogger(ListEmailsController.class);

    private final GmailHttpClient gmailHttpClient;
    private final MarketingHttpClient marketingHttpClient;

    public ListEmailsController(GmailHttpClient gmailHttpClient, MarketingHttpClient marketingHttpClient) {
        this.gmailHttpClient = gmailHttpClient;
        this.marketingHttpClient = marketingHttpClient;
    }

    @Get
    @Status(HttpStatus.OK)
    public Publisher<MailList> getMessages(HttpHeaders headers, @QueryValue("nextPageToken") String nextPageToken) {
        LOGGER.info("making GET request for list API");
        return gmailHttpClient
                .fetchMessages(headers.get("Authorization"), nextPageToken);
    }


    @Get("/{id}")
    @Status(HttpStatus.OK)
    public Publisher<PayloadDTO> getMessageById(HttpHeaders headers, String id) {
        LOGGER.info("making GET request for messages API");
        return gmailHttpClient
                .fetchMessagesById(headers.get("Authorization"), id);
    }

    @Get("/count")
    @Status(HttpStatus.OK)
    public Publisher<IdCount> getIdsAndCount(HttpHeaders headers, @QueryValue("from") String from) {
        LOGGER.info("making GET request for messages API for id and count");
        return gmailHttpClient
                .fetchIdsAndCount(headers.get("Authorization"), from);
    }

    @Delete
    @Status(HttpStatus.NO_CONTENT)
    public Publisher<Void> unsubscribe(HttpHeaders headers, @QueryValue("url") String url) {
        LOGGER.info("making request for unsubscribe API for url {}", url);
        return marketingHttpClient.unsubscribe(url);
    }

    @Post("/delete")
    @Status(HttpStatus.ACCEPTED)
    public Publisher<Void> batchDelete(HttpHeaders headers,  @QueryValue("ids") List<String> ids) {
        LOGGER.info("making batch DELETE for messages API");
        return gmailHttpClient
                .batchModifyOnIds(headers.get("Authorization"), "addLabelIds", List.of("\"TRASH\",\"BIN\""), "batch delete", ids);
    }

    @Post("/archive")
    @Status(HttpStatus.ACCEPTED)
    public Publisher<Void> batchArchive(HttpHeaders headers, @QueryValue("ids") List<String> ids) {
        LOGGER.info("making batch ARCHIVE for messages API");
        return gmailHttpClient
                .batchModifyOnIds(headers.get("Authorization"), "removeLabelIds", List.of("\"INBOX\", \"IMPORTANT\", \"UNREAD\""), "batch archive", ids);
    }

}
