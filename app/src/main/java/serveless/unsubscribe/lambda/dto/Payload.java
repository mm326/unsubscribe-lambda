package serveless.unsubscribe.lambda.dto;

import java.util.List;
import java.util.Objects;

public class Payload {
    private String partId;
    private String mimeType;
    private String filename;
    private List<Header> headers;
    private Body body;

    public Payload(String partId, String mimeType, String filename, List<Header> headers, Body body) {
        this.partId = partId;
        this.mimeType = mimeType;
        this.filename = filename;
        this.headers = headers;
        this.body = body;
    }

    public Payload() {}

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Payload payload = (Payload) o;

        if (!Objects.equals(partId, payload.partId)) return false;
        if (!Objects.equals(mimeType, payload.mimeType)) return false;
        if (!Objects.equals(filename, payload.filename)) return false;
        if (!Objects.equals(headers, payload.headers)) return false;
        return Objects.equals(body, payload.body);
    }

    @Override
    public String toString() {
        return "Payload{" +
                "partId='" + partId + '\'' +
                ", mimeType='" + mimeType + '\'' +
                ", filename='" + filename + '\'' +
                ", headers=" + headers +
                ", body=" + body +
                '}';
    }

    @Override
    public int hashCode() {
        return Objects.hash(partId, mimeType, filename, headers, body);
    }

    public String getPartId() {
        return partId;
    }

    public String getMimeType() {
        return mimeType;
    }

    public String getFilename() {
        return filename;
    }

    public List<Header> getHeaders() {
        return headers;
    }

    public Body getBody() {
        return body;
    }
}
