package serveless.unsubscribe.lambda.dto.gmail;

import io.micronaut.serde.annotation.Serdeable;

import java.util.List;
import java.util.Objects;

@Serdeable
public class Payload {
    private String partId;
    private String mimeType;
    private String filename;
    private List<Header> headers;
    private Body body;
    private List<Part> parts;

    // Getters and Setters
    public String getPartId() {
        return partId;
    }

    public void setPartId(String partId) {
        this.partId = partId;
    }

    public String getMimeType() {
        return mimeType;
    }

    public void setMimeType(String mimeType) {
        this.mimeType = mimeType;
    }

    public String getFilename() {
        return filename;
    }

    public void setFilename(String filename) {
        this.filename = filename;
    }

    public List<Header> getHeaders() {
        return headers;
    }

    public void setHeaders(List<Header> headers) {
        this.headers = headers;
    }

    public Body getBody() {
        return body;
    }

    public void setBody(Body body) {
        this.body = body;
    }

    public List<Part> getParts() {
        return parts;
    }

    public void setParts(List<Part> parts) {
        this.parts = parts;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Payload payload)) return false;
        return Objects.equals(partId, payload.partId) && Objects.equals(mimeType, payload.mimeType) && Objects.equals(filename, payload.filename) && Objects.equals(headers, payload.headers) && Objects.equals(body, payload.body) && Objects.equals(parts, payload.parts);
    }

    @Override
    public int hashCode() {
        return Objects.hash(partId, mimeType, filename, headers, body, parts);
    }

    @Override
    public String toString() {
        return "Payload{" +
                "partId='" + partId + '\'' +
                ", mimeType='" + mimeType + '\'' +
                ", filename='" + filename + '\'' +
                ", headers=" + headers +
                ", body=" + body +
                ", parts=" + parts +
                '}';
    }
}
