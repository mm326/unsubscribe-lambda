package serveless.unsubscribe.lambda.service;

import jakarta.inject.Singleton;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Singleton
public class UriParser {

    private static final Pattern ANGLE_BRACKET_URL_PATTERN = Pattern.compile("<(https?://[^>]+)>");
    private static final Pattern PLAIN_URL_PATTERN = Pattern.compile("(https?://\\S+)");


    public String parseUri(String input) {
        Matcher matcher = ANGLE_BRACKET_URL_PATTERN.matcher(input);
        if (matcher.find()) {
            return matcher.group(1);
        }

        matcher = PLAIN_URL_PATTERN.matcher(input);
        if (matcher.find()) {
            return matcher.group(1);
        }
        return input; // Return input if no URL found
    }

}
