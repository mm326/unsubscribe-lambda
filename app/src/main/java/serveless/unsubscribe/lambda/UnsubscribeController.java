package serveless.unsubscribe.lambda;

import io.micronaut.http.*;
import io.micronaut.http.annotation.*;
import io.micronaut.http.server.cors.CrossOrigin;
import org.reactivestreams.Publisher;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Mono;
import serveless.unsubscribe.lambda.client.GmailHttpClient;
import serveless.unsubscribe.lambda.client.MarketingHttpClient;
import serveless.unsubscribe.lambda.dto.ClientMessage;
import serveless.unsubscribe.lambda.dto.MailList;
import serveless.unsubscribe.lambda.service.GmailService;

@Controller("/unsubscribe")
@CrossOrigin(
        allowedOrigins = { "http://localhost:3000" },
        allowedMethods = { HttpMethod.POST, HttpMethod.PUT, HttpMethod.DELETE, HttpMethod.GET, HttpMethod.OPTIONS },
        allowedHeaders = { HttpHeaders.CONTENT_TYPE, HttpHeaders.AUTHORIZATION },
        exposedHeaders = { HttpHeaders.CONTENT_TYPE, HttpHeaders.AUTHORIZATION },
        allowCredentials = false,
        allowPrivateNetwork = false,
        maxAge = 3600
)
public class UnsubscribeController {

    private static final Logger LOGGER = LoggerFactory.getLogger(UnsubscribeController.class);

    private final GmailHttpClient gmailHttpClient;
    private final MarketingHttpClient marketingHttpClient;

    private final GmailService gmailService;

    public UnsubscribeController(GmailHttpClient gmailHttpClient, MarketingHttpClient marketingHttpClient, GmailService gmailService) {
        this.gmailHttpClient = gmailHttpClient;
        this.marketingHttpClient = marketingHttpClient;
        this.gmailService = gmailService;
    }

    @Get("/delete")
    @Status(HttpStatus.NO_CONTENT)
    public String unsubscribe(@QueryValue("url") String url) {
       LOGGER.info("making request for unsubscribe API for url {}", url);
       return marketingHttpClient.unsubscribe(url);
    }

    @Get
    @Status(HttpStatus.ACCEPTED)
    public Publisher<MailList> getMessages(HttpHeaders headers) {
        LOGGER.info("making request for list API");
        return gmailHttpClient.fetchMessages(headers.get("Authorization"));
    }

    @Get("/{id}")
    public Mono<MutableHttpResponse<ClientMessage>> getMessage(String id, HttpHeaders headers) {
        LOGGER.info("making request for message API for id {}", id);
        return gmailService
                .getClientMessage(id, headers.get("Authorization"))
                .map(m -> HttpResponse.accepted().body(m))
                .onErrorReturn(HttpResponse.badRequest());
    }

}
