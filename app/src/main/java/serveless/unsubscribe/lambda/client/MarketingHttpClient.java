package serveless.unsubscribe.lambda.client;

import io.micronaut.http.HttpHeaders;
import io.micronaut.http.HttpRequest;
import io.micronaut.http.MediaType;
import io.micronaut.http.client.HttpClient;
import io.micronaut.http.client.annotation.Client;
import io.micronaut.http.uri.UriBuilder;
import jakarta.inject.Singleton;

@Singleton
public class MarketingHttpClient {

    private final HttpClient httpClient;

    public MarketingHttpClient(@Client(id = "marketing") HttpClient httpClient) {
        this.httpClient = httpClient;
    }

    public String unsubscribe(String uriString) {
        HttpRequest<String> req = HttpRequest
                .POST(UriBuilder.of(uriString).build(), "List-Unsubscribe=One-Click")
                .header(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_FORM_URLENCODED);
        int status = httpClient.toBlocking().exchange(req).status().getCode();
        System.out.println(status);
        if(status >= 200 && status <= 399){
            return "Success";
        }
        return "Error";
    }
}
