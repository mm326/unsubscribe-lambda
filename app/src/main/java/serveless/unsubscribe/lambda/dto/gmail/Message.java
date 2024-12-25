package serveless.unsubscribe.lambda.dto.gmail;

import io.micronaut.serde.annotation.Serdeable;
import java.util.List;
import java.util.Objects;

@Serdeable
public class Message {
    private String id;
    private String threadId;
    private List<String> labelIds;
    private String snippet;
    private Payload payload;
    private Integer sizeEstimate;
    private String historyId;
    private String internalDate;

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getThreadId() { return threadId; }
    public void setThreadId(String threadId) { this.threadId = threadId; }

    public List<String> getLabelIds() { return labelIds; }
    public void setLabelIds(List<String> labelIds) { this.labelIds = labelIds; }

    public String getSnippet() { return snippet; }
    public void setSnippet(String snippet) { this.snippet = snippet; }

    public Payload getPayload() { return payload; }
    public void setPayload(Payload payload) { this.payload = payload; }

    public Integer getSizeEstimate() { return sizeEstimate; }
    public void setSizeEstimate(Integer sizeEstimate) { this.sizeEstimate = sizeEstimate; }

    public String getHistoryId() { return historyId; }
    public void setHistoryId(String historyId) { this.historyId = historyId; }

    public String getInternalDate() { return internalDate; }
    public void setInternalDate(String internalDate) { this.internalDate = internalDate; }


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Message message)) return false;
        return Objects.equals(id, message.id) && Objects.equals(threadId, message.threadId) && Objects.equals(labelIds, message.labelIds) && Objects.equals(snippet, message.snippet) && Objects.equals(payload, message.payload) && Objects.equals(sizeEstimate, message.sizeEstimate) && Objects.equals(historyId, message.historyId) && Objects.equals(internalDate, message.internalDate);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, threadId, labelIds, snippet, payload, sizeEstimate, historyId, internalDate);
    }

    @Override
    public String toString() {
        return "Message{" +
                "id='" + id + '\'' +
                ", threadId='" + threadId + '\'' +
                ", labelIds=" + labelIds +
                ", snippet='" + snippet + '\'' +
                ", payload=" + payload +
                ", sizeEstimate=" + sizeEstimate +
                ", historyId='" + historyId + '\'' +
                ", internalDate='" + internalDate + '\'' +
                '}';
    }
}

