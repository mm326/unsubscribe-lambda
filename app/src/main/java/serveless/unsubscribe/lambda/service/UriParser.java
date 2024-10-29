package serveless.unsubscribe.lambda.service;

import jakarta.inject.Singleton;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Singleton
public class UriParser {

    private static final Logger LOGGER = LoggerFactory.getLogger(UriParser.class);

    private static final Pattern ANGLE_BRACKET_URL_PATTERN = Pattern.compile("<(https?://[^>]+)>");
    private static final Pattern PLAIN_URL_PATTERN = Pattern.compile("(https?://\\S+)");


    public String parseUri(String input) {
        LOGGER.info("inbound input: {}", input);
        Matcher matcher = ANGLE_BRACKET_URL_PATTERN.matcher(input);
        if (matcher.find()) {
            String match = matcher.group(1);
            LOGGER.info("match: {}", match);
            return match;
        }
        matcher = PLAIN_URL_PATTERN.matcher(input);
        if (matcher.find()) {
            String match = matcher.group(1);
            LOGGER.info("match: {}", match);
            return match;
        }
        LOGGER.info("no match for {}", input);
        return input; // Return input if no URL found
    }

}
