package serveless.unsubscribe.lambda.dto.gmail;

import io.micronaut.serde.annotation.Serdeable;

import java.util.Objects;

@Serdeable
class Body {
    private int size;
    private String data;  // Optional field for base64 data in nested bodies

    // Getters and Setters
    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Body body)) return false;
        return size == body.size && Objects.equals(data, body.data);
    }

    @Override
    public int hashCode() {
        return Objects.hash(size, data);
    }

    @Override
    public String toString() {
        return "Body{" +
                "size=" + size +
                ", data='" + data + '\'' +
                '}';
    }
}
