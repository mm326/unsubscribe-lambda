package serveless.unsubscribe.lambda.dto.gmail;


import io.micronaut.serde.annotation.Serdeable;

@Serdeable
public class ClientMessage {

    private String id;
    private String snippet;
    private String name;
    private String email;
    private String date;
    private String subject;
    private String url;

    private int count;

    public ClientMessage(String id, String snippet, String name, String email, String date, String subject, String url, int count) {
        this.id = id;
        this.snippet = snippet;
        this.name = name;
        this.email = email;
        this.date = date;
        this.subject = subject;
        this.url = url;
        this.count = count;
    }

    public ClientMessage(String id, String snippet, String name, String email, String date, String subject, String url) {
        new ClientMessage(id, snippet, name, email, date, subject, url, 0);
    }

    private ClientMessage() {}

    public String getId() {
        return id;
    }

    public String getSnippet() {
        return snippet;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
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

    public int getCount() {
        return count;
    }
}
