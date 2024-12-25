package serveless.unsubscribe.lambda.dto.gmail;

import io.micronaut.serde.annotation.Serdeable;

@Serdeable
public record MessageList(String id, String threadId) {

    @Override
    public String toString() {
        return "{" +
                "id='" + id + '\'' +
                ", threadId='" + threadId + '\'' +
                '}';
    }

}
