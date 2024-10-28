package serveless.unsubscribe.lambda.client;

import io.micronaut.http.HttpHeaders;
import io.micronaut.http.uri.UriBuilder;
import jakarta.inject.Singleton;
import io.micronaut.http.HttpRequest;
import io.micronaut.http.client.HttpClient;
import io.micronaut.http.client.annotation.Client;
import io.micronaut.core.type.Argument;
import org.reactivestreams.Publisher;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Mono;
import serveless.unsubscribe.lambda.config.GmailConfig;
import serveless.unsubscribe.lambda.dto.MailList;
import serveless.unsubscribe.lambda.dto.Message;
import serveless.unsubscribe.lambda.service.UriParser;

import java.net.URI;

@Singleton
public class GmailHttpClient {
    private static final Logger LOGGER = LoggerFactory.getLogger(GmailHttpClient.class);
    private final HttpClient httpClient;

    private final UriParser uriParser;


    public GmailHttpClient(@Client(id = "gmail") HttpClient httpClient, GmailConfig configuration, UriParser uriParser) {
        this.httpClient = httpClient;
        this.uriParser = uriParser;
    }

    public Publisher<MailList> fetchMessages(String token) {
        URI uri = UriBuilder.of("https://gmail.googleapis.com/gmail/v1/users/me/messages")
                .build();
        HttpRequest<?> req = HttpRequest.GET(uri)
                .header(HttpHeaders.AUTHORIZATION, token);
        LOGGER.info("Making http request to list messages api {} with token {} and full req {}",
                req.getUri().toString(), req.getHeaders().get("Authorization"), req);
        return httpClient.retrieve(req, Argument.of(MailList.class));
    }

    public Mono<Message> fetchMessage(String id, String token) {
        URI uri = UriBuilder.of("https://gmail.googleapis.com/gmail/v1/users/me/messages/" + id)
                .build();
        HttpRequest<?> req = HttpRequest.GET(uri)
                .header(HttpHeaders.AUTHORIZATION, token);
        LOGGER.info("Making http request to message api {} with token {} and full req {}",
                req.getUri().toString(), req.getHeaders().get("Authorization"), req);
        return Mono.from(httpClient.retrieve(req, Argument.of(Message.class)));
    }
}


