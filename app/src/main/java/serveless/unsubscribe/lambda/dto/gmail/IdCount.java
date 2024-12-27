package serveless.unsubscribe.lambda.dto.gmail;

import io.micronaut.serde.annotation.Serdeable;

import java.util.List;

@Serdeable
public class IdCount {
    private final List<String> ids;
    private final int count;

    public IdCount(List<String> ids, int count) {
        this.ids = ids;
        this.count = count;
    }

    public int getCount() {
        return count;
    }

    public List<String> getIds() {
        return ids;
    }
}
