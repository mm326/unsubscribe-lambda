package serveless.unsubscribe.lambda.dto;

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


    private Message(Builder builder) {
        this.id = builder.id;
        this.threadId = builder.threadId;
        this.labelIds = builder.labelIds;
        this.snippet = builder.snippet;
        this.payload = builder.payload;
        this.sizeEstimate = builder.sizeEstimate;
        this.historyId = builder.historyId;
        this.internalDate = builder.internalDate;
    }

    public Message() {}

    public String getId() {
        return id;
    }

    public String getThreadId() {
        return threadId;
    }

    public List<String> getLabelIds() {
        return labelIds;
    }

    public String getSnippet() {
        return snippet;
    }

    public Payload getPayload() {
        return payload;
    }

    public Integer getSizeEstimate() {
        return sizeEstimate;
    }

    public String getHistoryId() {
        return historyId;
    }

    public String getInternalDate() {
        return internalDate;
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Message message)) return false;
        return Objects.equals(id, message.id) &&
                Objects.equals(threadId, message.threadId) &&
                Objects.equals(labelIds, message.labelIds) &&
                Objects.equals(snippet, message.snippet) &&
                Objects.equals(payload, message.payload) &&
                Objects.equals(sizeEstimate, message.sizeEstimate) &&
                Objects.equals(historyId, message.historyId) &&
                Objects.equals(internalDate, message.internalDate);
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
                ", internalDate=" + internalDate +
                '}';
    }

    // Static inner Builder class
    public static class Builder {
        private String id;
        private String threadId;
        private List<String> labelIds;
        private String snippet;
        private Payload payload;
        private int sizeEstimate;
        private String historyId;
        private String internalDate;

        // Public setter methods for each field returning Builder for method chaining

        public Builder setId(String id) {
            this.id = id;
            return this;
        }

        public Builder setThreadId(String threadId) {
            this.threadId = threadId;
            return this;
        }

        public Builder setLabelIds(List<String> labelIds) {
            this.labelIds = labelIds;
            return this;
        }

        public Builder setSnippet(String snippet) {
            this.snippet = snippet;
            return this;
        }

        public Builder setPayload(Payload payload) {
            this.payload = payload;
            return this;
        }

        public Builder setSizeEstimate(int sizeEstimate) {
            this.sizeEstimate = sizeEstimate;
            return this;
        }

        public Builder setHistoryId(String historyId) {
            this.historyId = historyId;
            return this;
        }

        public Builder setInternalDate(String internalDate) {
            this.internalDate = internalDate;
            return this;
        }

        // Build method that constructs the Message object
        public Message build() {
            return new Message(this);
        }
    }
}
