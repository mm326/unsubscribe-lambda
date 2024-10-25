package serveless.unsubscribe.lambda.service;

import serveless.unsubscribe.lambda.client.MarketingHttpClient;
import serveless.unsubscribe.lambda.dto.Header;
import serveless.unsubscribe.lambda.dto.Message;

import java.util.List;

public class UnsubscribeService {

    private final MessageHeaderFilter messageHeaderFilter;
    private final UriParser uriParser;
    private final MarketingHttpClient marketingHttpClient;

    public UnsubscribeService(MessageHeaderFilter messageHeaderFilter, UriParser uriParser,
                              MarketingHttpClient marketingHttpClient) {
        this.messageHeaderFilter = messageHeaderFilter;
        this.uriParser = uriParser;
        this.marketingHttpClient = marketingHttpClient;
    }

    public void unsubscribe(Message message) {
        List<Header> headers = message.getPayload().getHeaders();
        String uri = headers.stream()
                .filter(messageHeaderFilter)
                .map(h -> uriParser.parseUri(h.getValue()))
                .findAny().orElseThrow();
        marketingHttpClient.unsubscribe(uri);
    }
}
