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

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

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

    @Get("/spam")
    @Status(HttpStatus.OK)
    public Publisher<Void> clearSpam(HttpHeaders headers) {
        LOGGER.info("making GET request for clearSpam API");
        return gmailHttpClient
                .fetchSpamMessages(headers.get("Authorization"));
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
    public Publisher<Void> batchDelete(HttpHeaders headers,  @Body List<String> ids) {
        LOGGER.info("making batch DELETE for messages API");
        List<String> idList = ids.stream().map(id -> "\"" + id + "\"").collect(Collectors.toList());
        return gmailHttpClient
                .batchModifyOnIds(headers.get("Authorization"), "addLabelIds", List.of("\"TRASH\""), "batch delete", idList);
    }

    @Post("/archive")
    @Status(HttpStatus.ACCEPTED)
    public Publisher<Void> batchArchive(HttpHeaders headers, @Body List<String> ids) {
        LOGGER.info("making batch ARCHIVE for messages API");
        List<String> idList = ids.stream().map(id -> "\"" + id + "\"").collect(Collectors.toList());
        return gmailHttpClient
                .batchModifyOnIds(headers.get("Authorization"), "removeLabelIds", List.of("\"INBOX\", \"IMPORTANT\", \"UNREAD\""), "batch archive", idList);
    }

}
