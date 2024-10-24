package serveless.unsubscribe.lambda.config;

import io.micronaut.context.annotation.ConfigurationProperties;
import io.micronaut.context.annotation.Requires;

@ConfigurationProperties(GmailConfig.PREFIX)
@Requires(property = GmailConfig.PREFIX)
public class GmailConfig {

    public static final String PREFIX = "gmail";

    private String url;

    public String getUrl() {
        return url;
    }

}

