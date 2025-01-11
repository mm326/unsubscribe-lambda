package serveless.unsubscribe.lambda.client;

import io.micronaut.http.HttpHeaders;
import io.micronaut.http.uri.UriBuilder;
import jakarta.inject.Singleton;
import io.micronaut.http.HttpRequest;
import io.micronaut.http.client.HttpClient;
import io.micronaut.http.client.annotation.Client;
import org.reactivestreams.Publisher;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Mono;
import serveless.unsubscribe.lambda.dto.gmail.*;

import java.net.URI;
import java.util.List;
import java.util.stream.Collectors;

@Singleton
public class GmailHttpClient {
    private static final Logger LOGGER = LoggerFactory.getLogger(GmailHttpClient.class);
    private final HttpClient httpClient;


    public GmailHttpClient(@Client(id = "gmail") HttpClient httpClient) {
        this.httpClient = httpClient;
    }

    public Publisher<MailList> fetchMessages(String token, String pageToken) {
        URI uri = UriBuilder.of("https://gmail.googleapis.com/gmail/v1/users/me/messages")
                .queryParam("labelIds", "INBOX", "CATEGORY_PROMOTIONS")
                .queryParam("maxResults", 10)
                .queryParam("pageToken", pageToken)
                .build();
        HttpRequest<?> req = HttpRequest.GET(uri)
                .header(HttpHeaders.AUTHORIZATION, token);
        LOGGER.info("Making http request to list messages api {}", req.getUri().toString());
        return httpClient.retrieve(req, MailList.class);
    }

    public Publisher<Void> fetchSpamMessages(String token) {
        URI uri = UriBuilder.of("https://gmail.googleapis.com/gmail/v1/users/me/messages")
                .queryParam("labelIds", "SPAM")
                .build();
        HttpRequest<?> req = HttpRequest.GET(uri)
                .header(HttpHeaders.AUTHORIZATION, token);
        LOGGER.info("Making http request to list messages api for spam {}", req.getUri().toString());
         MailList mailList = httpClient.toBlocking().retrieve(req, MailList.class);
         List<String> ids = mailList.getMessages().stream().map(MessageList::id).map(id -> "\"" + id + "\"").toList();
         return batchModifyOnIds(token, "addLabelIds", List.of("\"TRASH\""), "batch delete", ids);
    }

    public Publisher<PayloadDTO> fetchMessagesById(String token, String id) {
        URI uri = UriBuilder.of("https://gmail.googleapis.com/gmail/v1/users/me/messages/" + id)
                .queryParam("format", "metadata")
                .queryParam("metadataHeaders", "From")
                .queryParam("metadataHeaders", "List-Unsubscribe")
                .queryParam("fields", "payload.headers")
                .build();
        HttpRequest<?> req = HttpRequest.GET(uri)
                .header(HttpHeaders.AUTHORIZATION, token);
        LOGGER.info("Making http request to get messages api {} ", req.getUri().toString());
        return httpClient.retrieve(req, PayloadDTO.class);
    }

    public Publisher<IdCount> fetchIdsAndCount(String token, String from) {
        URI uri = UriBuilder.of("https://gmail.googleapis.com/gmail/v1/users/me/messages")
                .queryParam("labelIds", "INBOX")
                .queryParam("q", "from:" + from)
                .build();
        HttpRequest<?> request = HttpRequest.GET(uri).header(HttpHeaders.AUTHORIZATION, token);
        LOGGER.info("Making http request to get list api {} ", request.getUri().toString());
        MailList mailList = httpClient.toBlocking().retrieve(request, MailList.class);
        return Mono.just(new IdCount(mailList.getMessages().stream().map(MessageList::id).toList(), mailList.getResultSizeEstimate()));
    }


    public Mono<Void> batchModifyOnIds(String token, String labelOperation, List<String> labelIds, String operationName, List<String> ids) {
        URI uri = UriBuilder.of("https://gmail.googleapis.com/gmail/v1/users/me/messages/batchModify").build();
        if (ids.isEmpty()) {
            LOGGER.info("No messages found for the query. Skipping {} operation.", operationName);
            return Mono.empty();
        }
        String requestBody = "{ \"ids\":" + ids +", \"" + labelOperation + "\": " + labelIds + " }";
        HttpRequest<?> req = HttpRequest.POST(uri, requestBody)
                .header(HttpHeaders.AUTHORIZATION, token);
        LOGGER.info("Making HTTP request to {} for {} with token and request body: {}", req.getUri().toString(), operationName, requestBody);
        int status = httpClient.toBlocking().exchange(req).status().getCode();
        if (status >= 200 && status <= 210) {
            LOGGER.info("Succeeded in {} operation on {}", operationName, req.getUri().toString());
        } else {
            LOGGER.error("Failed {} operation on {} with status {}", operationName, req.getUri().toString(), status);
        }
        return Mono.empty();
    }


}


