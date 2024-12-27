package serveless.unsubscribe.lambda.controllers;

import io.micronaut.http.HttpHeaders;
import io.micronaut.http.HttpStatus;
import io.micronaut.http.annotation.Controller;
import io.micronaut.http.annotation.Get;
import io.micronaut.http.annotation.QueryValue;
import io.micronaut.http.annotation.Status;
import org.reactivestreams.Publisher;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import serveless.unsubscribe.lambda.client.GmailHttpClient;
import serveless.unsubscribe.lambda.dto.gmail.IdCount;
import serveless.unsubscribe.lambda.dto.gmail.MailList;
import serveless.unsubscribe.lambda.dto.gmail.PayloadDTO;

@Controller("/emails")

public class ListEmailsController {

    private static final Logger LOGGER = LoggerFactory.getLogger(ListEmailsController.class);

    private final GmailHttpClient gmailHttpClient;

    public ListEmailsController(GmailHttpClient gmailHttpClient) {
        this.gmailHttpClient = gmailHttpClient;
    }

    @Get
    @Status(HttpStatus.OK)
    public Publisher<MailList> getMessages(HttpHeaders headers) {
        LOGGER.info("making GET request for list API");
        return gmailHttpClient
                .fetchMessages(headers.get("Authorization"), "");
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
}
