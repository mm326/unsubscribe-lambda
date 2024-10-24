package serveless.unsubscribe.lambda.dto;

import java.util.Objects;

public class Body {
    private Integer size;
    private String data;

    public Body(Integer size, String data) {
        this.size = size;
        this.data = data;
    }

    public Body() {}

    public Integer getSize() {
        return size;
    }

    public String getData() {
        return data;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Body body = (Body) o;

        if (!size.equals(body.size)) return false;
        return data.equals(body.data);
    }

    @Override
    public int hashCode() {
        return Objects.hash(size, data);
    }
}

