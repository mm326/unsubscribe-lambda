package serveless.unsubscribe.lambda.client;

import io.micronaut.http.HttpHeaders;
import io.micronaut.http.HttpRequest;
import io.micronaut.http.MediaType;
import io.micronaut.http.client.HttpClient;
import io.micronaut.http.client.annotation.Client;
import io.micronaut.http.uri.UriBuilder;
import jakarta.inject.Singleton;
import org.reactivestreams.Publisher;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Mono;

@Singleton
public class MarketingHttpClient {

    private final HttpClient httpClient;
    private static final Logger LOGGER = LoggerFactory.getLogger(MarketingHttpClient.class);


    public MarketingHttpClient(@Client(id = "marketing") HttpClient httpClient) {
        this.httpClient = httpClient;
    }

    public Publisher<Void> unsubscribe(String uriString) {
        HttpRequest<String> req = HttpRequest
                .POST(UriBuilder.of(uriString).build(), "List-Unsubscribe=One-Click")
                .header(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_FORM_URLENCODED);
        int status = httpClient.toBlocking().exchange(req).status().getCode();
        if(status >= 200 && status <= 210) {
            LOGGER.info("Succeeded http request to {}", req.getUri().toString());
        }
        return Mono.empty();
    }
}
