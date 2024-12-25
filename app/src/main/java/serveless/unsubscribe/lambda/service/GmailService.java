package serveless.unsubscribe.lambda.service;

import jakarta.inject.Singleton;
import org.reactivestreams.Publisher;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import serveless.unsubscribe.lambda.client.GmailHttpClient;
import serveless.unsubscribe.lambda.dto.gmail.ClientMessage;
import serveless.unsubscribe.lambda.dto.gmail.Header;
import serveless.unsubscribe.lambda.dto.gmail.Message;
import serveless.unsubscribe.lambda.dto.gmail.MessageList;

import java.util.List;
import java.util.Objects;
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

    public Publisher<Void> deleteClientMessage(String id, String authorization) {
        return gmailHttpClient
                .deleteMessage(id, authorization);
    }

    private ClientMessage parseMessage(Message message) {
        return parseMessageWithCount(message, 0);
    }

    private ClientMessage parseMessageWithCount(Message message, int count) {
        String name = getNameFromFromKey(message);
        String email = getEmailFromFromKey(message);
        String date = getValueFromHeader(message, "Date");
        String subject = getValueFromHeader(message, "Subject");
        String unsubscribeHeaderUrl = getListUnsubscribeHeader(message);
        return new ClientMessage(message.getId(), decodeHtmlEntities(message.getSnippet()), name, email, date, subject, unsubscribeHeaderUrl, count);
    }

    private String getNameFromFromKey(Message message) {
        return getHeaderValue(message, "From")
                .map(m -> m.split("<")[0])
                .findFirst().orElse("Unknown");
    }

    private String getEmailFromFromKey(Message message) {
        return getHeaderValue(message, "From")
                .map(m -> m.split("<")[1].replace("<", "").replace(">", ""))
                .findFirst().orElse("Unknown");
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

    private static String decodeHtmlEntities(String input) {
        // Replace common HTML entities
        return input
                .replace("&#39;", "'")  // Decode &#39; to '
                .replace("&quot;", "\"") // Decode &quot; to "
                .replace("&amp;", "&")    // Decode &amp; to &
                .replace("&lt;", "<")     // Decode &lt; to <
                .replace("&gt;", ">");    // Decode &gt; to >
    }

    public Flux<ClientMessage> getMessages(String authorization, String pageToken) {
        return gmailHttpClient
                .fetchMessages(authorization, pageToken)
                .doOnNext(m -> System.out.println(m.getMessages()))
                .flatMapMany(mailList -> getMessagesFromMailList(mailList.getMessages(), authorization));
    }

    private Flux<ClientMessage> getMessagesFromMailList(List<MessageList> messageList, String authorization) {
        return Flux.fromIterable(messageList)
                .flatMap(m ->
                        gmailHttpClient.fetchMessage(m.id(), authorization)
                                .onErrorResume(e -> {
                                    System.err.println("Error fetching message: " + e.getMessage());
                                    return Mono.empty();
                                })
                )
                .collectMap(m -> parseFromKey(Objects.requireNonNull(safelyGetEmailFromHeader(m, "From")))) // Use the email as the key
                .flatMapMany(map -> Flux.fromIterable(map.values())) // Only keep one message per email
                .flatMap(m -> {
                    try {
                        int messageCount = gmailHttpClient
                                .fetchMessagesFrom(authorization, parseFromKey(Objects.requireNonNull(safelyGetEmailFromHeader(m, "From"))))
                                .block();
                        return Mono.just(parseMessageWithCount(m, messageCount));
                    } catch (Exception e) {
                        System.err.println("Error fetching messages count or parsing: " + e.getMessage());
                        return Mono.empty();
                    }
                })
                .onErrorContinue((e, obj) -> {
                    System.err.println("Error processing object: " + obj + " - " + e.getMessage());
                });

    }

    private String safelyGetEmailFromHeader(Message message, String header) {
        try {
            return getValueFromHeader(message, header);
        } catch (Exception e) {
            System.err.println("Error extracting email from header: " + e.getMessage());
            return null;
        }
    }



    private String parseFromKey(String from) {
        try {
            return from.substring(from.indexOf("<") + 1, from.indexOf(">"));
        } catch (Exception e) {
            System.err.println("Error extracting email from header: " + e.getMessage());
            return null;
        }
    }

}
