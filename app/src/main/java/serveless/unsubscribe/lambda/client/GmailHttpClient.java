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
import serveless.unsubscribe.lambda.dto.MessageList;

import java.net.URI;

@Singleton
class GmailHttpClient {

    private final HttpClient httpClient;
    private final URI uri;

    public GmailHttpClient(@Client(id = "gmail") HttpClient httpClient, GmailConfig configuration, HttpClient httpClient1) {
        this.httpClient = httpClient1;
        this.uri = UriBuilder.of("/repos")
                .path("/gmail/v1/users/me/messages")
                .build();
    }

    Publisher<MessageList> fetchMessages(String token) {
        HttpRequest<?> req = HttpRequest.GET(uri)
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + token);
        return httpClient.retrieve(req, Argument.of(MessageList.class));
    }
}


