package serveless.unsubscribe.lambda.service;

import jakarta.inject.Singleton;
import reactor.core.publisher.Mono;
import serveless.unsubscribe.lambda.client.GmailHttpClient;
import serveless.unsubscribe.lambda.dto.ClientMessage;
import serveless.unsubscribe.lambda.dto.Header;
import serveless.unsubscribe.lambda.dto.Message;

import java.util.Arrays;
import java.util.stream.Stream;


@Singleton
public class GmailService {

    private final GmailHttpClient gmailHttpClient;
    private final UriParser uriParser;

    public GmailService(GmailHttpClient gmailHttpClient, UriParser uriParser) {
        this.gmailHttpClient = gmailHttpClient;
        this.uriParser = uriParser;
    }

    public Mono<ClientMessage> getClientMessage(String id, String authorization) {
        return gmailHttpClient
                .fetchMessage(id, authorization)
                .map(this::parseMessage);
    }

    private ClientMessage parseMessage(Message message) {
        String from = getValueFromHeader(message, "From");
        String received = Arrays.stream(getValueFromHeader(message, "Received")
                .split(";"))
                .toList().getLast();
        String subject = getValueFromHeader(message, "Subject");
        String unsubscribeHeaderUrl = getListUnsubscribeHeader(message);
        return new ClientMessage(message.getId(), decodeHtmlEntities(message.getSnippet()), from, received, subject, unsubscribeHeaderUrl);
    }

    private String getListUnsubscribeHeader(Message message) {
        return message.getPayload().getHeaders().stream()
                .filter(m -> "List-Unsubscribe".equals(m.getName()))
                .map(Header::getValue)
                .map(uriParser::parseUri)
                .findFirst()
                .orElseThrow(NotUnsubscribeException::new);
    }

    private Stream<String> getHeaderValue(Message message, String key) {
        return message.getPayload().getHeaders().stream()
                .filter(h -> key.equals(h.getName()))
                .map(Header::getValue);
    }

    private String getValueFromHeader(Message message, String key) {
        return getHeaderValue(message, key)
                .findFirst().orElse("Unknown");
    }

    public static String decodeHtmlEntities(String input) {
        // Replace common HTML entities
        return input
                .replace("&#39;", "'")  // Decode &#39; to '
                .replace("&quot;", "\"") // Decode &quot; to "
                .replace("&amp;", "&")    // Decode &amp; to &
                .replace("&lt;", "<")     // Decode &lt; to <
                .replace("&gt;", ">");    // Decode &gt; to >
    }
}
