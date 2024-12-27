package serveless.unsubscribe.lambda.client;

import io.micronaut.http.HttpHeaders;
import io.micronaut.http.MutableHttpRequest;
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
import java.util.ArrayList;
import java.util.List;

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
                .queryParam("pageToken", pageToken)
                .build();
        HttpRequest<?> req = HttpRequest.GET(uri)
                .header(HttpHeaders.AUTHORIZATION, token);
        LOGGER.info("Making http request to list messages api {}", req.getUri().toString());
        return httpClient.retrieve(req, MailList.class);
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

    private HttpRequest<?> buildRequest(String token, String from, String nextPageToken) {
        URI uri = UriBuilder.of("https://gmail.googleapis.com/gmail/v1/users/me/messages")
                .queryParam("labelIds", "INBOX")
                .queryParam("q", "from:"+from)
                .queryParam("pageToken", nextPageToken)
                .build();

        return HttpRequest.GET(uri)
                .header(HttpHeaders.AUTHORIZATION, token);
    }

    public Mono<Integer> getTotalMessageCount(String token, String from) {
        return Mono.fromCallable(() -> {
            int totalCount = 0;
            String nextPageToken = null;

            do {
                HttpRequest<?> request = buildRequest(token, from, nextPageToken);

                LOGGER.info("Fetching total message count for query param '{}', token '{}', pageToken '{}'", from, token, nextPageToken);

                MailList mailList = httpClient.toBlocking().exchange(request).getBody(MailList.class)
                        .orElseThrow(() -> new RuntimeException("Failed to fetch mail list"));

                // Add result size estimate for the current page
                totalCount += mailList.getResultSizeEstimate();

                // Update the nextPageToken
                nextPageToken = mailList.getNextPageToken();

            } while (nextPageToken != null && !nextPageToken.isEmpty());

            return totalCount;
        });
    }


    public List<String> getAllMessageIds(String token, String from) {
        List<String> messageIds = new ArrayList<>();
        String nextPageToken = null;

        do {
            HttpRequest<?> request = buildRequest(token, from, nextPageToken);

            LOGGER.info("Fetching message IDs for query param '{}', token '{}', pageToken '{}'", from, token, nextPageToken);

            MailList mailList = httpClient.toBlocking().exchange(request).getBody(MailList.class)
                    .orElseThrow(() -> new RuntimeException("Failed to fetch mail list"));

            // Collect message IDs from the current page
            if (mailList.getMessages() != null) {
                mailList.getMessages().forEach(message -> messageIds.add(message.id()));
            }

            // Update the nextPageToken
            nextPageToken = mailList.getNextPageToken();

        } while (nextPageToken != null && !nextPageToken.isEmpty());

        return messageIds;
    }





    public Mono<Integer> fetchMessagesFrom(String token, String from) {
        int totalMessageCount = 0;
        String nextPageToken = null;

        do {
            URI uri = UriBuilder.of("https://gmail.googleapis.com/gmail/v1/users/me/messages")
                    .queryParam("labelIds", "INBOX")
                    .queryParam("q", from)
                    .queryParam("pageToken", nextPageToken)
                    .build();

            HttpRequest<?> request = HttpRequest.GET(uri)
                    .header(HttpHeaders.AUTHORIZATION, token);

            LOGGER.info("Making HTTP request to list messages with query param '{}', token '{}', and pageToken '{}'",
                    from, token, nextPageToken);

            MailList mailList = httpClient.toBlocking().exchange(request).getBody(MailList.class)
                    .orElseThrow(() -> new RuntimeException("Failed to fetch mail list"));

            // Accumulate the count of messages from each page
            totalMessageCount += mailList.getMessages().size();

            // Update nextPageToken, if present
            nextPageToken = mailList.getNextPageToken();

        } while (nextPageToken != null && !nextPageToken.isEmpty());

        return Mono.just(totalMessageCount);
    }


    public Mono<Message> fetchMessage(String id, String token) {
        URI uri = UriBuilder.of("https://gmail.googleapis.com/gmail/v1/users/me/messages/" + id)
                .queryParam("format", "metadata")
                .queryParam("metadataHeaders", "Received")
                .queryParam("metadataHeaders", "Date")
                .queryParam("metadataHeaders", "Subject")
                .queryParam("metadataHeaders", "From")
                .queryParam("metadataHeaders", "List-Unsubscribe")
                .build();
        HttpRequest<?> req = HttpRequest.GET(uri)
                .header(HttpHeaders.AUTHORIZATION, token);
        LOGGER.info("Making http request to message api {} with token {} and full req {}",
                req.getUri().toString(), req.getHeaders().get("Authorization"), req.getParameters());
        Message message = httpClient.toBlocking().exchange(req).getBody(Message.class).get();
        return Mono.just(message);
    }

    public Mono<Void> deleteMessage(String id, String token) {
        URI uri = UriBuilder.of("https://gmail.googleapis.com/gmail/v1/users/me/messages/" + id)
                .build();
        HttpRequest<?> req = HttpRequest.DELETE(uri)
                .header(HttpHeaders.AUTHORIZATION, token);
        LOGGER.info("Making http request to delete message api {} with token {} and full req {}",
                req.getUri().toString(), req.getHeaders().get("Authorization"), req.getParameters());
        int status = httpClient.toBlocking().exchange(req).status().getCode();
        if (status >= 200 && status <= 210) {
            LOGGER.info("Succeeded http request to {}", req.getUri().toString());
        } else {
            LOGGER.error("Failed to delete message api {} with token {} and status {}",
                    req.getUri().toString(), req.getHeaders().get("Authorization"), status);
        }
        return Mono.empty();
    }

    private Mono<Void> batchModifyMessages(String token, String from, String labelOperation, List<String> labelIds, String operationName) {
        URI uri = UriBuilder.of("https://gmail.googleapis.com/gmail/v1/users/me/messages/batchModify").build();

        List<String> ids = getAllMessageIds(token, from); // Assume getAllMessageIds returns a List<String>
        if (ids.isEmpty()) {
            LOGGER.info("No messages found for the query '{}'. Skipping {} operation.", from, operationName);
            return Mono.empty();
        }

        String requestBody = "{ \"ids\": [\"" + String.join("\", \"", ids) + "\"], \"" + labelOperation + "\": " + labelIds + " }";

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

    public Mono<Void> batchDeleteMessages(String token, String from) {
        return batchModifyMessages(token, from, "addLabelIds", List.of("\"TRASH\""), "batch delete");
    }

    public Mono<Void> batchArchiveMessages(String token, String from) {
        return batchModifyMessages(token, from, "removeLabelIds", List.of("\"INBOX\", \"IMPORTANT\", \"UNREAD\""), "batch archive");
    }



}


