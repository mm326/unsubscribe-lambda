package serveless.unsubscribe.lambda.service;

import serveless.unsubscribe.lambda.client.MarketingHttpClient;


public class UnsubscribeService {

    private final MarketingHttpClient marketingHttpClient;

    public UnsubscribeService(MarketingHttpClient marketingHttpClient) {
        this.marketingHttpClient = marketingHttpClient;
    }

    public void unsubscribe(String url) {
        marketingHttpClient.unsubscribe(url);
    }
}
