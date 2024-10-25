package serveless.unsubscribe.lambda.client;

import io.micronaut.http.HttpHeaders;
import io.micronaut.http.uri.UriBuilder;
import jakarta.inject.Singleton;
import io.micronaut.http.HttpRequest;
import io.micronaut.http.client.HttpClient;
import io.micronaut.http.client.annotation.Client;
import io.micronaut.core.type.Argument;
import org.reactivestreams.Publisher;
import serveless.unsubscribe.lambda.config.GmailConfig;
import serveless.unsubscribe.lambda.dto.Message;
import serveless.unsubscribe.lambda.dto.MessageList;

import java.net.URI;

@Singleton
public class GmailHttpClient {

    private final HttpClient httpClient;

    public GmailHttpClient(@Client(id = "gmail") HttpClient httpClient, GmailConfig configuration) {
        this.httpClient = httpClient;
    }

    public Publisher<MessageList> fetchMessages(String token) {
        URI uri = UriBuilder.of("/gmail/v1/users/me/messages")
                .build();
        HttpRequest<?> req = HttpRequest.GET(uri)
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + token);
        return httpClient.retrieve(req, Argument.of(MessageList.class));
    }

    public Publisher<Message> fetchMessage(String id, String token) {
        URI uri = UriBuilder.of("/gmail/v1/users/me/messages")
                .path(id)
                .build();
        HttpRequest<?> req = HttpRequest.GET(uri)
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + token);
        return httpClient.retrieve(req, Argument.of(Message.class));
    }
}


