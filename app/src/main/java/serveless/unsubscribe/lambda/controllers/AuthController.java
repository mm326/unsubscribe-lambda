package serveless.unsubscribe.lambda.controllers;

import io.micronaut.http.HttpResponse;
import io.micronaut.http.MediaType;
import io.micronaut.http.annotation.*;
import io.micronaut.http.client.exceptions.HttpClientResponseException;
import jakarta.inject.Inject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import serveless.unsubscribe.lambda.client.GoogleTokenClient;
import serveless.unsubscribe.lambda.dto.token.AuthCodeRequest;

import java.util.HashMap;
import java.util.Map;

@Controller("/auth")
public class AuthController {

    @Inject
    private GoogleTokenClient googleTokenClient;

    private static final Logger LOGGER = LoggerFactory.getLogger(AuthController.class);

    @Post("/exchange")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public HttpResponse<Map<String, Object>> exchangeAuthCode(@Body AuthCodeRequest authCodeRequest) {
        try {
            LOGGER.info("Making request to exchange auth code with request {}", authCodeRequest);
            Map<String, Object> tokenResponse = googleTokenClient.exchangeAuthCode(
                    Map.of(
                            "code", authCodeRequest.getCode(),
                            "client_id", authCodeRequest.getClientId(),
                            "client_secret", authCodeRequest.getClientSecret(),
                            "redirect_uri", authCodeRequest.getRedirectUri(),
                            "grant_type", "authorization_code"
                    )
            );

            return HttpResponse.ok(tokenResponse);
        } catch (HttpClientResponseException e) {
            LOGGER.error("Error while exchanging auth code {} & message {}", e.getStatus(), e.getMessage());
            return HttpResponse.serverError(Map.of("error", e.getMessage()));
        }
    }

}
