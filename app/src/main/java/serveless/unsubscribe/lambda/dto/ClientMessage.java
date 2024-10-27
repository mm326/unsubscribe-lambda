package serveless.unsubscribe.lambda.dto;


import io.micronaut.serde.annotation.Serdeable;

@Serdeable
public class ClientMessage {

    private String id;
    private String snippet;
    private String from;
    private String received;
    private String subject;
    private String url;

    public ClientMessage(String id, String snippet, String from, String received, String subject, String url) {
        this.id = id;
        this.snippet = snippet;
        this.from = from;
        this.received = received;
        this.subject = subject;
        this.url = url;
    }

    private ClientMessage() {}

    public String getId() {
        return id;
    }

    public String getSnippet() {
        return snippet;
    }

    public String getFrom() {
        return from;
    }

    public String getReceived() {
        return received;
    }

    public String getSubject() {
        return subject;
    }

    public String getUrl() {
        return url;
    }
}
