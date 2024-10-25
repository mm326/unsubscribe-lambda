package serveless.unsubscribe.lambda;



import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import io.micronaut.http.HttpRequest;
import io.micronaut.http.HttpResponse;
import io.micronaut.http.MediaType;
import io.micronaut.http.client.HttpClient;
import io.micronaut.http.client.annotation.Client;
import io.micronaut.test.extensions.junit5.annotation.MicronautTest;
import jakarta.inject.Inject;
import org.junit.jupiter.api.Test;

import java.net.URI;

@MicronautTest
class UnsubscribeControllerTest {

    @Inject
    @Client("/")
    HttpClient client;

    @Test
    public void testUnsubscribeDeleteAPI() {
        HttpRequest<?> request = HttpRequest.DELETE("/unsubscribe?url=http://localhost:8080/unsubscribe");
        HttpResponse<Void> response = client.toBlocking().exchange(request);

        assertNotNull(response);
        assertEquals(204, response.getStatus().getCode());
    }
}