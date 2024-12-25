package serveless.unsubscribe.lambda.dto.gmail;

import io.micronaut.serde.annotation.Serdeable;

import java.util.List;
import java.util.Objects;

@Serdeable
public class MailList {

    private List<MessageList> messages;
    private String nextPageToken;

    public List<MessageList> getMessages() {
        return messages;
    }

    public String getNextPageToken() {
        return nextPageToken;
    }

    public Integer getResultSizeEstimate() {
        return resultSizeEstimate;
    }

    private Integer resultSizeEstimate;

    public MailList(List<MessageList> messages, String nextPageToken, Integer resultSizeEstimate) {
        this.messages = messages;
        this.nextPageToken = nextPageToken;
        this.resultSizeEstimate = resultSizeEstimate;
    }
    
    public MailList() {
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        MailList mailList = (MailList) o;

        if (!Objects.equals(messages, mailList.messages)) return false;
        if (!Objects.equals(nextPageToken, mailList.nextPageToken))
            return false;
        return Objects.equals(resultSizeEstimate, mailList.resultSizeEstimate);
    }

    @Override
    public String toString() {
        return "{" +
                "messages=" + messages +
                ", nextPageToken='" + nextPageToken + '\'' +
                ", resultSizeEstimate=" + resultSizeEstimate +
                '}';
    }
}
