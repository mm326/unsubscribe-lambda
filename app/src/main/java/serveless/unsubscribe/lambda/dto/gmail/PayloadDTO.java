package serveless.unsubscribe.lambda.dto.gmail;

import io.micronaut.serde.annotation.Serdeable;

@Serdeable
public class PayloadDTO {

    private final PartPayload payload;

    public PayloadDTO(PartPayload payload) {
        this.payload = payload;
    }

    public PartPayload getPayload() {
        return payload;
    }

}
