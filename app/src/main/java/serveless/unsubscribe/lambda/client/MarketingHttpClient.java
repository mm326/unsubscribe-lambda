package serveless.unsubscribe.lambda.client;

import io.micronaut.core.io.buffer.ByteBuffer;
import io.micronaut.core.type.Argument;
import io.micronaut.http.HttpHeaders;
import io.micronaut.http.HttpRequest;
import io.micronaut.http.HttpResponse;
import io.micronaut.http.MediaType;
import io.micronaut.http.client.HttpClient;
import io.micronaut.http.client.annotation.Client;
import io.micronaut.http.uri.UriBuilder;
import org.reactivestreams.Publisher;
import serveless.unsubscribe.lambda.config.GmailConfig;
import serveless.unsubscribe.lambda.dto.MessageList;

import java.net.URI;

public class MarketingHttpClient {


    private final HttpClient httpClient;

    public MarketingHttpClient(@Client(id = "marketing") HttpClient httpClient) {
        this.httpClient = httpClient;
    }

    public Publisher<HttpResponse<ByteBuffer>> unsubscribe(String uriString) {
        URI uri = UriBuilder.of(uriString)
                .build();
        HttpRequest<?> req = HttpRequest.POST(uri, "List-Unsubscribe=One-Click")
                .header(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_FORM_URLENCODED);
        return httpClient.exchange(req);
    }
}
