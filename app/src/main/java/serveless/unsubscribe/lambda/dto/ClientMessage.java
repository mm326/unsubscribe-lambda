package serveless.unsubscribe.lambda.dto;


import io.micronaut.serde.annotation.Serdeable;

@Serdeable
public class ClientMessage {

    private String id;
    private String snippet;
    private String from;
    private String date;
    private String subject;
    private String url;

    public ClientMessage(String id, String snippet, String from, String date, String subject, String url) {
        this.id = id;
        this.snippet = snippet;
        this.from = from;
        this.date = date;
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

    public String getDate() {
        return date;
    }

    public String getSubject() {
        return subject;
    }

    public String getUrl() {
        return url;
    }
}
