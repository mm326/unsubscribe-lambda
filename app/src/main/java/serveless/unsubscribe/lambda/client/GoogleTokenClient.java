package serveless.unsubscribe.lambda.client;

import io.micronaut.http.MediaType;
import io.micronaut.http.annotation.*;
import io.micronaut.http.client.annotation.Client;

import java.util.Map;

@Client("https://oauth2.googleapis.com")
public interface GoogleTokenClient {

    @Post("/token")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    Map<String, Object> exchangeAuthCode(
            @Body Map<String, String> requestBody
    );
}
